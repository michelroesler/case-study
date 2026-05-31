package de.michelroesler.casestudy.service
import de.michelroesler.casestudy.entity.User
import de.michelroesler.casestudy.entity.UserRole
import de.michelroesler.casestudy.repository.RoleRepository
import de.michelroesler.casestudy.repository.UserRepository
import jakarta.transaction.Transactional
import org.jetbrains.kotlinx.dataframe.DataFrame
import org.jetbrains.kotlinx.dataframe.api.rows
import org.jetbrains.kotlinx.dataframe.io.readCSV
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Service
class MigrationService (
    private val userRepository: UserRepository,
    private val roleRepository: RoleRepository
){
    private val logger = LoggerFactory.getLogger(MigrationService::class.java)
    private val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

    @Scheduled(cron = "0 05 02 * * *")
    @Transactional
    fun sync(){
        logger.info("Migration started at ${LocalDateTime.now().format(dateFormatter)}")

        val usersFile = File("data/users.csv")
        val rolesFile = File("data/roles.csv")

        if (!usersFile.exists() || !rolesFile.exists()) {
            logger.error("CSV Dateien not found. Abort.")
            return
        }

        try {
            syncUsers(usersFile)
            logger.info("Users synchronisiert.")
        } catch (e: Exception) {
            logger.error("Sync Error: \${e.message}", e)
        }

        try {
            syncRoles(rolesFile)
            logger.info("Roles synchronisiert.")
        } catch (e: Exception) {
            logger.error("Sync Error: \${e.message}", e)
        }
    }

    // We assume that the data from the SAP system is correct. Normally, the data should be validated.
    // TODO: implement data validation - either inspect data here or use @valid with Entities
    private fun syncUsers(file: File){
        logger.info("Synchronisiere Users...")
        val parsedUsers = parseUser(file)
        purgeUserData(parsedUsers)

        logger.info("Datenbank vorbereiten...$parsedUsers")
        userRepository.saveAll(parsedUsers)
    }

    private fun parseUser(file: File): List<User> {
        return DataFrame.readCSV(file)
            .rows()
            .map { row ->
                User(
                    row["user_id"].toString().toLong(),
                    row["mail"].toString())
            }
    }
    private fun purgeUserData(users: List<User>){
        val dbData = userRepository.findAllIds()
        val userIds = users.map { it.id }
        dbData.forEach { id -> if(!userIds.contains(id)){ userRepository.deleteById(id)}}
    }

    // We assume that the data from the SAP system is correct. Normally, the data should be validated.
    // TODO: implement data validation - either inspect data here or use @valid with Entities
    private fun syncRoles(file: File){
        logger.info("Synchronisiere Rollen...")
        val parsedRoles = parseUserRoles(file)
        val purgedRoles = purgedUserRoleData(parsedRoles)
        val aggregatedRoles = aggregateRoles(purgedRoles)

        roleRepository.saveAll(aggregatedRoles)
    }

    /***
     * @param file CSV File
     * Function to read the CSV file and parse the data into a list of UserRole objects.
     */
    private fun parseUserRoles(file: File): List<UserRole>{
        return DataFrame.readCSV(file)
            .rows()
            .map { row ->
                UserRole(
                    userId = row["user_id"].toString().toLong(),
                    role = listOf(row["role"].toString())
                )
            }
    }

    /***
     * @param roles List of UserRole objects
     * Function compares the given list of UserRole objects with the list of user IDs stored in the database.
     * If a user ID is not found in the database, it is removed from the list of UserRole objects.
     */
    private fun purgedUserRoleData(roles: List<UserRole>): List<UserRole>{
        val usersData = userRepository.findAllIds()
        val filteredData = roles.filter { usersData.contains(it.userId)  }
        logger.info("Datenbank vorbereiten...$filteredData")
        return filteredData
    }

    /***
     * @param roles List of UserRole objects
     * Function to aggregate roles by user ID.
     * The Roles are aggregated into a single list for each user ID.
     */
    private fun aggregateRoles(roles: List<UserRole>): List<UserRole>{
        val groupedRoles = mutableMapOf<Long, List<String>>()
        roles.forEach { role ->
            if(groupedRoles.containsKey(role.userId)){
                var roles = groupedRoles[role.userId] ?: emptyList()
                roles = roles + role.role
                groupedRoles.put(role.userId, roles)
            } else {
                groupedRoles.put(role.userId, role.role)
            }
        }
        return groupedRoles.map { (userId, roles) ->
            UserRole(
                userId = userId,
                role = roles
            )
        }
    }
}
