package com.example.tasky_assignment;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
@Database(entities = {User.class}, version = 1,exportSchema = false)
@TypeConverters({Converters.class})
public abstract class  Tasky_DataBase extends RoomDatabase {
    public abstract UserDao userDao();

    private static volatile Tasky_DataBase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static Tasky_DataBase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (Tasky_DataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    Tasky_DataBase.class, "event_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
