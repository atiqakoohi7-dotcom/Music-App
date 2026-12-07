package service

import model.Song
import persistence.Serializer

// this class looks after all the songs
class SongService(
    serializerType: Serializer,
) {
    private var serializer: Serializer = serializerType

    private var songs = ArrayList<Song>()
    private var lastId = 0

    private fun getId(): Int = lastId++

    fun addSong(song: Song) {
        song.id = getId()
        songs.add(song)
    }

    fun getSongs(): List<Song> = songs

    fun findSongsById(id: Int): Song? = songs.find { it.id == id }

    fun deleteSongs(id: Int): Boolean = songs.removeIf { it.id == id }

    // replaces the song that has this ID with the updated one
    // gives false if the ID is not found
    fun updateSong(
        id: Int,
        updated: Song,
    ): Boolean {
        val index = songs.indexOfFirst { it.id == id }
        if (index != -1) {
            updated.id = id
            songs[index] = updated
            return true
        }
        return false
    }

    fun numberOfSongs(): Int = songs.size

    fun searchSongsByTitle(text: String) =
        songs
            .filter { it.title.contains(text, ignoreCase = true) }

    fun load() {
        val array = serializer.read(Array<Song>::class.java)
        songs = array.toCollection(ArrayList())
        lastId = (songs.maxOfOrNull { it.id } ?: -1) + 1
    }

    fun store() {
        serializer.write(songs)
    }
}
