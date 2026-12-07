package service

import model.User
import persistence.Serializer

// this class looks after all the users
class UserService(
    serializerType: Serializer,
) {
    private var serializer: Serializer = serializerType

    private var users = ArrayList<User>()

    // the next ID to give to a new user
    private var lastId = 0

    // gives the current ID and then goes up by 1
    private fun getId(): Int = lastId++

    // gives the user a new ID and adds it to the list
    fun addUser(user: User) {
        user.id = getId()
        users.add(user)
    }

    // gives back all the users
    fun getUsers(): List<User> = users

    // finds one user by ID, or gives null if not there
    fun findUserById(id: Int): User? = users.find { it.id == id }

    // true if another user already has this username (capital letters don't matter)
    fun isUsernameTaken(username: String): Boolean = users.any { it.username.equals(username, ignoreCase = true) }

    // replaces the user that has this ID with the updated one
    // gives false if the ID is not found
    fun updateUser(
        id: Int,
        // keep the same ID
        updated: User,
    ): Boolean {
        val index = users.indexOfFirst { it.id == id }
        if (index != -1) {
            updated.id = id
            users[index] = updated
            return true
        }
        return false
    }

    // deletes the user with this ID
    // gives true if it was deleted and false if it was not found
    fun deleteUser(id: Int): Boolean = users.removeIf { it.id == id }

    // how many users there are
    fun numberOfUsers(): Int = users.size

    // finds users where the text is in the first name, last name or username
    fun searchUsersByName(text: String) =
        users.filter {
            it.firstName.contains(text, ignoreCase = true) ||
                it.lastName.contains(text, ignoreCase = true) ||
                it.username.contains(text, ignoreCase = true)
        }

    // reads the users from the file
    // lastId is set to the biggest ID + 1 so we don't get the same ID twice
    fun load() {
        val array = serializer.read(Array<User>::class.java)
        users = array.toCollection(ArrayList())
        lastId = (users.maxOfOrNull { it.id } ?: -1) + 1
    }

    // writes the users to the file
    fun store() {
        serializer.write(users)
    }
}
