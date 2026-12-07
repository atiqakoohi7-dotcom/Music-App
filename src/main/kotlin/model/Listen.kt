package model

// one time a user listened to a song
// it stores the user id and the song id, so this is what links them
// the same user can listen to the same song many times, each listen has its own id
data class Listen(
    var id: Int = 0,
    var songId: Int = 0,
    var userId: Int = 0,
    var costPerListen: Double = 0.0,
    var finished: Boolean = false,
    var dateListened: String = "",
) {
    // decides how a listen looks when we print it
    override fun toString(): String =
        "$id: User $userId Listened to Song $songId | Cost: $costPerListen| Finished:  $finished | Date: $dateListened"
}
