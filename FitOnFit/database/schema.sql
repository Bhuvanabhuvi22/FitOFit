-- Create database
CREATE DATABASE IF NOT EXISTS fitonfit_db;
USE fitonfit_db;

-- Users table
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    age INT,
    weight DOUBLE,
    height DOUBLE,
    fitness_goal VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Progress table
CREATE TABLE progress (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    date DATE NOT NULL,
    workout_type VARCHAR(50),
    duration INT,
    calories_burned INT,
    exercise_name VARCHAR(100),
    sets INT,
    reps INT,
    weight DOUBLE,
    meal_type VARCHAR(50),
    food_name VARCHAR(100),
    calories INT,
    protein DOUBLE,
    carbs DOUBLE,
    fats DOUBLE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_user_id ON progress(user_id);
CREATE INDEX idx_date ON progress(date);