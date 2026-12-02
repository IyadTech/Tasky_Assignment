package com.example.tasky_assignment;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import java.util.List;

public class MyViewModel extends AndroidViewModel {
    MyRepository repository;
    public MyViewModel(@NonNull Application application) {
        super(application);
        repository=new MyRepository(application);
    }
    @Insert
    void insertUser(User user){
        repository.insertUser(user);
    };
    @Update
    void updateUser(User user){
        repository.updateUser(user);
    };
    @Delete
    void deleteUser(User user){
        repository.deleteUser(user);
    };

    LiveData<List<User>> getAllUser(){
        return repository.getAllUser();
    };

    LiveData<User> getUserByUserId(int userId){
        return repository.getUserByUserId(userId);
    };

    LiveData<User> getUserByEmail(String email){
        return  repository.getUserByEmail(email);
    };
}
