# 💪 GymFit Workout Planner

A simple, beginner-friendly Java console application that helps users plan their workouts, explore exercises for different muscle groups, and track their fitness progress.

GymFit allows users to create a fitness profile, get workout recommendations based on their fitness goals and experience level, and maintain a record of their workouts.

---

## ✨ Features

- 👤 **Member Profile:** Enter your name, age, body weight, fitness goal, and experience level.
- 🎯 **Fitness Goals:** Choose between building muscle, losing fat, or improving fitness.
- 🏋️ **Workout Recommendations:** Get exercise suggestions for different muscle groups.
- 💪 **Muscle Group Selection:** Choose from chest, back, shoulders, biceps, triceps, legs, abs, and full body.
- 📋 **Add Workouts:** Record your workout day, exercise, sets, repetitions, and weight.
- 📅 **Workout History:** View your previously recorded workouts.
- 📊 **Weekly Summary:** Track your total workouts, sets, and training volume over the last seven days.
- 🔄 **Interactive Menu:** Navigate through the application using simple numbered options.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Java Collections | Store workout records using ArrayList |
| Java Date and Time API | Record workout dates |
| Scanner | Accept user input |
| VS Code | Development environment |

---

## 📂 Project Structure

```text
GymWorkoutPlanner/
│
├── Member.java
├── Workout.java
├── GymPlanner.java
└── README.md
```

### Java Classes

- **Member.java:** Stores member information, provides workout recommendations, and contains the main method.
- **Workout.java:** Stores workout details and calculates training volume.
- **GymPlanner.java:** Manages workout records, displays workout history, and generates weekly summaries.

---

## 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

- Java JDK 17 or later
- Visual Studio Code or any Java-compatible IDE

You can check whether Java is installed by running:

```bash
java -version
```

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/GymWorkoutPlanner.git
```

Replace `YOUR-USERNAME` with your GitHub username.

### 2️⃣ Open the Project

Navigate to the project directory:

```bash
cd GymWorkoutPlanner
```

### 3️⃣ Compile the Java Files

```bash
javac Member.java Workout.java GymPlanner.java
```

### 4️⃣ Run the Application

```bash
java Member
```

The application will start in your terminal.

---

## 🖥️ Sample Output

```text
===== GYMFIT WORKOUT PLANNER =====

Enter your name: Vishwa
Enter your age: 18
Enter your body weight in kg: 65

===== SELECT YOUR FITNESS GOAL =====
1. Build Muscle
2. Lose Fat
3. Improve Fitness

Enter choice: 1

===== SELECT YOUR EXPERIENCE =====
1. Beginner
2. Intermediate
3. Advanced

Enter choice: 1

===== MEMBER PROFILE =====
Name: Vishwa
Age: 18
Body Weight: 65.0 kg
Goal: Build Muscle
Experience: Beginner

===== MAIN MENU =====
1. Get Workout Recommendation
2. Add Workout
3. View Workout History
4. Weekly Summary
5. Exit

Enter choice:
```

---

## 🏋️ Available Muscle Groups

| Muscle Group | Example Exercises |
|---|---|
| Chest | Push-ups, Bench Press, Chest Fly |
| Back | Lat Pulldown, Seated Row, Dumbbell Row |
| Shoulders | Shoulder Press, Lateral Raise, Front Raise |
| Biceps | Dumbbell Curl, Hammer Curl, Barbell Curl |
| Triceps | Triceps Pushdown, Overhead Extension, Bench Dips |
| Legs | Bodyweight Squats, Leg Press, Lunges |
| Abs | Crunches, Plank, Leg Raises |
| Full Body | Bodyweight Squats, Push-ups, Walking |

---

## 📊 Workout Tracking

GymFit calculates workout volume using the following formula:

```text
Workout Volume = Sets × Repetitions × Weight
```

For example:

```text
Sets: 3
Repetitions: 10
Weight: 20 kg

Workout Volume = 3 × 10 × 20
Workout Volume = 600 kg
```

The weekly summary displays the number of workouts, total sets, and total training volume recorded during the last seven days.

---

## 💾 Data Storage

Currently, GymFit stores workout records in an `ArrayList` while the application is running.

**Note:** Workout history is not permanently saved. All workout records are cleared when the application is closed.

A future version could include file storage or a database to save workout history permanently.

---

## 🎯 Project Objective

The main objective of GymFit is to provide a simple workout planning and tracking system for beginners and fitness enthusiasts.

The project demonstrates the use of Java classes, objects, constructors, encapsulation, collections, loops, conditional statements, and user input handling.

---

## 🔮 Future Improvements

- 💾 Permanent workout data storage
- 📈 Progress tracking and workout statistics
- 🗓️ Personalized weekly workout schedules
- 🏆 Fitness achievements and milestones
- 🖥️ A graphical user interface
- 🔐 User accounts and login functionality

---

## 👨‍💻 Author

**Vishwa Teja**

Bachelor of Technology — Computer Science and Engineering

---

⭐ If you find this project useful, consider giving it a star on GitHub!

Made with 💙 using Java.