package com.blue.glassesapp.core.db.helper;

import android.content.Context;
import android.content.ContextWrapper;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import java.io.IOException;

public class DataBaseContext extends ContextWrapper {
    public DataBaseContext(Context base) {
        super(base);
    }

    /**
     * Get database path; create it automatically if it does not exist.
     */
//    @Override
//    public File getDatabasePath(String name) {
//        //Check whether an SD card exists
//        String dbPath = FileUtil.INSTANCE.getDbFolder() + name;//Database path
//        FileUtil.INSTANCE.getDbFolder();
//        //Whether the database file was created successfully
//        //Check whether the file exists; create it if not.
//        File dbFile = new File(dbPath);
//        if (!dbFile.exists()) {
//            try {
//                dbFile.createNewFile();//Create file
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//        //Return database file object
//        return dbFile;
//    }

    @Override
    public SQLiteDatabase openOrCreateDatabase(
            String name, int mode,
            SQLiteDatabase.CursorFactory factory
    ) {
        return SQLiteDatabase.openOrCreateDatabase(getDatabasePath(name), null);
    }


    @Override
    public SQLiteDatabase openOrCreateDatabase(
            String name, int mode,
            SQLiteDatabase.CursorFactory factory,
            DatabaseErrorHandler errorHandler
    ) {
        return SQLiteDatabase.openOrCreateDatabase(getDatabasePath(name), null);
    }
}
