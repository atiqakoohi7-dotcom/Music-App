package model

data class User(
    var id: Int = 0,
    var firstName: String = "",
    var lastName: String = "",
    var username: String = "",
    var email: String = "",
    var maxBudget : Double = 0.0,
    var preferredGenre: String = ""
) {
    override fun toString(): String {
        return " $id : $firstName $lastName | $username, $email  | Budget : $maxBudget | Genre : $preferredGenre"
    }
}