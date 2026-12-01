import java.util.*;
import java.time.*;

class Workout {

    private String day;
    private String muscle;
    private String exercise;
    private int sets;
    private int reps;
    private double weight;
    private LocalDateTime date;

    public Workout(String day, String muscle, String exercise,
                    int sets, int reps, double weight) {

        this.day = day;
        this.muscle = muscle;
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;

        date = LocalDateTime.now();
    }

    public int getSets() {
        return sets;
    }

    public double getVolume() {
        return sets * reps * weight;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void display() {

        System.out.println("\nExercise: " + exercise);
        System.out.println("Day: " + day);
        System.out.println("Muscle Group: " + muscle);
        System.out.println("Sets: " + sets);
        System.out.println("Repetitions: " + reps);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Volume: " + getVolume() + " kg");
        System.out.println("Date: " + date.toLocalDate());
    }
}


class GymPlanner {

    private Member member;
    private ArrayList<Workout> workouts;

    public GymPlanner(Member member) {

        this.member = member;
        workouts = new ArrayList<>();
    }

    public void addWorkout(Workout workout) {

        workouts.add(workout);

        System.out.println("\nWorkout added successfully!");
    }

    public void showWorkouts() {

        if (workouts.isEmpty()) {

            System.out.println("\nNo workouts recorded.");
            return;
        }

        System.out.println("\n===== WORKOUT HISTORY =====");

        for (Workout workout : workouts) {
            workout.display();
        }
    }

    public void showWeeklySummary() {

        LocalDateTime week = LocalDateTime.now().minusDays(7);

        int totalWorkouts = 0;
        int totalSets = 0;
        double totalVolume = 0;

        for (Workout workout : workouts) {

            if (!workout.getDate().isBefore(week)) {

                totalWorkouts++;
                totalSets += workout.getSets();
                totalVolume += workout.getVolume();
            }
        }

        System.out.println("\n===== WEEKLY SUMMARY =====");

        System.out.println("Member: " + member.getName());
        System.out.println("Total Workouts: " + totalWorkouts);
        System.out.println("Total Sets: " + totalSets);
        System.out.println("Total Volume: " + totalVolume + " kg");
    }
}


public class Member {

    private String name;
    private int age;
    private double bodyWeight;
    private String goal;
    private String experience;

    public Member(String name, int age, double bodyWeight,
                  String goal, String experience) {

        this.name = name;
        this.age = age;
        this.bodyWeight = bodyWeight;
        this.goal = goal;
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getBodyWeight() {
        return bodyWeight;
    }

    public String getGoal() {
        return goal;
    }

    public String getExperience() {
        return experience;
    }

    static Scanner sc = new Scanner(System.in);

    static String[] days = {
        "Monday", "Tuesday", "Wednesday",
        "Thursday", "Friday", "Saturday", "Sunday"
    };

    static String[] muscles = {
        "Chest", "Back", "Shoulders",
        "Biceps", "Triceps", "Legs", "Abs", "Full Body"
    };

    static String[][] exercises = {

        {"Push-ups", "Bench Press", "Chest Fly"},

        {"Lat Pulldown", "Seated Row", "Dumbbell Row"},

        {"Shoulder Press", "Lateral Raise", "Front Raise"},

        {"Dumbbell Curl", "Hammer Curl", "Barbell Curl"},

        {"Triceps Pushdown", "Overhead Extension", "Bench Dips"},

        {"Bodyweight Squats", "Leg Press", "Lunges"},

        {"Crunches", "Plank", "Leg Raises"},

        {"Bodyweight Squats", "Push-ups", "Walking"}
    };


    static int choose(String title, String[] options) {

        System.out.println("\n===== " + title + " =====");

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        System.out.print("Enter choice: ");

        while (true) {

            if (sc.hasNextInt()) {

                int choice = sc.nextInt();
                sc.nextLine();

                if (choice >= 1 && choice <= options.length) {
                    return choice - 1;
                }
            } else {
                sc.nextLine();
            }

            System.out.print("Invalid choice. Enter again: ");
        }
    }


    static int readNumber(String message, int min, int max) {

        System.out.print(message);

        while (true) {

            if (sc.hasNextInt()) {

                int number = sc.nextInt();
                sc.nextLine();

                if (number >= min && number <= max) {
                    return number;
                }
            } else {
                sc.nextLine();
            }

            System.out.print("Enter a value between "
                    + min + " and " + max + ": ");
        }
    }


    static double readWeight(String message) {

        System.out.print(message);

        while (true) {

            if (sc.hasNextDouble()) {

                double weight = sc.nextDouble();
                sc.nextLine();

                if (weight >= 0 && Double.isFinite(weight)) {
                    return weight;
                }
            } else {
                sc.nextLine();
            }

            System.out.print("Enter a valid weight: ");
        }
    }


    static void showRecommendation(Member member, int muscle) {

        System.out.println("\n===== YOUR WORKOUT RECOMMENDATION =====");

        System.out.println("Fitness Goal: " + member.getGoal());
        System.out.println("Experience: " + member.getExperience());
        System.out.println("Muscle Group: " + muscles[muscle]);

        System.out.println("\nSuggested Exercises:");

        for (String exercise : exercises[muscle]) {
            System.out.println("- " + exercise);
        }

        System.out.println("\nRecommended starting workout:");

        if (member.getExperience().equals("Beginner")) {

            System.out.println("Sets: 2");
            System.out.println("Repetitions: 10");

        } else if (member.getExperience().equals("Intermediate")) {

            System.out.println("Sets: 3");
            System.out.println("Repetitions: 10");

        } else {

            System.out.println("Sets: 3");
            System.out.println("Repetitions: 12");
        }

        if (member.getGoal().equals("Improve Fitness")) {
            System.out.println("Focus: Controlled movements and consistency.");
        }

        if (member.getGoal().equals("Build Muscle")) {
            System.out.println("Focus: Proper form and gradual progression.");
        }

        if (member.getGoal().equals("Lose Fat")) {
            System.out.println("Focus: Regular exercise and overall activity.");
        }

        System.out.println("\nThese are general starting suggestions.");
    }


    public static void main(String[] args) {

        System.out.println("===== GYMFIT WORKOUT PLANNER =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();

        while (name.isEmpty()) {

            System.out.print("Name cannot be empty. Enter again: ");
            name = sc.nextLine().trim();
        }

        int age = readNumber("Enter your age: ", 1, 120);

        double bodyWeight = readWeight("Enter your body weight in kg: ");

        String[] goals = {
            "Build Muscle",
            "Lose Fat",
            "Improve Fitness"
        };

        int goalChoice = choose("SELECT YOUR FITNESS GOAL", goals);

        String[] levels = {
            "Beginner",
            "Intermediate",
            "Advanced"
        };

        int levelChoice = choose("SELECT YOUR EXPERIENCE", levels);

        Member member = new Member(
            name,
            age,
            bodyWeight,
            goals[goalChoice],
            levels[levelChoice]
        );

        GymPlanner planner = new GymPlanner(member);

        System.out.println("\n===== MEMBER PROFILE =====");

        System.out.println("Name: " + member.getName());
        System.out.println("Age: " + member.getAge());
        System.out.println("Body Weight: " + member.getBodyWeight() + " kg");
        System.out.println("Goal: " + member.getGoal());
        System.out.println("Experience: " + member.getExperience());

        int choice;

        do {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Get Workout Recommendation");
            System.out.println("2. Add Workout");
            System.out.println("3. View Workout History");
            System.out.println("4. Weekly Summary");
            System.out.println("5. Exit");

            choice = readNumber("Enter choice: ", 1, 5);

            switch (choice) {

                case 1:

                    int muscle = choose("SELECT MUSCLE GROUP", muscles);

                    showRecommendation(member, muscle);

                    break;

                case 2:

                    int day = choose("SELECT WORKOUT DAY", days);

                    muscle = choose("SELECT MUSCLE GROUP", muscles);

                    int exercise = choose(
                        "SELECT EXERCISE",
                        exercises[muscle]
                    );

                    System.out.println("\nRecommended for beginners:");
                    System.out.println("2 sets of 10 repetitions.");

                    int settings = choose(
                        "WORKOUT SETTINGS",
                        new String[]{
                            "Use recommended values",
                            "Customize workout"
                        }
                    );

                    int sets = 2;
                    int reps = 10;

                    if (settings == 1) {

                        sets = readNumber("Enter sets (1-10): ", 1, 10);

                        reps = readNumber("Enter repetitions (1-30): ", 1, 30);
                    }

                    double weight = readWeight(
                        "Enter exercise weight in kg (0 for bodyweight): "
                    );

                    Workout workout = new Workout(
                        days[day],
                        muscles[muscle],
                        exercises[muscle][exercise],
                        sets,
                        reps,
                        weight
                    );

                    planner.addWorkout(workout);

                    break;

                case 3:

                    planner.showWorkouts();

                    break;

                case 4:

                    planner.showWeeklySummary();

                    break;

                case 5:

                    System.out.println("Thank you for using GymFit!");

                    break;
            }

        } while (choice != 5);

        sc.close();
    }
}