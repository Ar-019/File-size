import kotlin.io.path

fun main() {
  println("File name?: ")
  val filename = readln()

  val size =  filename.fileSize()
  
  println(size) 

}
