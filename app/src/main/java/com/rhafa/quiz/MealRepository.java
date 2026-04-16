package com.rhafa.quiz;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class MealRepository {

    private MealDao mealDao;
    private LiveData<List<Meal>> allMeals;

    public MealRepository(Application app) {
        MealDatabase db = MealDatabase.getInstance(app);
        mealDao = db.mealDao();
        allMeals = mealDao.getAllMeals();
    }

    public void insert(Meal meal) {
        new Thread(() -> mealDao.insert(meal)).start();
    }

    public LiveData<List<Meal>> getAllMeals() {
        return allMeals;
    }

    public LiveData<List<Meal>> searchMeals(String query) {
        return mealDao.searchMeals(query);
    }
}
