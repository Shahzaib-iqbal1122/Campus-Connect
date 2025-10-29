package com.example.myuniversityproject.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.util.Log;

import com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic.AcademicModelClass;
import com.example.myuniversityproject.admin.AddClub.ShowAllClub.ShowAllClubModelClass;
import com.example.myuniversityproject.admin.AddClub.UserJoinedClub.StudentJoinedClubModelClass;
import com.example.myuniversityproject.admin.AddUser.showAllUser.UserModel;
import com.example.myuniversityproject.admin.Admin.showallAdmin.AdminModelClass;
import com.example.myuniversityproject.admin.AllProfessor.ListOfProfessor.ProfessorModelClass;
import com.example.myuniversityproject.admin.Discussion.DiscussionModel;
import com.example.myuniversityproject.admin.EmergencyContects.EmergencyContactModel;
import com.example.myuniversityproject.admin.Faculty.showAllFaculty.FacultyModelClass;
import com.example.myuniversityproject.admin.Grade.showAllGrade.GradeModelClass;
import com.example.myuniversityproject.admin.Location.LocationModelClass;
import com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin.DandSModelClass;
import com.example.myuniversityproject.admin.addEvent.showallEvent.AdminEventModel;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;
import com.example.myuniversityproject.bottomBarButtom.notification.NotificationModelClass;
import com.example.myuniversityproject.functionalActivities.ClubSpahre.ClubActivityModelClass;
import com.example.myuniversityproject.functionalActivities.Emergency.ContactModelClass;
import com.example.myuniversityproject.functionalActivities.EventHorizon.EventModelClass;
import com.google.android.gms.maps.model.LatLng;

import org.mindrot.jbcrypt.BCrypt;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseHelper extends SQLiteOpenHelper {

    //database name
    private static final String DATABASE_NAME = "campus_connect.db";// database ka name

    //tables and column  names
    private static final String TABLE_USERS = "Users";
    public static final String TABLE_ADMIN = "admin";

    public static final String COLUMN_ADMIN_ID = "id";
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_DEGREE = "degree";

    private static final String COLUMN_SEMESTER = "semester";

    // Events Table
    private static final String TABLE_EVENTS = "Events";
    private static final String COLUMN_ID = "event_id";
    private static final String COLUMN_NAME = "event_name";
    private static final String COLUMN_DESCRIPTION = "event_description";
    private static final String COLUMN_IMAGE = "event_image";  // Yeh image ka URL store karega


    //notification table
    private static final String TABLE_NOTIFICATION = "Notification";
    private static final String COLUMN_NOTIFICATION_ID = "notification_id";
    private static final String COLUMN_NOTIFICATION_NAME = "notification_name";
    private static final String COLUMN_NOTIFICATION_DESCRIPTION = "notification_description";

    private static final String TABLE_CLUB_ACTIVITIES = "club_activities";
    private static final String TABLE_USER_ACTIVITIES = "user_club_activities";


    private static final String COLUMN_CLUB_ID = "club_id";
    private static final String COLUMN_CLUB_NAME = "club_name";
    private static final String COLUMN_CLUB_DESCRIPTION = "club_dec";
    public static final String COLUMN_IMAGE_URL = "activity_image";




    public static final String ID = "id";
    public static final String COLUMN_USER_ACTIVITY_ID = "user_id";
    public static final String COLUMN__CLUB_ACTIVITY_ID = "club_id";

    // Table and columns
    public static final String TABLE_EMERGENCY = "emergency_contacts";
    private static final String COLUMN_CONTECT_ID = "id";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_CONTACT_NAME = "contact_name";
    public static final String COLUMN_PHONE_NUMBER = "phone_number";

    public static final String TABLE_LOCATIONS = "locations";
    public static final String COLUMN_LOCATION_ID = "id";
    public static final String COLUMN_LOCATION_NAME = "name";
    public static final String COLUMN_LATITUDE = "latitude";
    public static final String COLUMN_LONGITUDE = "longitude";




    private static final int DATABASE_VERSION = 8;  //database ka version




    //constructor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        addAdmin();
   }


    @Override
    public void onCreate(SQLiteDatabase db) {
        //SQL QUERY JO USER TABLE Banata HA
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + " ("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USERNAME + " TEXT UNIQUE NOT NULL, "
                + COLUMN_PASSWORD + " TEXT NOT NULL, "
                + COLUMN_EMAIL + " TEXT UNIQUE NOT NULL, "
                + COLUMN_DEGREE + " TEXT DEFAULT 'Not Available',"
                + COLUMN_SEMESTER + " INTEGER DEFAULT 1"// ✅ Adding degree column
                + ")";
        db.execSQL(CREATE_USERS_TABLE);

        String createTable = "CREATE TABLE AcademicSchedule (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +  // ✅ Unique ID for each entry
                "user_id INTEGER, " +                        // ✅ Foreign key reference to Users table
                "course_codes TEXT, " +
                "days TEXT, " +
                "times TEXT, " +
                "FOREIGN KEY(user_id) REFERENCES Users(user_id))";  // ✅ Ensure foreign key reference
        db.execSQL(createTable);

        String CREATE_FACULTY_TABLE = "CREATE TABLE Faculty ("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER, " +
                "professor_name TEXT , " +
                "FOREIGN KEY(user_id) REFERENCES Users(user_id) ON DELETE CASCADE)";
        db.execSQL(CREATE_FACULTY_TABLE);

        String CREATE_PROFESSOR_TABLE = "CREATE TABLE AllProfessors (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "professorName TEXT, " +
                "Professor_department TEXT, " +
                "semesterNo INTEGER)";
        db.execSQL(CREATE_PROFESSOR_TABLE);

        String createGradesTable = "CREATE TABLE Grades (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER, " +
                "course_codes TEXT, " +
                "grade_list TEXT, " +              // Sare grades yahan store honge
                "FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE)";
        db.execSQL(createGradesTable);

        String CREATE_EVENTS_TABLE = "CREATE TABLE Events (" +
                "event_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "event_name TEXT NOT NULL, " +
                "event_description TEXT, " +
                "event_image TEXT)"; // BLOB type for storing image

        db.execSQL(CREATE_EVENTS_TABLE);


        String CREATE_NOTIFICATION_TABLE = "CREATE TABLE Notification (" +
                "notification_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "notification_name TEXT NOT NULL, " +
                "notification_description TEXT) ";

        db.execSQL(CREATE_NOTIFICATION_TABLE);

        // ✅ Create club_activities table (Admin adds activities)
        String CREATE_CLUB_ACTIVITIES_TABLE = "CREATE TABLE " + TABLE_CLUB_ACTIVITIES + " (" +
                COLUMN_CLUB_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_CLUB_NAME + " TEXT NOT NULL, " +
                COLUMN_CLUB_DESCRIPTION + " TEXT NOT NULL, " +
                COLUMN_IMAGE_URL + " TEXT NOT NULL)";
        db.execSQL(CREATE_CLUB_ACTIVITIES_TABLE);

// ✅ Create user_activities table (Users join activities)
        String CREATE_USER_ACTIVITIES_TABLE = "CREATE TABLE " + TABLE_USER_ACTIVITIES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USER_ACTIVITY_ID + " INTEGER NOT NULL, " +   // user_id
                "username TEXT NOT NULL, " +                        // ✅ added username column
                COLUMN__CLUB_ACTIVITY_ID + " INTEGER NOT NULL, " +  // club_id
                "FOREIGN KEY (" + COLUMN_USER_ACTIVITY_ID + ") REFERENCES Users(user_id) ON UPDATE CASCADE ON DELETE CASCADE, " +
                "FOREIGN KEY (" + COLUMN__CLUB_ACTIVITY_ID + ") REFERENCES " + TABLE_CLUB_ACTIVITIES + "(" + COLUMN_CLUB_ID + ") ON DELETE CASCADE)";
        db.execSQL(CREATE_USER_ACTIVITIES_TABLE);

        String CREATE_DISCUSSION_TABLE = "CREATE TABLE Discussion (" +
                "discussion_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER NOT NULL, " +
                "discussion_text TEXT NOT NULL, " +
                "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE)";
        db.execSQL(CREATE_DISCUSSION_TABLE);


        String CREATE_TABLE_EMERGENCY =
                "CREATE TABLE " + TABLE_EMERGENCY + " (" +
                        COLUMN_CONTECT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_CATEGORY + " TEXT NOT NULL, " +
                        COLUMN_CONTACT_NAME + " TEXT NOT NULL, " +
                        COLUMN_PHONE_NUMBER + " TEXT NOT NULL);";
        db.execSQL(CREATE_TABLE_EMERGENCY);


        String CREATE_ADMIN_TABLE = "CREATE TABLE " + TABLE_ADMIN + " (" +
                COLUMN_ADMIN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_EMAIL + " TEXT UNIQUE," +
                COLUMN_PASSWORD + " TEXT" +
                ")";
        db.execSQL(CREATE_ADMIN_TABLE);

        String CREATE_LOCATIONS_TABLE = "CREATE TABLE " + TABLE_LOCATIONS + "("
                + COLUMN_LOCATION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_LOCATION_NAME + " TEXT,"
                + COLUMN_LATITUDE + " REAL,"
                + COLUMN_LONGITUDE + " REAL"
                + ")";
        db.execSQL(CREATE_LOCATIONS_TABLE);




    }
   // REFERENCES Users(id))"

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        //Log.d("Database Upgrade", "Upgrading database from version " + oldVersion + " to " + newVersion);

        if (oldVersion < 8) {
           // db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + COLUMN_DEGREE + " TEXT DEFAULT 'Not Available'");
           // db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + COLUMN_SEMESTER + " INTEGER DEFAULT 1");
           // db.execSQL("DROP TABLE IF EXISTS AcademicSchedule");
          //  db.execSQL("DROP TABLE IF EXISTS Faculty");
           // db.execSQL("DROP TABLE IF EXISTS Grades");
            //db.execSQL("DROP TABLE IF EXISTS Events");
           // db.execSQL("DROP TABLE IF EXISTS Notification");
           // db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER_ACTIVITIES);
           // db.execSQL("DROP TABLE IF EXISTS " + TABLE_CLUB_ACTIVITIES);
//            db.execSQL("DROP TABLE IF EXISTS EmergencyContacts");
//            db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADMIN);
//            onCreate(db);
//            db.execSQL("DROP TABLE IF EXISTS AllProfessors");
//            onCreate(db);

            db.execSQL("ALTER TABLE AllProfessors ADD COLUMN semesterNo INTEGER DEFAULT 0");


        }
    }
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true); // ✅ Enable Foreign Keys
    }

    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        db.execSQL("PRAGMA foreign_keys=ON;");
    }

    //user ko database ma add krny ka method
    public long addUser(String username, String password, String email) {
        long id = -1;
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            ContentValues values = new ContentValues();
            values.put(COLUMN_USERNAME, username);
            String hashPassword = BCrypt.hashpw(password, BCrypt.gensalt(10));
            values.put(COLUMN_PASSWORD, hashPassword);
            values.put(COLUMN_EMAIL, email);
            values.put(COLUMN_DEGREE, "Not Available");// 👈 Default degree for new users

            id = db.insertOrThrow(TABLE_USERS, null, values);
            Log.d("DEBUG", "User added with ID: " + id);
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Error inserting user: " + e.getMessage());
        }
        return id;
    }

    //get user for admin
    public List<UserModel> getAllUsersForAdmin() {
        List<UserModel> userList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_USER_ID + ", " + COLUMN_USERNAME + ", " + COLUMN_EMAIL +
                " FROM " + TABLE_USERS;
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID));
                String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                String email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
                UserModel user = new UserModel(id, username, email);
                userList.add(user);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return userList;
    }

    public List<DandSModelClass> getAllDandSForAdmin() {
        List<DandSModelClass> DandSList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_USER_ID + ", " + COLUMN_USERNAME + ", " + COLUMN_DEGREE +
                ", " + COLUMN_SEMESTER +
                " FROM " + TABLE_USERS;
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID));
                String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                String degree = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEGREE));
                String semester = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SEMESTER));
                DandSModelClass DandS = new DandSModelClass(id,username,degree,semester);
                DandSList.add(DandS);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return DandSList;
    }

    public boolean deleteUser(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete("Users", "user_id = ?", new String[]{String.valueOf(userId)});
        return rowsDeleted > 0;
    }

    public String getUserDegree(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String degree = "Not Available";  // Default value

        String query = "SELECT degree FROM users WHERE user_id = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            degree = cursor.getString(0);  // First column (degree) ko fetch kar rahe hain
        }
        cursor.close();


        Log.d("LOGIN_DEBUG", "UserId: " + userId + ", Degree: " + degree); // Debugging log

        return degree;
    }

    public int getSemesterByUserId(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        int semester = -1; // Default agar koi value na mile

        String query = "SELECT " + COLUMN_SEMESTER + " FROM " + TABLE_USERS + " WHERE " + COLUMN_USER_ID + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            semester = cursor.getInt(0); // Pehla column (semester) le rahe hain
        }
        cursor.close();
        return semester;
    }

    public void addOrUpdateSchedule(int userId, String courseCode, String day, String time) {
        SQLiteDatabase db = this.getWritableDatabase();

        // ✅ Check if user already has a schedule
        Cursor cursor = db.rawQuery("SELECT * FROM AcademicSchedule WHERE user_id = ?", new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            // ✅ If user already has a schedule, update the existing row
            String existingCourses = cursor.getString(cursor.getColumnIndexOrThrow("course_codes"));
            String existingDays = cursor.getString(cursor.getColumnIndexOrThrow("days"));
            String existingTimes = cursor.getString(cursor.getColumnIndexOrThrow("times"));

            String newCourses = existingCourses + "," + courseCode;
            String newDays = existingDays + "," + day;
            String newTimes = existingTimes + "," + time;

            ContentValues values = new ContentValues();
            values.put("user_id", userId);
            values.put("course_codes", newCourses);
            values.put("days", newDays);
            values.put("times", newTimes);

            db.update("AcademicSchedule", values, "user_id = ?", new String[]{String.valueOf(userId)});
        } else {
            // ✅ If no schedule exists, insert a new row
            ContentValues values = new ContentValues();
            values.put("user_id", userId);
            values.put("course_codes", courseCode);
            values.put("days", day);
            values.put("times", time);

            db.insert("AcademicSchedule", null, values);
        }

        cursor.close();
    }

    public boolean deleteSchedule(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete("AcademicSchedule", "user_id = ?", new String[]{String.valueOf(userId)});
        return rowsDeleted > 0;
    }

    public List<String> getScheduleForUser(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        List<String> scheduleList = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM AcademicSchedule WHERE user_id = ?", new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            String courses = cursor.getString(cursor.getColumnIndexOrThrow("course_codes"));
            String days = cursor.getString(cursor.getColumnIndexOrThrow("days"));
            String times = cursor.getString(cursor.getColumnIndexOrThrow("times"));

            String[] courseArray = courses.split(",");
            String[] dayArray = days.split(",");
            String[] timeArray = times.split(",");

            for (int i = 0; i < courseArray.length; i++) {
                scheduleList.add(courseArray[i] + " | " + dayArray[i] + " | " + timeArray[i]);
            }
        }

        cursor.close();
        return scheduleList;
    }

    public List<AcademicModelClass> getAllAcademicForAdmin() {
        List<AcademicModelClass> academicList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT user_id, course_codes, days, times FROM AcademicSchedule";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int userId = cursor.getInt(cursor.getColumnIndexOrThrow("user_id"));
                String courseCodes = cursor.getString(cursor.getColumnIndexOrThrow("course_codes"));
                String days = cursor.getString(cursor.getColumnIndexOrThrow("days"));
                String times = cursor.getString(cursor.getColumnIndexOrThrow("times"));

                AcademicModelClass Academic = new AcademicModelClass(userId, courseCodes, days, times);
                academicList.add(Academic);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return academicList;
    }

    public void addFaculty (int userId, String ProfessorName){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("prefessor_name", ProfessorName);

        db.insert("Faculty",null,values);
    }

    public String getProfessorsForUser(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String professorList = "";

        String query = "SELECT professor_name FROM Faculty WHERE user_id = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            professorList = cursor.getString(0);  // Column 0 = professor_names (comma-separated)
        }

        cursor.close();
        return professorList;
    }

    public void addOrUpdateProfessor(int userId, String newProfessor) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Check if user_id already exists
        String checkQuery = "SELECT professor_name FROM Faculty WHERE user_id = ?";
        Cursor cursor = db.rawQuery(checkQuery, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            // User exists, update professor_name column
            String existingProfessors = cursor.getString(cursor.getColumnIndexOrThrow("professor_name"));
            String updatedProfessors = existingProfessors + ", " + newProfessor;

            ContentValues values = new ContentValues();
            values.put("professor_name", updatedProfessors);
            db.update("Faculty", values, "user_id = ?", new String[]{String.valueOf(userId)});
        } else {
            // User doesn't exist, insert new row
            ContentValues values = new ContentValues();
            values.put("user_id", userId);
            values.put("professor_name", newProfessor);
            db.insert("Faculty", null, values);
        }
        cursor.close();
    }

    public boolean deleteProfessor(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete("Faculty", "user_id = ?", new String[]{String.valueOf(userId)});
        return rowsDeleted > 0;
    }
    public List<FacultyModelClass> getAllFacultyForAdmin() {
        List<FacultyModelClass> ProfessorList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT user_id,professor_name FROM Faculty";
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                int userId = cursor.getInt(cursor.getColumnIndexOrThrow("user_id"));
                String professorName = cursor.getString(cursor.getColumnIndexOrThrow("professor_name"));

                FacultyModelClass Professor = new FacultyModelClass(userId, professorName );
                ProfessorList.add(Professor);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return ProfessorList;
    }



    public void addOrUpdateGrade(int userId, String courseCode, String grade) {
        SQLiteDatabase db = this.getWritableDatabase();

        String query = "SELECT course_codes, grade_list FROM Grades WHERE user_id = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        String updatedCourses, updatedGrades;

        if (cursor.moveToFirst()) {
            // Fetch existing data
            String existingCourses = cursor.getString(0);
            String existingGrades = cursor.getString(1);

            // Handle NULL cases properly
            updatedCourses = (existingCourses == null || existingCourses.isEmpty()) ? courseCode : existingCourses + ", " + courseCode;
            updatedGrades = (existingGrades == null || existingGrades.isEmpty()) ? grade : existingGrades + ", " + grade;

            // ✅ Update query
            ContentValues values = new ContentValues();
            values.put("course_codes", updatedCourses);
            values.put("grade_list", updatedGrades);
            db.update("Grades", values, "user_id = ?", new String[]{String.valueOf(userId)});

            Log.d("DEBUG_DB_UPDATE", "Updated: " + updatedCourses + " | " + updatedGrades);
        } else {
            // ✅ Insert new row
            ContentValues values = new ContentValues();
            values.put("user_id", userId);
            values.put("course_codes", courseCode);
            values.put("grade_list", grade);
            db.insert("Grades", null, values);

            Log.d("DEBUG_DB_INSERT", "Inserted: " + courseCode + " | " + grade);
        }

        cursor.close();

    }

    public boolean deleteGrade(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete("Grades", "user_id = ?", new String[]{String.valueOf(userId)});
        return rowsDeleted > 0;
    }


    public List<String> getGradesForUser(int userId) {
        List<String> gradeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Log.d("DEBUG_DB_FETCH", "Fetching grades for user_id: " + userId);

        // Debugging: Print all data in the Grades table
        Cursor debugCursor = db.rawQuery("SELECT user_id, course_codes, grade_list FROM Grades", null);
        if (debugCursor.moveToFirst()) {
            do {
                int storedUserId = debugCursor.getInt(0);
                String storedCourses = debugCursor.getString(1);
                String storedGrades = debugCursor.getString(2);

                Log.d("DEBUG_DB_CHECK", "Stored user_id: " + storedUserId +
                        ", Courses: " + storedCourses + ", Grades: " + storedGrades);
            } while (debugCursor.moveToNext());
        } else {
            Log.d("DEBUG_DB_CHECK", "No data found in Grades table!");
        }
        debugCursor.close(); // Close debug cursor

        // Fetch specific user's data
        String query = "SELECT course_codes, grade_list FROM Grades WHERE user_id = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            String courses = cursor.getString(0);
            String grades = cursor.getString(1);

            Log.d("DEBUG_DB_FETCH", "Fetched from DB: Courses=" + courses + ", Grades=" + grades);

            String[] courseArray = courses.split(", ");
            String[] gradeArray = grades.split(", ");

            for (int i = 0; i < courseArray.length; i++) {
                gradeList.add(courseArray[i] + " | " + gradeArray[i]);
            }
        } else {
            Log.d("DEBUG_DB_FETCH", "No grades found for user_id: " + userId);
        }
        cursor.close();
        return gradeList;
    }

    public int getUserIdByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("Users", new String[]{"user_id"}, "email = ?", new String[]{email}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int userId = cursor.getInt(0);
            cursor.close();
            return userId;
        }
        return -1;  // Return -1 if user not found
    }

    public List<GradeModelClass> getAllGradeForAdmin() {
        List<GradeModelClass> GradeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT user_id, course_codes, grade_list FROM Grades";
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                int userId = cursor.getInt(cursor.getColumnIndexOrThrow("user_id"));
                String courseCodes = cursor.getString(cursor.getColumnIndexOrThrow("course_codes"));
                String grade = cursor.getString(cursor.getColumnIndexOrThrow("grade_list"));

                GradeModelClass Grade = new GradeModelClass(userId, courseCodes, grade );
                GradeList.add(Grade);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return GradeList;
    }



    public long addSemester(int userId, int semesterNumber) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("semester_number", semesterNumber);

        long id = db.insert("Semesters", null, values);
        return id;
    }

    public int getUserSemester(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("Semesters", new String[]{"semester_number"},
                "user_id = ?", new String[]{String.valueOf(userId)},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int semester = cursor.getInt(0);
            cursor.close();
            return semester;
        }
        return -1; // User's semester not found
    }

    public boolean updateDegree(int userId, String Degree) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DEGREE, Degree);

        int rowsAffected = db.update(TABLE_USERS, values, COLUMN_USER_ID + " = ?", new String[]{String.valueOf(userId)});
        return rowsAffected > 0;  // If rows are updated, return true
    }

    public boolean updateSemester(int userId, int Semester) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SEMESTER, Semester);

        int rowsAffected = db.update(TABLE_USERS, values, COLUMN_USER_ID + " = ?", new String[]{String.valueOf(userId)});
        return rowsAffected > 0;  // If rows are updated, return true
    }

    public boolean checkEmailExist(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_EMAIL}, COLUMN_EMAIL + "=?", new String[]{email}, null, null, null);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }

    public boolean updatePassword(String email, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("password", newPassword);

        int rowsAffected = db.update("Users", values, "email = ?", new String[]{email});

        return rowsAffected > 0;
    }


    //user ki authentication ky leya method
    public int checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;


        try {
            cursor = db.query(TABLE_USERS,
                    new String[]{COLUMN_PASSWORD},
                    COLUMN_EMAIL + "=?",
                    new String[]{email},
                    null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                String storedHashedPassword = cursor.getString(0);

                Log.d("DEBUG", "Stored Hashed Password: " + storedHashedPassword);  // Log the hashed password

                if (BCrypt.checkpw(password, storedHashedPassword)) {
                    Log.d("DEBUG", "Password is correct!");
                    return 1; // Success
                } else {
                    Log.d("DEBUG", "Incorrect password!");
                    return 0; // Wrong password
                }
            } else {
                Log.d("DEBUG", "User not found");
            }
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Error checking user: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();

        }
        return -1; // User not found
    }

    //total registered users count krny ka method
    public int getUserCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        int count = 0;

        try {
            cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_USERS, null);
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Error counting users: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();

        }

        return count;
    }

    //sub registered users ka data fetch krny ka method
    public Cursor getAllUsers() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS, null);// Sab rows fetch kar raha hai
    }


    @SuppressLint("Range")
    public String getPasswordByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("users", new String[]{"password"}, "email = ?", new String[]{email}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            String password = cursor.getString(cursor.getColumnIndex("password"));
            cursor.close();
            return password; // Return the hashed password
        }
        return null; // Return null if no match is found
    }

    public void resetSemestersTable() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM Semesters");  // Clears all data
        Log.d("DatabaseHelper", "🗑 Semesters table cleared.");
    }



//    public void updateUserId(String oldId, String newId) {
//        SQLiteDatabase db = this.getWritableDatabase();
//        db.execSQL("INSERT INTO users (user_id, name, email) SELECT ?, name, email FROM users WHERE user_id=?",
//                new String[]{newId, oldId});
//        db.execSQL("DELETE FROM users WHERE user_id=?", new String[]{oldId});
//    }

    public boolean updateUserId(int oldUserId, int newUserId) {
        SQLiteDatabase db = this.getWritableDatabase();

        try {
            ContentValues values = new ContentValues();
            values.put(COLUMN_USER_ID, newUserId); // Change user ID

            int rowsAffected = db.update(TABLE_USERS, values, COLUMN_USER_ID + "=?", new String[]{String.valueOf(oldUserId)});

            if (rowsAffected > 0) {
                Log.d("DEBUG", "User ID updated successfully!");
                return true;
            } else {
                Log.e("DEBUG", "User ID update failed!");
            }
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Error updating user ID: " + e.getMessage());
        }
        return false;
    }

    public void addAdmin() {
        SQLiteDatabase db = this.getWritableDatabase();

        String adminEmail = "Admin@campusconnect.com";
        String adminPassword = "Admin123";
        String hashedPassword = BCrypt.hashpw(adminPassword, BCrypt.gensalt(10));

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ADMIN + " WHERE " + COLUMN_EMAIL + "=?", new String[]{adminEmail});
        if (cursor.getCount() > 0) {
            cursor.close();
            return;
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, adminEmail);
        values.put(COLUMN_PASSWORD, hashedPassword);

        db.insert(TABLE_ADMIN, null, values);
        Log.d("DatabaseHelper", "Admin user added.");
    }


    public boolean isAdmin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ADMIN, new String[]{COLUMN_PASSWORD}, COLUMN_EMAIL + " = ?", new String[]{email}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            String storedHashedPassword = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
            cursor.close();
            return BCrypt.checkpw(password, storedHashedPassword);
        }
        return false;
    }


    //Admin Dashborad ,// admin can add differenct admins
    public boolean addAdminforAdmin(String email, String hashedPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("email", email); // 👈 Correct
        values.put("password", hashedPassword); // 👈 Correct (your table column is "password", not "hashedPassword")

        long result = db.insert("admin", null, values);
        return result != -1;
    }


    //Admin login ky leya
    public String getAdminPasswordByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String password = null;
        Cursor cursor = null;

        try {
            cursor = db.query("admin", new String[]{"password"}, "email = ?", new String[]{email}, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int passwordIndex = cursor.getColumnIndexOrThrow("password");
                password = cursor.getString(passwordIndex);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        return password;
    }

    public boolean deleteAdmin(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_ADMIN, COLUMN_ADMIN_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    public List<AdminModelClass> ShowAllAdminsToAdmin() {
        List<AdminModelClass> adminList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT id, email FROM admin", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String email = cursor.getString(1);

                AdminModelClass admin = new AdminModelClass(id,email);
                adminList.add(admin);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return adminList;
    }


    public boolean addEvent(String name, String description, String imagePath) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("event_name", name);
        values.put("event_description", description);
        values.put("event_image", imagePath); // Save image URI as text

        long result = db.insert("Events", null, values);
        return result != -1;
    }

    public String saveImageToInternalStorage(Bitmap bitmap, Context context) {
        File directory = context.getDir("images", Context.MODE_PRIVATE); // Private folder
        File imageFile = new File(directory, System.currentTimeMillis() + ".png");

        try (FileOutputStream fos = new FileOutputStream(imageFile)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            return imageFile.getAbsolutePath(); // Return the saved image path
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean deleteEvent(int eventId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("Events", "event_id=?", new String[]{String.valueOf(eventId)});
        return result > 0;
    }

    // Fetch Events from Database
    public List<EventModelClass> getAllEvents() {
        List<EventModelClass> eventList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM Events", null);

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("event_name"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("event_description"));
                String imagePath = cursor.getString(cursor.getColumnIndexOrThrow("event_image")); // Get image URI

                eventList.add(new EventModelClass(name, description, imagePath)); // Pass imagePath as String
            } while (cursor.moveToNext());
        }

        cursor.close();

        return eventList;
    }


    //Show All Events to Admin

    public List<AdminEventModel> ShowAllEventsforAdmin() {
        List<AdminEventModel> eventList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT event_id, event_name, event_description FROM Events", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String description = cursor.getString(2);

                AdminEventModel event = new AdminEventModel(id, name, description);
                eventList.add(event);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return eventList;
    }

    public boolean addNotification(String name, String Description){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("notification_name",name);
        values.put("notification_description",Description);

        long result = db.insert("Notification",null,values);
        return result != -1;

    }

    public boolean deleteNotification(int notificatioId){
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("Notification","notification_id=?", new String[]{String.valueOf(notificatioId)});
        return  result>0 ;
    }

    //Fetch Notification From Database
    public List<NotificationModelClass> getAllNotification(){
        List<NotificationModelClass> notificationList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM Notification",null);
        if(cursor.moveToFirst()){
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("notification_name"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("notification_description"));

                notificationList.add(new NotificationModelClass(name,description));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return notificationList;
    }


    public List<ShowAllNotificationModelClass> getAllNotificationForAdmin(){
        List<ShowAllNotificationModelClass> notificationList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM Notification",null);
        if(cursor.moveToFirst()){
            do {
                int NotifyId = cursor.getInt(0);
                String NotifyName = cursor.getString(1);
                String NotifyDes = cursor.getString(2);

                notificationList.add(new ShowAllNotificationModelClass(NotifyId,NotifyName,NotifyDes ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return notificationList;
    }

    // ✅ **Insert Club Activity**
    // ✅ **Insert Club Activity (Admin)**
    public long insertClubActivity(String name, String description, String imagePath) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CLUB_NAME, name);
        values.put(COLUMN_CLUB_DESCRIPTION, description);
        values.put(COLUMN_IMAGE_URL, imagePath);

        long result = db.insert(TABLE_CLUB_ACTIVITIES, null, values);
        return result;
    }

    // ✅ **Fetch All Club Activities**
    public List<ClubActivityModelClass> getAllClubActivities() {
        List<ClubActivityModelClass> activityList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_CLUB_ACTIVITIES, null);

        if (cursor.moveToFirst()) {
            do {
                ClubActivityModelClass activity = new ClubActivityModelClass();
                activity.setId(cursor.getInt(0));
                activity.setName(cursor.getString(1));
                activity.setDescription(cursor.getString(2));
                activity.setImageUrl(cursor.getString(3));
                activityList.add(activity);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return activityList;
    }


    // Club Data Show to Admin
    public List<ShowAllClubModelClass> getAllClubDetailsForAdmin() {
        List<ShowAllClubModelClass> clubList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT club_id, club_name, club_dec FROM club_activities", null);

        if (cursor.moveToFirst()) {
            do {
                int clubId = cursor.getInt(0);
                String clubName = cursor.getString(1);
                String clubDesc = cursor.getString(2);

                ShowAllClubModelClass club = new ShowAllClubModelClass(clubId, clubName, clubDesc);
                clubList.add(club);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return clubList;
    }

    //Stiudents who join the club
    public List<StudentJoinedClubModelClass>  getAllStudentJoinedClubDetailsForAdmin(){
        List<StudentJoinedClubModelClass> clubList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();


        Cursor cursor = db.rawQuery("SELECT user_id,username ,club_id FROM user_club_activities ",null);
        if(cursor.moveToFirst()){
            do{
                int UserId = cursor.getInt(0);
                String userName = cursor.getString(1);
                int clubId = Integer.parseInt(cursor.getString(2));

                StudentJoinedClubModelClass stuentJoinClub  = new StudentJoinedClubModelClass(UserId,userName,clubId);
                clubList.add(stuentJoinClub);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return clubList;
    }



    public String getUsernameByUserId(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String username = null;

        Cursor cursor = db.rawQuery("SELECT username FROM Users WHERE user_id = ?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            username = cursor.getString(0);
        }
        cursor.close();
        return username;
    }

    // ✅ **Insert User Activity (User Joins Activity)**
    public long insertUserActivity(int userId, int clubId) {
        if (isUserAlreadyJoined(userId, clubId)) {
            return -1; // User already joined
        }
        SQLiteDatabase db = this.getWritableDatabase();

        String username = getUsernameByUserId(userId);

        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_ACTIVITY_ID, userId);
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN__CLUB_ACTIVITY_ID, clubId);

        long result = db.insert(TABLE_USER_ACTIVITIES, null, values);

        return result;
    }

    // ✅ **Check if User Already Joined an Activity**
    public boolean isUserAlreadyJoined(int userId, int clubId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER_ACTIVITIES +
                        " WHERE " + COLUMN_USER_ACTIVITY_ID + " = ? AND " + COLUMN__CLUB_ACTIVITY_ID + " = ?",
                new String[]{String.valueOf(userId), String.valueOf(clubId)});

        boolean exists = cursor.getCount() > 0;
        cursor.close();

        return exists;
    }

    // ✅ **Fetch User's Joined Activities**
    public List<Integer> getUserClubIdById(int userId) {
        List<Integer> joinedActivities = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN__CLUB_ACTIVITY_ID + " FROM " + TABLE_USER_ACTIVITIES +
                " WHERE " + COLUMN_USER_ACTIVITY_ID + " = ?", new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                joinedActivities.add(cursor.getInt(0));
            } while (cursor.moveToNext());
        }
        cursor.close();

        return joinedActivities;
    }

    // ✅ **Delete Activity from Club Activities (Admin)**
    public void deleteClubActivity(int activityId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CLUB_ACTIVITIES, COLUMN_CLUB_ID + " = ?", new String[]{String.valueOf(activityId)}); // ✅ Fix: Correct column name
    }

    // ✅ **Delete User's Joined Activity**
    public void deleteUserActivity(int userId, int activityId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_USER_ACTIVITIES, COLUMN_USER_ACTIVITY_ID + " = ? AND " + COLUMN__CLUB_ACTIVITY_ID + " = ?",
                new String[]{String.valueOf(userId), String.valueOf(activityId)});

    }


    public void insertDiscussion(int userId, String discussionText) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("discussion_text", discussionText);
        values.put("timestamp", System.currentTimeMillis());

        Log.d("DatabaseInsert", "Inserting discussion with userId: " + userId);
        db.insert("Discussion", null, values);
    }

    public Cursor getAllDiscussions() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT d.discussion_id, u.user_id, d.discussion_text, d.timestamp " +
                "FROM Discussion d INNER JOIN Users u ON d.user_id = u.user_id " +
                "ORDER BY d.timestamp ASC", null); // ASC for oldest first, latest at bottom
    }

    public List<DiscussionModel> getAllDiscussionsforAdmin() {
        List<DiscussionModel> discussionList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM Discussion ORDER BY timestamp DESC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("discussion_id"));
                int userId = cursor.getInt(cursor.getColumnIndexOrThrow("user_id"));
                String text = cursor.getString(cursor.getColumnIndexOrThrow("discussion_text"));
                String timestamp = cursor.getString(cursor.getColumnIndexOrThrow("timestamp"));

                DiscussionModel model = new DiscussionModel(id, userId, text, timestamp);
                discussionList.add(model);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return discussionList;
    }

    public boolean deleteDiscussionById(int discussionId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("Discussion", "discussion_id = ?", new String[]{String.valueOf(discussionId)});
        return result > 0;
    }

    public List<ContactModelClass> getEmergencyContacts() {
        List<ContactModelClass> contactList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Query to fetch all emergency contacts
        Cursor cursor = db.query(TABLE_EMERGENCY,
                new String[]{COLUMN_CATEGORY, COLUMN_CONTACT_NAME, COLUMN_PHONE_NUMBER},
                null, null, null, null, null);

        // Iterate over cursor and add contacts to list
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String contactName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTACT_NAME));
                String phoneNumber = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE_NUMBER));

                ContactModelClass contact = new ContactModelClass(category, contactName, phoneNumber);
                contactList.add(contact);
            }
            cursor.close();  // Close cursor to prevent memory leaks
        }
        return contactList;
    }

    // Method to get contacts by category
    public List<String> getContactsByCategory(String category) {
        List<String> contactList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_EMERGENCY, new String[]{COLUMN_CONTACT_NAME, COLUMN_PHONE_NUMBER},
                COLUMN_CATEGORY + "=?", new String[]{category}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String contactName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTACT_NAME));
                String phoneNumber = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE_NUMBER));
                contactList.add(contactName + " - " + phoneNumber);
            } while (cursor.moveToNext());
            cursor.close();
        }

        return contactList;
    }

    public List<EmergencyContactModel> getAllContactsForAdmin() {
        List<EmergencyContactModel> contacts = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM emergency_contacts", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String contactName = cursor.getString(cursor.getColumnIndexOrThrow("contact_name"));
                String phoneNumber = cursor.getString(cursor.getColumnIndexOrThrow("phone_number"));

                contacts.add(new EmergencyContactModel(id, category, contactName, phoneNumber));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return contacts;
    }


    public boolean insertEmergencyContact(String category, String contactName, String phoneNumber) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_CONTACT_NAME, contactName);
        values.put(COLUMN_PHONE_NUMBER, phoneNumber);

        long result = db.insert(TABLE_EMERGENCY, null, values);
        return result != -1;
    }

    public boolean updateEmergencyContact(int contactID, String category, String contactName, String phoneNumber) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_CONTACT_NAME, contactName);
        values.put(COLUMN_PHONE_NUMBER, phoneNumber);

        // Update using contactID as a unique identifier
        int result = db.update(TABLE_EMERGENCY, values, COLUMN_CONTECT_ID + " = ?", new String[]{String.valueOf(contactID)});

        return result > 0; // Return true if update was successful, otherwise false
    }


    public boolean deleteEmergencyContact(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_EMERGENCY, COLUMN_CONTECT_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }


    public int getContactID(String contactName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_EMERGENCY, new String[]{COLUMN_CONTECT_ID},
                COLUMN_CONTACT_NAME + " = ?", new String[]{contactName}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int contactID = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CONTECT_ID));
            cursor.close();
            return contactID;
        }
        return -1; // Return -1 if no contact found
    }

    public void insertLocation(String name, double latitude, double longitude) {
        SQLiteDatabase db = this.getWritableDatabase(); // Step 1: Database open in write mode

        ContentValues values = new ContentValues();     // Step 2: ContentValues object bnao
        values.put(COLUMN_LOCATION_NAME, name);         // Step 3: Name add kro
        values.put(COLUMN_LATITUDE, latitude);           // Step 4: Latitude add kro
        values.put(COLUMN_LONGITUDE, longitude);         // Step 5: Longitude add kro

        db.insert(TABLE_LOCATIONS, null, values);        // Step 6: Insert query chalao
        db.close();                                      // Step 7: Database band kro
    }

    public Map<String, LatLng> getAllLocations() {
        Map<String, LatLng> locationMap = new HashMap<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name, latitude, longitude FROM locations", null);

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(0);
                double latitude = cursor.getDouble(1);
                double longitude = cursor.getDouble(2);

                locationMap.put(name, new LatLng(latitude, longitude));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return locationMap;
    }

    public boolean deleteLocationId(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_LOCATIONS, COLUMN_LOCATION_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    public List<LocationModelClass> getAllLocationForAdmin() {
        List<LocationModelClass> Location = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM locations", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                Double latitude = cursor.getDouble(cursor.getColumnIndexOrThrow("latitude"));
                Double longitude = cursor.getDouble(cursor.getColumnIndexOrThrow("longitude"));

                Location.add(new LocationModelClass(id, name, latitude, longitude));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return Location;
    }

    public boolean insertProfessor(String name, String department,int semesterNo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("professorName", name);
        values.put("Professor_department", department);
        values.put("semesterNo", semesterNo);


        long result = db.insert("AllProfessors", null, values);
        return result != -1; // returns true if inserted successfully
    }

    public boolean deleteProfessorById(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete("AllProfessors", "id = ?", new String[]{String.valueOf(id)});
        return rows > 0;
    }
    public List<ProfessorModelClass> getAllProfessorForAdmin() {
        List<ProfessorModelClass> ProfessorList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT id, professorName, Professor_department, semesterNo FROM AllProfessors";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int Id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String ProfessorName = cursor.getString(cursor.getColumnIndexOrThrow("professorName"));
                String Department = cursor.getString(cursor.getColumnIndexOrThrow("Professor_department"));
                int SemesterNo = cursor.getInt(cursor.getColumnIndexOrThrow("semesterNo")); // new line

                ProfessorModelClass professor = new ProfessorModelClass(Id, ProfessorName, Department, SemesterNo);
                ProfessorList.add(professor);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return ProfessorList;
    }


//    private String encodeImageToBase64(Bitmap bitmap) {
//        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//        bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);
//        byte[] imageBytes = baos.toByteArray();
//        return Base64.encodeToString(imageBytes, Base64.DEFAULT);
//    }

}







    // Method to check if a column exists in the database


//    public void deleteAllUsers() {
//        SQLiteDatabase db = this.getWritableDatabase();
//        try {
//            // Delete all records from the Users table
//            db.delete(TABLE_USERS, null, null);
//            Log.d("DEBUG", "All users deleted successfully.");
//        } catch (Exception e) {
//            Log.e("DatabaseHelper", "Error deleting users: " + e.getMessage());
//        } finally {
//            db.close();
//        }
//    }

//    public void deleteAllSemesters() {
//        SQLiteDatabase db = this.getWritableDatabase();
//        try {
//            db.execSQL("DELETE FROM Semesters"); // Deletes all records
//            Log.d("DatabaseHelper", "All semester records deleted successfully.");
//        } catch (Exception e) {
//            Log.e("DatabaseHelper", "Error deleting semester records: " + e.getMessage());
//        } finally {
//            db.close();
//        }
//    }

//    public void deleteDatabase(Context context) {
//        context.deleteDatabase("campus_connect.db");
//        Log.d("DatabaseHelper", "Database deleted successfully!");
//    }


