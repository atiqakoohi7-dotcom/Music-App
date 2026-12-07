package model

data class Song(
    var id: Int = 0,
    var title: String = "",
    var durationSeconds: Int = 0,
    var genre: String = "",
) {
    override fun toString(): String = "$id: $title | ${durationSeconds}s  | Genre: $genre:"
}
