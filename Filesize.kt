import java.io.File
import java.nio.file.Path

fun main() {
  println("File name?: ")
  val filename = readln()

  val filepath = File(filename)

  val size = filepath.length()
  
  println(size) 

}
