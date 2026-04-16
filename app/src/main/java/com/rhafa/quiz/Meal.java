package com.rhafa.quiz;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "meal")
public class Meal {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String description;
    public String date;
}
