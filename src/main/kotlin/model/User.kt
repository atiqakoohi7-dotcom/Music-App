package model

// a user of the app
// maxBudget is the most money the user can spend on listens
data class User(
    var id: Int = 0,
    var firstName: String = "",
    var lastName: String = "",
    var username: String = "",
    var email: String = "",
    var maxBudget: Double = 0.0,
    var preferredGenre: String = "",
) {
    // decides how a user output looks when we print it
    override fun toString(): String = " $id : $firstName $lastName | $username, $email  | Budget : $maxBudget | Genre : $preferredGenre"
}
