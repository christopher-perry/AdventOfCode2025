package parser

import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import java.io.BufferedReader
import java.io.FileReader
import java.io.IOException

object InputParser {
    private const val PATH = "resources/input/"
    private val LOG: Logger = LogManager.getLogger(InputParser::class.java)

    @JvmStatic
    fun parseInput(fileName: String): List<String> {
        val path = PATH + fileName
        val result: MutableList<String> = ArrayList()
        try {
            BufferedReader(FileReader(path)).use { reader ->
                var line: String
                while ((reader.readLine().also { line = it }) != null) {
                    result.add(line)
                    LOG.trace(line)
                }
            }
        } catch (ioe: IOException) {
            LOG.error("Exception in reading file: ", ioe)
        }
        return result
    }
}
