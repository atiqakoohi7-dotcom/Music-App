package service

import model.Listen
import persistence.Serializer
import java.time.LocalDate

class ListenService(
    serializerType: Serializer,
) {
    private var serializer: Serializer = serializerType
    private var listens = ArrayList<Listen>()
    private var lastId: Int = 0

    private fun getId(): Int = lastId++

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

    fun getListens(): List<Listen> = listens

    fun numberOfListens(): Int = listens.size

    fun getListensForSong(songId: Int) = listens.filter { it.songId == songId }

    fun getListensForUser(userId: Int) = listens.filter { it.userId == userId }

    fun numberOfListensByUserForSong(
        userId: Int,
        songId: Int,
    ) = listens.count { it.userId == userId && it.songId == songId }

    fun totalSpentByUser(userId: Int): Double =
        listens.filter { it.userId == userId }.sumOf {
            it.costPerListen
        }

    fun deleteListensForUser(songId: Int) {
        listens.removeIf { it.songId == songId }
    }

    fun load() {
        val array = serializer.read(Array<Listen>::class.java)
        listens = array.toCollection(ArrayList())
        lastId = (listens.maxOfOrNull { it.id } ?: -1) + 1
    }

    fun store() {
        serializer.write(listens)
    }
}
