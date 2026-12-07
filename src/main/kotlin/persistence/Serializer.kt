package persistence

// this is the rule that every serializer must follow
// a serializer saves objects to a file and reads them back
interface Serializer {
    // saves the object to the fil
    fun write(obj: Any?)

    // reads the file and gives back an object of the type we ask for
    fun <T> read(classType: Class<T>): T
}
