import io.github.oshai.kotlinlogging.KotlinLogging
import model.Song
import model.User
import persistence.JSONSerializer
import persistence.XMLSerializer
import service.SongService
import service.UserService
import utils.readNextInt
import utils.readNextDouble
import utils.readNextLine
import java.io.File

val songService = SongService(XMLSerializer(File("songs.xml")))
val userService = UserService(XMLSerializer(File("users.xml")))
private val logger = KotlinLogging.logger {}

fun main(){
    logger.info { "Music App Starting" }
    runMenu()
}

fun runMenu (){
    var input : Int
    do {
        input = mainMenu()
        when(input) {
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
            90 -> save()
            91 -> load()
            0 -> logger.info { "Music App Exiting" }
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun mainMenu(): Int {
    print(""" 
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
         > ---------------------------------
         > |   90) Save songs               |
         > |   91) Load songs               |
         > ----------------------------------
         > |   0) Exit                      |
         > ----------------------------------
         > """.trimMargin(">"))
    return readNextInt("==>> ")
}

fun addSong(){
    val title = readNextLine("Title: ")
    val duration = readNextInt("Duration in seconds ")
    val genre = readNextLine("Genre: ")

    if (title.isBlank()|| duration<=0 || genre.isBlank()) {
        println(" Invalid input! Song not added.")
        return
    }


   songService.addSong(Song(0 ,title, duration, genre))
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


fun save() {
    try {
        songService.store()
        userService.store()
        println("Song saved")
    } catch (e: Exception) {
        System.err.println(" Error writing to file: $e ")
    }
}

fun deleteSong() {
    val id = readNextInt("Enter ID of the song: ")

    if (songService.deleteSongs(id)) {
        println("Deleted")
    } else {
        println("Song not found")
    }
}


fun searchSongs() {
    val text = readNextLine("Enter title to search : ")
    val results = songService.searchSongsByTitle(text)
    if (results.isEmpty()){
      println("No songs found")
    }
    else{
        results.forEach{println(it)}
    }
}



fun load() {
    try {
        songService.load()
        userService.load()
        println(" Loaded")
    } catch (e: Exception) {
        System.err.println("Error reading from file: $e")
    }
}

    fun addUser(){
        val firstName = readNextLine("Enter first name: ")
        val lastName = readNextLine("Enter last name: ")
        val username = readNextLine("Enter username : ")
        val email = readNextLine("Enter email: ")
        val maxBudget = readNextDouble("Enter maximum budget: ")
        val perferredGenre = readNextLine("Enter your Preferred genre: ")

        if (firstName.isBlank() || firstName.isBlank() || lastName.isBlank() || lastName.isBlank() ||
          username.isBlank() || email.isBlank() || maxBudget < 0 || perferredGenre.isBlank() )
        {
            println("Invalid input, User is not Added!")
            return
        }
        if (userService.isUsernameTaken(username)){
            println("Username is already taken!Try another one!")
            return
        }
     userService.addUser(User(0, firstName, lastName, username, email , maxBudget ,perferredGenre))
        println("User added")
    }
    fun listUsers() {
        if (userService.numberOfUsers() ==0) {
            println("No users found")
        }else{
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

        if (firstName.isBlank() || firstName.isBlank() || lastName.isBlank() || lastName.isBlank() ||
            username.isBlank() || email.isBlank() || maxBudget < 0|| perferredGenre.isBlank()
            )
        {
            println("Invalid input, User is not Added!")
            return
        }

        userService.updateUser(
            id, User(id,firstName, lastName, username, email, maxBudget, perferredGenre))
        println("User updated")
    }

    fun deleteUser() {
        val id = readNextInt("Enter ID of the user: ")
        if (userService.deleteUser(id)) {
            println("User Deleted")
        }
        else{
            println("User not found")
        }
    }

    fun searchUsers(){
        val text = readNextLine("Enter name or username to search : ")
        val result = userService.searchUsersByName(text)
        if (result.isEmpty()) {
            println("User not found")
        }else {
            println("User found")
        }
        }

