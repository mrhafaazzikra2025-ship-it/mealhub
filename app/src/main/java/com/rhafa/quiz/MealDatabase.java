package com.rhafa.quiz;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
@Database(entities = {Meal.class}, version = 1)
public abstract class MealDatabase extends RoomDatabase {

    public abstract MealDao mealDao();

    private static MealDatabase instance;

    public static synchronized MealDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    MealDatabase.class,
                    "meal_db"
            ).fallbackToDestructiveMigration().build();
        }
        return instance;
    }
}
