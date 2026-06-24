package com.example.Bsecho.ryadyat;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.Bsecho.ryadyat.QuizContruct.CategoriesTable3;
import com.example.Bsecho.ryadyat.QuizContruct.QuestionsTable3;

import java.util.ArrayList;
import java.util.List;


public class QuizDBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "datebase1.db";
    private static final int DATABASE_VERSION = 1;

    private static QuizDBHelper instance;

    private SQLiteDatabase db;

    public QuizDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    public static synchronized QuizDBHelper getInstance(Context context) {
        if (instance == null) {
            instance = new QuizDBHelper(context.getApplicationContext());
        }
        return instance;
    }

    @Override
    public void onCreate (SQLiteDatabase db) {
        this.db = db;

        final String SQL_CREATE_CATEGORIES_TABLE = "CREATE TABLE " +
                CategoriesTable3.TABLE_NAME + "( " +
                CategoriesTable3._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CategoriesTable3.COLUMN_NAME + " TEXT " +
                ")";

        final String SQL_CREATE_QUESTIONS_TABLE = "CREATE TABLE " +
                QuestionsTable3.TABLE_NAME + " ( " +
                QuestionsTable3._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                QuestionsTable3.COLUMN_QUESTION + " TEXT, " +
                QuestionsTable3.COLUMN_OPTION1 + " TEXT, " +
                QuestionsTable3.COLUMN_OPTION2 + " TEXT, " +
                QuestionsTable3.COLUMN_OPTION3 + " TEXT, " +
                QuestionsTable3.COLUMN_OPTION4 + " TEXT, " +
                QuestionsTable3.COLUMN_ANSWER_NR + " INTEGER, " +
                QuestionsTable3.COLUMN_DIFFICULTY + " TEXT, " +
                QuestionsTable3.COLUMN_CATEGORY_ID + " INTEGER, " +
                "FOREIGN KEY(" + QuestionsTable3.COLUMN_CATEGORY_ID + ") REFERENCES " +
                CategoriesTable3.TABLE_NAME + "(" + CategoriesTable3._ID + ")" + "ON DELETE CASCADE" +
                ")";

        db.execSQL(SQL_CREATE_CATEGORIES_TABLE);
        db.execSQL(SQL_CREATE_QUESTIONS_TABLE);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + CategoriesTable3.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + QuestionsTable3.TABLE_NAME);
        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }




    public List<Category> getAllCategories() {
        List<Category> categoryList = new ArrayList<>();
        db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + CategoriesTable3.TABLE_NAME, null);

        if (c.moveToFirst()) {
            do {
                Category category = new Category();
                category.setId(c.getInt(c.getColumnIndex(CategoriesTable3._ID)));
                category.setName(c.getString(c.getColumnIndex(CategoriesTable3.COLUMN_NAME)));
                categoryList.add(category);
            } while (c.moveToNext());
        }

        c.close();
        return categoryList;
    }


    public ArrayList<Question> getQuestions(int categoryID, String difficulty) {
        ArrayList<Question> questionList = new ArrayList<>();
        db = getReadableDatabase();

        String selection = QuestionsTable3.COLUMN_CATEGORY_ID + " = ? " +
                " AND " + QuestionsTable3.COLUMN_DIFFICULTY + " = ? ";
        String[] selectionArgs = new String[]{String.valueOf(categoryID), difficulty};

        Cursor c = db.query(
                QuestionsTable3.TABLE_NAME,
                null,
                selection,
                selectionArgs,
                null,
                null,
                null,
                null

        );

        if (c.moveToFirst()) {
            do {
                Question question = new Question();
                question.setId(c.getInt(c.getColumnIndex(QuestionsTable3._ID)));
                question.setQuestion(c.getString(c.getColumnIndex(QuestionsTable3.COLUMN_QUESTION)));
                question.setOption1(c.getString(c.getColumnIndex(QuestionsTable3.COLUMN_OPTION1)));
                question.setOption2(c.getString(c.getColumnIndex(QuestionsTable3.COLUMN_OPTION2)));
                question.setOption3(c.getString(c.getColumnIndex(QuestionsTable3.COLUMN_OPTION3)));
                question.setOption4(c.getString(c.getColumnIndex(QuestionsTable3.COLUMN_OPTION4)));
                question.setAnswerNr(c.getInt(c.getColumnIndex(QuestionsTable3.COLUMN_ANSWER_NR)));
                question.setDifficulty(c.getString(c.getColumnIndex(QuestionsTable3.COLUMN_DIFFICULTY)));
                question.setCategoryID(c.getInt(c.getColumnIndex(QuestionsTable3.COLUMN_CATEGORY_ID)));
                questionList.add(question);
            } while (c.moveToNext());
        }

        c.close();
        return questionList;
    }
}