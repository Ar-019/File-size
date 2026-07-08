import java.io.File
import java.nio.file.Path
import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.Context
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.terminal
import com.github.ajalt.clikt.parameters.arguments.argument
import com.github.ajalt.clikt.parameters.arguments.multiple
import com.github.ajalt.clikt.parameters.options.flag
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.types.file
import com.github.ajalt.mordant.terminal.YesNoPrompt

fun main() {

class Hello : CliktCommand() {
  override fun help(context: Context): String {
    return "-d [filename] -file [filename]"
}

 }
val filename by option("-d", "-file")
  
  val filepath = File(filename)
  val size = filepath.length()

  println(size)
}
