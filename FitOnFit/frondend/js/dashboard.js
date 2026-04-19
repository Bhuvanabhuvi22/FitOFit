// API Base URL
const API_BASE_URL = 'http://localhost:8080/api';

// Check if user is logged in
document.addEventListener('DOMContentLoaded', function() {
    const userId = sessionStorage.getItem('userId');
    const username = sessionStorage.getItem('username');
    
    if (!userId) {
        window.location.href = 'index.html';
        return;
    }
    
    document.getElementById('username').textContent = username;
    loadDashboardData();
});

// Load Dashboard Data
async function loadDashboardData() {
    const userId = sessionStorage.getItem('userId');
    
    try {
        const response = await fetch(`${API_BASE_URL}/progress/user/${userId}`);
        const progress = await response.json();
        
        updateSummaryCards(progress);
        displayProgress(progress);
    } catch (error) {
        console.error('Error loading dashboard data:', error);
    }
}

// Update Summary Cards
function updateSummaryCards(progress) {
    let totalWorkouts = 0;
    let totalCaloriesBurned = 0;
    let totalMeals = 0;
    let totalCalories = 0;
    
    progress.forEach(item => {
        if (item.workoutType) {
            totalWorkouts++;
            totalCaloriesBurned += item.caloriesBurned || 0;
        }
        if (item.mealType) {
            totalMeals++;
            totalCalories += item.calories || 0;
        }
    });
    
    document.getElementById('totalWorkouts').textContent = totalWorkouts;
    document.getElementById('totalCaloriesBurned').textContent = totalCaloriesBurned;
    document.getElementById('totalMeals').textContent = totalMeals;
    document.getElementById('totalCalories').textContent = totalCalories;
}

// Display Progress
function displayProgress(progress) {
    const progressList = document.getElementById('progressList');
    progressList.innerHTML = '';
    
    if (progress.length === 0) {
        progressList.innerHTML = '<p>No progress data yet. Start logging your workouts and meals!</p>';
        return;
    }
    
    progress.slice(0, 10).forEach(item => {
        const itemDiv = document.createElement('div');
        itemDiv.className = `progress-item ${item.workoutType ? 'workout' : 'meal'}`;
        
        if (item.workoutType) {
            itemDiv.innerHTML = `
                <div class="date">${new Date(item.date).toLocaleDateString()}</div>
                <div class="title">🏋️ Workout: ${item.workoutType} - ${item.exerciseName}</div>
                <div class="details">
                    <span>Duration: ${item.duration} min</span>
                    <span>Calories: ${item.caloriesBurned}</span>
                    <span>Sets: ${item.sets}</span>
                    <span>Reps: ${item.reps}</span>
                    <span>Weight: ${item.weight} kg</span>
                </div>
            `;
        } else {
            itemDiv.innerHTML = `
                <div class="date">${new Date(item.date).toLocaleDateString()}</div>
                <div class="title">🍽️ Meal: ${item.mealType} - ${item.foodName}</div>
                <div class="details">
                    <span>Calories: ${item.calories}</span>
                    <span>Protein: ${item.protein}g</span>
                    <span>Carbs: ${item.carbs}g</span>
                    <span>Fats: ${item.fats}g</span>
                </div>
            `;
        }
        
        progressList.appendChild(itemDiv);
    });
}

// Workout Modal Functions
function showWorkoutForm() {
    document.getElementById('workoutModal').style.display = 'block';
}

function closeWorkoutModal() {
    document.getElementById('workoutModal').style.display = 'none';
}

// Handle Workout Log
async function handleWorkoutLog(event) {
    event.preventDefault();
    
    const workoutData = {
        userId: sessionStorage.getItem('userId'),
        workoutType: document.getElementById('workoutType').value,
        duration: document.getElementById('duration').value,
        caloriesBurned: document.getElementById('caloriesBurned').value,
        exerciseName: document.getElementById('exerciseName').value,
        sets: document.getElementById('sets').value,
        reps: document.getElementById('reps').value,
        weight: document.getElementById('weight').value
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/progress/workout`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(workoutData)
        });
        
        const data = await response.json();
        
        if (response.ok) {
            alert('Workout logged successfully!');
            closeWorkoutModal();
            loadDashboardData();
        } else {
            alert(data.error || 'Failed to log workout');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('An error occurred while logging workout');
    }
}

// Meal Modal Functions
function showMealForm() {
    document.getElementById('mealModal').style.display = 'block';
}

function closeMealModal() {
    document.getElementById('mealModal').style.display = 'none';
}

// Handle Meal Log
async function handleMealLog(event) {
    event.preventDefault();
    
    const mealData = {
        userId: sessionStorage.getItem('userId'),
        mealType: document.getElementById('mealType').value,
        foodName: document.getElementById('foodName').value,
        calories: document.getElementById('calories').value,
        protein: document.getElementById('protein').value,
        carbs: document.getElementById('carbs').value,
        fats: document.getElementById('fats').value
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/progress/nutrition`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(mealData)
        });
        
        const data = await response.json();
        
        if (response.ok) {
            alert('Meal logged successfully!');
            closeMealModal();
            loadDashboardData();
        } else {
            alert(data.error || 'Failed to log meal');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('An error occurred while logging meal');
    }
}

// Load Progress by Period
async function loadProgress(period) {
    const userId = sessionStorage.getItem('userId');
    let url = `${API_BASE_URL}/progress/user/${userId}`;
    
    if (period === 'weekly') {
        url += '/weekly';
    } else if (period === 'monthly') {
        url += '/monthly';
    }
    
    try {
        const response = await fetch(url);
        const progress = await response.json();
        displayProgress(progress);
    } catch (error) {
        console.error('Error loading progress:', error);
    }
}

// View Progress Section
function viewProgress() {
    document.getElementById('progressSection').scrollIntoView({ behavior: 'smooth' });
}

// Logout Function
function logout() {
    sessionStorage.clear();
    window.location.href = 'index.html';
}

// Close modals when clicking outside
window.onclick = function(event) {
    const workoutModal = document.getElementById('workoutModal');
    const mealModal = document.getElementById('mealModal');
    
    if (event.target === workoutModal) {
        closeWorkoutModal();
    }
    if (event.target === mealModal) {
        closeMealModal();
    }
}