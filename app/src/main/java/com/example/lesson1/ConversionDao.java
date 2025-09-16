package com.example.lesson1;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ConversionDao {
    @Insert
    void insert(Conversion conversion);

    @Query("SELECT * FROM conversions")
    List<Conversion> getAll();
}

