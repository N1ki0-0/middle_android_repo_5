package com.yandex.practicum.middle_homework_5.buildsrc

import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.tasks.TaskAction
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

abstract class FindUntranslatedStringsTask : DefaultTask() {

    @TaskAction
    fun run() {
        val resDir = File(project.projectDir, "src/main/res")
        val base = File(resDir, "values/strings.xml")
        if (!base.exists()) return

        val baseIds = readIds(base)
        val locales = resDir.listFiles { f -> f.isDirectory && f.name.startsWith("values-") }
            ?.toList().orEmpty()

        val missing = buildMap {
            for (dir in locales) {
                val loc = File(dir, "strings.xml")
                val ids = if (loc.exists()) readIds(loc) else emptyList()
                val miss = baseIds.filterNot(ids::contains)
                if (miss.isNotEmpty()) put(dir.name, miss)
            }
        }

        if (missing.isNotEmpty()) {
            val msg = buildString {
                appendLine("Missing translations")
                missing.forEach { (loc, ids) ->
                    appendLine("=== $loc ===")
                    appendLine(ids.joinToString("\n"))
                }
            }
            throw GradleException(msg)
        }
    }

    private fun readIds(file: File): List<String> {
        val doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
        val nodes = doc.getElementsByTagName("string")
        return (0 until nodes.length).mapNotNull { i ->
            nodes.item(i).attributes?.getNamedItem("name")?.nodeValue
        }
    }
}