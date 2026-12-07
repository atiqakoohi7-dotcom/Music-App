package model

// a song in the app
// it stores the id, title, how long it is (in seconds) and the genre
data class Song(
    var id: Int = 0,
    var title: String = "",
    var durationSeconds: Int = 0,
    var genre: String = "",
) {
    // decides how a song looks when we print it
    override fun toString(): String = "$id: $title | ${durationSeconds}s  | Genre: $genre:"
}
