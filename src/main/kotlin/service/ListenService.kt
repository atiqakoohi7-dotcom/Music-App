package service

import model.Listen
import persistence.Serializer
import java.time.LocalDate

/**
 * This class looks after all the listens.
 * A listen connects one user to one song.
 */
class ListenService(
    serializerType: Serializer,
) {
    private var serializer: Serializer = serializerType
    private var listens = ArrayList<Listen>()

    // the next id to give to a new listen
    private var lastId: Int = 0

    // gives the current id and then goes up by 1
    private fun getId(): Int = lastId++

    // saves a new listen, the date is added automatically
    fun addListen(
        songId: Int,
        userId: Int,
        costPerListen: Double,
        finished: Boolean,
    ) {
        val listen =
            Listen(
                getId(),
                songId,
                userId,
                costPerListen,
                finished,
                LocalDate.now().toString(),
            )
        listens.add(listen)
    }

    // gives back all the listens
    fun getListens(): List<Listen> = listens

    // how many listens there are
    fun numberOfListens(): Int = listens.size

    // all the listens for one song
    fun getListensForSong(songId: Int) = listens.filter { it.songId == songId }

    // all the listens for one user
    fun getListensForUser(userId: Int) = listens.filter { it.userId == userId }

    // how many times one user listened to one song
    fun numberOfListensByUserForSong(
        userId: Int,
        songId: Int,
    ) = listens.count { it.userId == userId && it.songId == songId }

    // adds up the cost of all the listens of one user
    fun totalSpentByUser(userId: Int): Double =
        listens.filter { it.userId == userId }.sumOf {
            it.costPerListen
        }

    // removes the listens that have the same song ID as the number given
    fun deleteListensForUser(songId: Int) {
        listens.removeIf { it.songId == songId }
    }

    // reads the listens from the file
    // lastId is set to the biggest ID + 1 so we don't get the same ID twice
    fun load() {
        val array = serializer.read(Array<Listen>::class.java)
        listens = array.toCollection(ArrayList())
        lastId = (listens.maxOfOrNull { it.id } ?: -1) + 1
    }

    // writes the listens to the file
    fun store() {
        serializer.write(listens)
    }
}
