package persistence

import tools.jackson.dataformat.xml.XmlMapper
import tools.jackson.module.kotlin.kotlinModule
import java.io.File

// saves and reads data as XML, using the Serializer rule
class XMLSerializer(
    private val file: File,
) : Serializer {
    // the mapper does the work of changing objects to XML and back
    // the Kotlin module helps it understand Kotlin classes
    private val mapper =
        XmlMapper
            .builder()
            .addModule(kotlinModule())
            .build()

    // writes the object to the file (pretty printed so it is easy to read)
    override fun write(obj: Any?) {
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, obj)
    }

    // reads the file and turns it back into an object
    override fun <T> read(classType: Class<T>): T = mapper.readValue(file, classType)
}
