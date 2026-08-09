package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        TaskEntity::class,
        HabitEntity::class,
        StreakEntity::class,
        TeamMemberEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class FlowStateDatabase : RoomDatabase() {

    abstract fun dao(): FlowStateDao

    companion object {
        @Volatile
        private var INSTANCE: FlowStateDatabase? = null

        fun getDatabase(context: Context): FlowStateDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FlowStateDatabase::class.java,
                    "flow_state_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
