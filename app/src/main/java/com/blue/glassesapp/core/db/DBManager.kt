package com.blue.glassesapp.core.db

import android.content.Context
import com.blue.glassesapp.core.db.dao.DaoMaster
import com.blue.glassesapp.core.db.dao.DaoSession
import com.blue.glassesapp.core.db.dao.GlassesRecordModelDao
import com.blue.glassesapp.core.db.entity.GlassesRecordModel
import org.greenrobot.greendao.database.Database

object DBManager {
    private const val DB_NAME = "glassesapp-db"
    private var daoSession: DaoSession? = null
    private var database: Database? = null

    /**
     * Initialize the database; call only once in Application.
     */
    @Synchronized
    fun init(context: Context) {
        if (daoSession == null) {
            val helper = DaoMaster.DevOpenHelper(context, DB_NAME)
            database = helper.writableDb
            val daoMaster = DaoMaster(database)
            daoSession = daoMaster.newSession()
        }
    }


    /**
     * Get DaoSession
     */
    fun getDaoSession(): DaoSession {
        return daoSession ?: throw IllegalStateException("DBManager not initialized")
    }

    /**
     * Get specified Dao
     */
    fun <T> getDao(daoClass: Class<T>): T {
        return getDaoSession().javaClass.getMethod("get${daoClass.simpleName}")
            .invoke(getDaoSession()) as T
    }

    /**
     * Clear cache
     */
    fun clear() {
        daoSession?.clear()
    }

    /**
     * Insert glasses request record data
     */
    fun writeGlassesRequestRecord(record: GlassesRecordModel) {
        getDao(GlassesRecordModelDao::class.java).insert(record)
    }

    /**
     * Close database
     */
    fun close() {
        daoSession?.clear()
        database?.close()
        daoSession = null
        database = null
    }


    /**
     * Query glasses request record data by page
     */
    fun queryGlassesRequestRecord(page: Int, pageSize: Int): List<GlassesRecordModel> {
        return getDao(GlassesRecordModelDao::class.java).queryBuilder()
            .orderDesc(GlassesRecordModelDao.Properties.Timestamp,GlassesRecordModelDao.Properties.Id)
            .offset((page - 1) * pageSize)
            .limit(pageSize)
            .list()
    }
}