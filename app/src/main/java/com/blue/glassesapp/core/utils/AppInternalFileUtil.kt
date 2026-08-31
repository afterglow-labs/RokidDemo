package com.blue.glassesapp.core.utils

import android.app.Application
import java.io.File

/**
 * Utility class responsible for file management.
 */
object AppInternalFileUtil {
    lateinit var context: Application
    lateinit var recordPath: String

    fun init(context: Application) {
        this.context = context
        // Internal storage record path
        recordPath = "${AppInternalFileUtil.context.filesDir.absolutePath}/record/"
    }


    /**
     * Whether the record folder exists
     */
    fun isRecordFileExist(): Boolean {
        return File(recordPath).exists()
    }

    /**
     * Create and store a record file, then return its path.
     * Pass in file name
     */
    fun createRecordFile(fileName: String): String {
        return "${recordPath}$fileName"
    }


}