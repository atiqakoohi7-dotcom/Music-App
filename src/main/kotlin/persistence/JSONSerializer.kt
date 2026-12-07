package persistence

import tools.jackson.databind.ObjectMapper
import java.io.File

// saves and reads data as JSON, using the Serializer rule
// we have it too, but the app uses XML
class JSONSerializer(
    private val file: File,
) : Serializer {
    // the mapper changes objects to JSON and back
    private val mapper = ObjectMapper()

    // writes the object to the file (pretty printed so it is easy to read)
    override fun write(obj: Any?) {
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, obj)
    }

    // reads the file and turns it back into an object
    override fun <T> read(classType: Class<T>): T = mapper.readValue(file, classType)
}
