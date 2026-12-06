package service

import model.Song
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import persistence.XMLSerializer
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertFails
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SongServiceTest {
    @TempDir
    lateinit var tempDir: File
    private lateinit var songService: SongService

    @BeforeEach
    fun setUp() {
        songService = SongService(XMLSerializer(File(tempDir, "songs.xml")))
    }
    @Test
    fun `adding song increases the number of the songs`(){
        assertEquals(0, songService.numberOfSongs())
        songService.addSong(Song(0,"Aliens", 167 , "Kpop" ))
        assertEquals(1, songService.numberOfSongs())
    }
    @Test
    fun `added  songs receives different ID`(){
        songService.addSong(Song(0,"Aliens", 167 , "Kpop"))
        songService.addSong(Song(0,"Duvet", 204 , "pop"))
        val ID = songService.getSongs().map { it.id }
        assertEquals(ID.size, ID.toSet().size)
    }
@Test
fun `updated an existing song returns true and changes the title`(){
    songService.addSong(Song(0,"Aliens", 167 , "Kpop"))
    assertTrue(songService.updateSong(0, Song(0,"Hello Again", 200 , "pop")))
    assertEquals("Hello Again" , songService.findSongsById(0)?.title)
}
    @Test
    fun `updating a song that does not exist returns false `(){
        assertFalse(songService.updateSong(95, Song(95,"Can't Help Falling in Love", 179 , "pop")))
    }
@Test
fun `deleting a song that already  returns true `(){
    songService.addSong(Song(0,"Aliens", 167 , "Kpop"))
    assertTrue(songService.deleteSongs(0))
    assertEquals(0, songService.numberOfSongs())
}
    @Test
    fun `deleting a song that does not exist returns false `(){
        assertFalse(songService.deleteSongs(95))
    }
    @Test
    fun `searching by title is not case sensitive`(){
        songService.addSong(Song(0,"Aliens", 167 , "Kpop"))
        songService.addSong(Song(0,"Yesterday", 125 , "Rock"))
        assertEquals(1, songService.searchSongsByTitle("aliens").size)
    }
    @Test
    fun `searching with no matching  title returns empty list `(){
        songService.addSong(Song(0,"Aliens", 167 , "Kpop"))
        assertTrue(songService.searchSongsByTitle("abc").isEmpty())
    }
    @Test
    fun `IDs stay unique when adding a song after loading `(){
        songService.addSong(Song(0,"Aliens", 167 , "Kpop"))
        songService.addSong(Song(0,"Yesterday", 125 , "Rock"))
        songService.store()
        val loaded = SongService(XMLSerializer(File(tempDir, "songs.xml")))
        loaded.load()
        loaded.addSong(Song(0,"You Are My Destiny ", 162 , "pop"))
        val IDs = loaded.getSongs().map{it.id}
        assertEquals(IDs.size, IDs.toSet().size)
    }
}