import io.github.oshai.kotlinlogging.KotlinLogging
import model.Song
import model.User
import persistence.XMLSerializer
import service.ListenService
import service.SongService
import service.UserService
import utils.readNextBoolean
import utils.readNextDouble
import utils.readNextInt
import utils.readNextLine
import java.io.File

// the services, each one saves to its own file
val songService = SongService(XMLSerializer(File("songs.xml")))
val userService = UserService(XMLSerializer(File("users.xml")))
val listenService = ListenService(XMLSerializer(File("users.xml")))
private val logger = KotlinLogging.logger {}

// This part start the app
fun main() {
    logger.info { "Music App Starting" }
    runMenu()
}

// showa the menu until teh user types 0
fun runMenu() {
    var input: Int
    do {
        input = mainMenu()
        when (input) {
            1 -> addSong()
            2 -> listSongs()
            3 -> updateSong()
            4 -> deleteSong()
            5 -> searchSongs()
            10 -> addUser()
            11 -> listUsers()
            12 -> updateUser()
            13 -> deleteUser()
            14 -> searchUsers()
            20 -> recordListen()
            21 -> listListens()
            22 -> reportFrequentListeners()
            23 -> reportUserSpending()
            24 -> reportUsersByBudget()
            90 -> save()
            91 -> load()
            0 -> logger.info { "Music App Exiting" }
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

// print menu and returns teh number the user interd
fun mainMenu(): Int {
    print(
        """ 
         > ----------------------------------
         > |        MUSIC APP               |
         > ----------------------------------
         > |   SONG MENU                    |
         > |   1) Add a song                |
         > |   2) List all songs            |
         > |   3) Update a songs            |
         > |   4) Delete a song             |
         > |   5) Search songs by Title     |
         > ----------------------------------
         > | USER MENU                      |
         > | 10) Add a user                 |
         > | 11) List all users             |
         > | 12) Update a users             |
         > | 13) Delete a users             |
         > | 14) Search user by name        |
         > ----------------------------------
         > | LISTEN MENU                    |
         > | 20) Record a listen            |
         > | 21) List all listens           |
         > ----------------------------------
         > | REORT MENU                     |
         > | 22) Users who Listened 3+      |
         > | 23) User spending VS Budget    |
         > | 24) User by budget             |
         > ----------------------------------
         > |   90) Save songs               |
         > |   91) Load songs               |
         > ----------------------------------
         > |   0) Exit                      |
         > ----------------------------------
         > """.trimMargin(">"),
    )
    return readNextInt("==>> ")
}

// add songs + destails of the songs
fun addSong() {
    val title = readNextLine("Title: ")
    val duration = readNextInt("Duration in seconds ")
    val genre = readNextLine("Genre: ")

    if (title.isBlank() || duration <= 0 || genre.isBlank()) {
        println(" Invalid input! Song not added.")
        return
    }

    songService.addSong(Song(0, title, duration, genre))
    println("Song added")
}

fun listSongs() {
    if (songService.numberOfSongs() == 0) {
        println("Song added")
    } else {
        songService.getSongs().forEach { println(it) }
    }
}

fun updateSong() {
    val id = readNextInt("Enter ID of the song: ")
    val title = readNextLine("Title: ")
    val duration = readNextInt("Duration in seconds: ")
    val genre = readNextLine("Genre: ")

    if (title.isBlank() || duration <= 0 || genre.isBlank()) {
        println("Invalid input. Song not updated.")
        return
    }

    if (songService.updateSong(id, Song(id, title, duration, genre))) {
        println("Song updated")
    } else {
        println("Song not found")
    }
}

// saves the songs, users and listens to their files
fun save() {
    try {
        songService.store()
        userService.store()
        listenService.store()
        println("Song saved")
    } catch (e: Exception) {
        System.err.println(" Error writing to file: $e ")
    }
}

fun deleteSong() {
    val id = readNextInt("Enter ID of the song: ")

    if (songService.deleteSongs(id)) {
        listenService.deleteListensForUser(id)
        println("Deleted")
    } else {
        println("Song not found")
    }
}

fun searchSongs() {
    val text = readNextLine("Enter title to search : ")
    val results = songService.searchSongsByTitle(text)
    if (results.isEmpty()) {
        println("No songs found")
    } else {
        results.forEach { println(it) }
    }
}

// loads the songs, users and listens from their files
fun load() {
    try {
        songService.load()
        userService.load()
        listenService.load()
        println(" Loaded")
    } catch (e: Exception) {
        System.err.println("Error reading from file: $e")
    }
}

// asks for the user details and adds the user
// the username must not be used by someone else
fun addUser() {
    val firstName = readNextLine("Enter first name: ")
    val lastName = readNextLine("Enter last name: ")
    val username = readNextLine("Enter username : ")
    val email = readNextLine("Enter email: ")
    val maxBudget = readNextDouble("Enter maximum budget: ")
    val perferredGenre = readNextLine("Enter your Preferred genre: ")

    if (firstName.isBlank() ||
        firstName.isBlank() ||
        lastName.isBlank() ||
        lastName.isBlank() ||
        username.isBlank() ||
        email.isBlank() ||
        maxBudget < 0 ||
        perferredGenre.isBlank()
    ) {
        println("Invalid input, User is not Added!")
        return
    }
    if (userService.isUsernameTaken(username)) {
        println("Username is already taken!Try another one!")
        return
    }
    userService.addUser(User(0, firstName, lastName, username, email, maxBudget, perferredGenre))
    println("User added")
}

fun listUsers() {
    if (userService.numberOfUsers() == 0) {
        println("No users found")
    } else {
        userService.getUsers().forEach { println(it) }
    }
}

fun updateUser() {
    val id = readNextInt("Enter ID of the user: ")
    val existing = userService.findUserById(id)
    if (existing == null) {
        println("User not found")
        return
    }
    val firstName = readNextLine("Enter first name: ")
    val lastName = readNextLine("Enter last name: ")
    val username = readNextLine("Enter username : ")
    val email = readNextLine("Enter email: ")
    val maxBudget = readNextDouble("Enter maximum budget: ")
    val perferredGenre = readNextLine("Enter your Preferred genre: ")

    if (firstName.isBlank() ||
        firstName.isBlank() ||
        lastName.isBlank() ||
        lastName.isBlank() ||
        username.isBlank() ||
        email.isBlank() ||
        maxBudget < 0 ||
        perferredGenre.isBlank()
    ) {
        println("Invalid input, User is not Added!")
        return
    }

    userService.updateUser(
        id,
        User(id, firstName, lastName, username, email, maxBudget, perferredGenre),
    )
    println("User updated")
}

fun deleteUser() {
    val id = readNextInt("Enter ID of the user: ")
    if (userService.deleteUser(id)) {
        listenService.deleteListensForUser(id)
        println("User Deleted")
    } else {
        println("User not found")
    }
}

fun searchUsers() {
    val text = readNextLine("Enter name or username to search : ")
    val result = userService.searchUsersByName(text)
    if (result.isEmpty()) {
        println("User not found")
    } else {
        println("User found")
    }
}

// records a listen
// checks the user and song are there and the cost is not below 0
fun recordListen() {
    val userId = readNextInt("Enter ID of the user: ")
    val user = userService.findUserById(userId)
    if (user == null) {
        println("User not found")
        return
    }
    val songId = readNextInt("Enter song id: ")
    val song = songService.findSongsById(songId)
    if (song == null) {
        println("Song not found")
        return
    }
    val cost = readNextDouble(" Cost of this listen: ")
    if (cost < 0) {
        println("Invalid Cost! Listen not recorded")
        return
    }
    // money spent already and this listen must not be more than the budget
    val spent = listenService.totalSpentByUser(userId)
    if (spent + cost > user.maxBudget) {
        println(" Budget exceeded. Listen not recorded")
        return
    }
    val finished = readNextBoolean("Did the user finish teh song (Y/N): ")
    listenService.addListen(songId, userId, cost, finished)
    println("Listen recorded")
}

fun listListens() {
    if (listenService.numberOfListens() == 0) {
        println("No listens found")
    } else {
        listenService.getListens().forEach { println(it) }
    }
}

// report: users who listened to one song more than 3 times
fun reportFrequentListeners() {
    val songId = readNextInt("Enter song id: ")
    if (
        songService.findSongsById(songId) == null
    ) {
        println("Song not found")
        return
    }
    // only keep the users with more than 3 listens of this song
    val frequent =
        userService.getUsers().filter {
            listenService.numberOfListensByUserForSong(it.id, songId) > 3
        }
    if (frequent.isEmpty()) {
        println(" No users listened to this song more tah 3 times ")
    } else {
        frequent.forEach { println(it) }
    }
}

// report: shows the budget and the money spent for each user
fun reportUserSpending() {
    if (userService.numberOfUsers() == 0) {
        println("No users found")
        return
    }

    userService.getUsers().forEach {
        val spent = listenService.totalSpentByUser(it.id)
        val status =
            if (spent > it.maxBudget) {
                "OVER BUDGET"
            } else {
                "OK"
            }
        println("${it.username} | Budget: ${it.maxBudget} | Spent: $spent | $status")
    }
}

// report: users from the biggest budget to the smallest
fun reportUsersByBudget() {
    if (userService.numberOfUsers() == 0) {
        println("No users found")
        return
    }
    userService
        .getUsers()
        .sortedByDescending { it.maxBudget }
        .forEach {
            println("${it.username} | Budget: ${it.maxBudget}")
        }
}
