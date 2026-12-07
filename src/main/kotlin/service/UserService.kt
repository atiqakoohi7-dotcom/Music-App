package service

import model.User
import persistence.Serializer

class UserService(
    serializerType: Serializer,
) {
    private var serializer: Serializer = serializerType

    private var users = ArrayList<User>()
    private var lastId = 0

    private fun getId(): Int = lastId++

    fun addUser(user: User) {
        user.id = getId()
        users.add(user)
    }

    fun getUsers(): List<User> = users

    fun findUserById(id: Int): User? = users.find { it.id == id }

    fun isUsernameTaken(username: String): Boolean = users.any { it.username.equals(username, ignoreCase = true) }

    fun updateUser(
        id: Int,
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

    fun deleteUser(id: Int): Boolean = users.removeIf { it.id == id }

    fun numberOfUsers(): Int = users.size

    fun searchUsersByName(text: String) =
        users.filter {
            it.firstName.contains(text, ignoreCase = true) ||
                it.lastName.contains(text, ignoreCase = true) ||
                it.username.contains(text, ignoreCase = true)
        }

    fun load() {
        val array = serializer.read(Array<User>::class.java)
        users = array.toCollection(ArrayList())
        lastId = (users.maxOfOrNull { it.id } ?: -1) + 1
    }

    fun store() {
        serializer.write(users)
    }
}
