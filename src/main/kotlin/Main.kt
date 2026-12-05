import io.github.oshai.kotlinlogging.KotlinLogging
import model.Song
import persistence.XMLSerializer
import service.SongService
import utils.readNextInt
import utils.readNextLine
import java.io.File

val songService = SongService(XMLSerializer(File("songs.xml")))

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
         > |        MUSIC APP         |
         > ----------------------------------
         > |   SONG MENU                    |
         > |   1) Add a song                |
         > |   2) List all songs            |
         > |   3) Update a songs            |
         > |   4) Delete a song             |
         > |   5) Search songs by Title     |
         > ----------------------------------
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
       println(" Loaded")
    } catch (e: Exception) {
        System.err.println("Error reading from file: $e")
    }
}