package com.rhafa.quiz;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;
@Dao
public interface MealDao {

    @Insert
    void insert(Meal meal);

    @Delete
    void delete(Meal meal);

    @Query("SELECT * FROM meal ORDER BY id DESC")
    LiveData<List<Meal>> getAllMeals();

    @Query("SELECT * FROM meal WHERE name LIKE '%' || :query || '%'")
    LiveData<List<Meal>> searchMeals(String query);
}
