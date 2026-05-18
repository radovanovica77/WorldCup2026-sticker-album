package com.example.worldcup2026.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.worldcup2026.data.local.dao.SectionDao
import com.example.worldcup2026.data.local.dao.StickerDao
import com.example.worldcup2026.data.local.dao.TeamDao
import com.example.worldcup2026.data.local.entity.SectionEntity
import com.example.worldcup2026.data.local.entity.StickerEntity
import com.example.worldcup2026.data.local.entity.TeamEntity

@Database(
    entities = [
        SectionEntity::class,
        TeamEntity::class,
        StickerEntity::class
    ],
    version = 3,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun sectionDao(): SectionDao
    abstract fun teamDao(): TeamDao
    abstract fun stickerDao(): StickerDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS stickers_new (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        teamId INTEGER,
                        code TEXT NOT NULL,
                        number INTEGER NOT NULL,
                        name TEXT NOT NULL,
                        type TEXT NOT NULL,
                        isOwned INTEGER NOT NULL DEFAULT 0,
                        quantity INTEGER NOT NULL DEFAULT 0,
                        FOREIGN KEY(teamId) REFERENCES teams(id) ON DELETE CASCADE,
                        UNIQUE(code)
                    )
                """)
                db.execSQL("INSERT OR IGNORE INTO stickers_new SELECT * FROM stickers")
                db.execSQL("DROP TABLE stickers")
                db.execSQL("ALTER TABLE stickers_new RENAME TO stickers")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_stickers_teamId ON stickers(teamId)")
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS index_stickers_code ON stickers(code)")
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS sections_new (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        name TEXT NOT NULL,
                        type TEXT NOT NULL,
                        orderIndex INTEGER NOT NULL,
                        UNIQUE(name)
                    )
                """)
                db.execSQL("INSERT OR IGNORE INTO sections_new SELECT * FROM sections")
                db.execSQL("DROP TABLE sections")
                db.execSQL("ALTER TABLE sections_new RENAME TO sections")
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS index_sections_name ON sections(name)")
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS index_teams_groupName_name ON teams(groupName, name)")
            }
        }
    }
}