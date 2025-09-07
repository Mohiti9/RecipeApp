package com.recipe.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.recipe.data.entity.EquipmentEntity
import com.recipe.data.entity.IngredientEntity
import com.recipe.data.entity.InstructionStepEntity
import com.recipe.data.entity.RecipeEntity
import com.recipe.data.entity.SimilarRecipesEntity
import com.recipe.data.local.dao.EquipmentDao
import com.recipe.data.local.dao.IngredientDao
import com.recipe.data.local.dao.InstructionDao
import com.recipe.data.local.dao.RecipeDao
import com.recipe.data.local.dao.RecipeDetailsDao
import com.recipe.data.local.dao.SimilarRecipesDao

@Database(entities = [RecipeEntity::class, IngredientEntity::class, InstructionStepEntity::class , EquipmentEntity::class , SimilarRecipesEntity::class], version = 2, exportSchema = false)
abstract class AppDataBase : RoomDatabase() {

    abstract fun recipeDao(): RecipeDao
    abstract fun ingredientDao(): IngredientDao
    abstract fun instructionDao(): InstructionDao
    abstract fun equipmentDao(): EquipmentDao
    abstract fun similarRecipesDao(): SimilarRecipesDao
    abstract fun recipeDetailsDao(): RecipeDetailsDao


}