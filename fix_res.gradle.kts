import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.semantics.error
import kotlin.io.walkTopDown
import kotlin.text.lowercase

tasks.register("fixResourceNaming") {
    group = "verification"
    description = "Renames resource files with uppercase letters to lowercase to meet Android requirements."

    doLast {
        val resDir = file("src/main/res") // Paths are relative to the project root where the script is applied
        if (!resDir.exists()) {
            logger.warn("Resource directory not found at ${resDir.absolutePath}")
            return@doLast
        }

        var fixCount = 0
        resDir.walkTopDown().forEach { file ->
            // Check if it's a file (not a directory) and contains uppercase letters
            if (file.isFile && file.name.any { it.isUpperCase() }) {
                val newName = file.name.lowercase()
                val destination = file.parentFile.resolve(newName)

                if (destination.exists()) {
                    logger.error("Cannot rename ${file.name} to $newName: Destination already exists!")
                } else {
                    logger.lifecycle("Renaming: ${file.path} -> $newName")
                    if (file.renameTo(destination)) {
                        fixCount++
                    } else {
                        logger.error("Failed to rename ${file.name}")
                    }
                }
            }
        }

        if (fixCount > 0) {
            logger.lifecycle("Successfully fixed $fixCount files.")
        } else {
            logger.lifecycle("No incorrectly named resource files found.")
        }
    }
}
