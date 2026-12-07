package model

data class Listen(
    var id: Int = 0,
    var songId: Int = 0,
    var userId: Int = 0,
    var costPerListen: Double = 0.0,
    var finished: Boolean = false,
    var dateListened: String = "",
) {
    override fun toString(): String =
        "$id: User $userId Listened to Song $songId | Cost: $costPerListen| Finished:  $finished | Date: $dateListened"
}
