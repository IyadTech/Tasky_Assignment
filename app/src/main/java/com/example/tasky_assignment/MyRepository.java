package com.example.tasky_assignment;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

public class MyRepository {
    private UserDao userDao;

    public MyRepository(Application application) {
        Tasky_DataBase db= Tasky_DataBase.getDatabase(application);
        userDao = db.userDao();
    }
    @Insert
    void insertUser(User user){
        Tasky_DataBase.databaseWriteExecutor.execute(() -> {
            userDao.insertUser(user);
        });
    };
    @Update
    void updateUser(User user){
        Tasky_DataBase.databaseWriteExecutor.execute(() -> {
            userDao.updateUser(user);
        });
    };
    @Delete
    void deleteUser(User user){
        Tasky_DataBase.databaseWriteExecutor.execute(() -> {
            userDao.deleteUser(user);
        });
    };

    LiveData<List<User>> getAllUser(){
        return userDao.getAllUser();
    };

    LiveData<User> getUserByUserId(int userId){
   return userDao.getUserByUserId(userId);
    };

    LiveData<User> getUserByEmail(String email){
        return  userDao.getUserByEmail(email);
    };
}
