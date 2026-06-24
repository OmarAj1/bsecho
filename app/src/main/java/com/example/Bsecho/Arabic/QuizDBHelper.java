package com.example.Bsecho.Arabic;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.AsyncTask;

import com.example.Bsecho.Arabic.QuizConstruct.CategoriesTable;
import com.example.Bsecho.Arabic.QuizConstruct.QuestionsTable;
import com.example.Bsecho.Eng.QuizContruct.CategoriesTable2;
import com.example.Bsecho.Eng.QuizContruct.QuestionsTable2;
import com.example.Bsecho.ryadyat.QuizContruct.CategoriesTable3;
import com.example.Bsecho.ryadyat.QuizContruct.QuestionsTable3;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;


public class QuizDBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "datebase1.db";
    private static final int DATABASE_VERSION = 1;

    @Override
    public void onConfigure(SQLiteDatabase db) {
        //      Called before the database is deleted when the version returned by
        //     * {@link SQLiteDatabase#getVersion()} is lower than the minimum supported version passed (if at
        //     * all) while creating this helper. After the database is deleted, a fresh database with the
        //     * given version is created. This will be followed by {@link #onConfigure(SQLiteDatabase)} and
        //     * {@link #onCreate(SQLiteDatabase)} being called with a new SQLiteDatabase object
        super.onConfigure( db );
        db.setForeignKeyConstraintsEnabled( true );
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
                // Called when the database needs to be upgraded. The implementation should use this method to drop tables,
                // add tables, or do anything else it needs to upgrade to the new schema version.

        //Called when the database needs to be downgraded. This is strictly similar to
        //     * {@link #onUpgrade} method, but is called whenever current version is newer than requested one.
        //        //     * However, this method is not abstract, so it is not mandatory for a customer to
        //     * implement it. If not overridden, default implementation will reject downgrade and
        //     * throws SQLiteException

        db.execSQL( "DROP TABLE IF EXISTS " + CategoriesTable.TABLE_NAME );
        db.execSQL( "DROP TABLE IF EXISTS " + QuestionsTable.TABLE_NAME );
        onCreate( db );
    }

    private static QuizDBHelper instance;
    private SQLiteDatabase db;

    private QuizDBHelper(Context context) {
        super( context, DATABASE_NAME   , null, DATABASE_VERSION );
    }

    public static synchronized QuizDBHelper getInstance(Context context) {
        if (instance == null) {
            instance = new QuizDBHelper( context.getApplicationContext() );
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // construct tables and columns
        this.db = db;

        final String SQL_CREATE_CATEGORIES_TABLE = "CREATE TABLE " +
                CategoriesTable.TABLE_NAME + "( " +
                CategoriesTable._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CategoriesTable.COLUMN_NAME + " TEXT " +
                ")";
        final String SQL_CREATE_CATEGORIES_TABLE2 = "CREATE TABLE " +
                CategoriesTable2.TABLE_NAME + "( " +
                CategoriesTable2._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CategoriesTable2.COLUMN_NAME + " TEXT " +
                ")";
        final String SQL_CREATE_CATEGORIES_TABLE3 = "CREATE TABLE " +
                CategoriesTable3.TABLE_NAME + "( " +
                CategoriesTable3._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CategoriesTable3.COLUMN_NAME + " TEXT " +
                ")";

        final String SQL_CREATE_QUESTIONS_TABLE = "CREATE TABLE " +
                QuestionsTable.TABLE_NAME + " ( " +
                QuestionsTable._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                QuestionsTable.COLUMN_QUESTION + " TEXT, " +
                QuestionsTable.COLUMN_OPTION1 + " TEXT, " +
                QuestionsTable.COLUMN_OPTION2 + " TEXT, " +
                QuestionsTable.COLUMN_OPTION3 + " TEXT, " +
                QuestionsTable.COLUMN_OPTION4 + " TEXT, " +
                QuestionsTable.COLUMN_ANSWER_NR + " INTEGER, " +
                QuestionsTable.COLUMN_DIFFICULTY + " TEXT, " +
                QuestionsTable.COLUMN_CATEGORY_ID + " INTEGER, " +
                "FOREIGN KEY(" + QuestionsTable.COLUMN_CATEGORY_ID + ") REFERENCES " +
                CategoriesTable.TABLE_NAME + "(" + CategoriesTable._ID + ")" + "ON DELETE CASCADE" +
                ")";
        final String SQL_CREATE_QUESTIONS_TABLE2 = "CREATE TABLE " +
                QuestionsTable2.TABLE_NAME + " ( " +
                QuestionsTable2._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                QuestionsTable2.COLUMN_QUESTION + " TEXT, " +
                QuestionsTable2.COLUMN_OPTION1 + " TEXT, " +
                QuestionsTable2.COLUMN_OPTION2 + " TEXT, " +
                QuestionsTable2.COLUMN_OPTION3 + " TEXT, " +
                QuestionsTable2.COLUMN_OPTION4 + " TEXT, " +
                QuestionsTable2.COLUMN_ANSWER_NR + " INTEGER, " +
                QuestionsTable2.COLUMN_DIFFICULTY + " TEXT, " +
                QuestionsTable2.COLUMN_CATEGORY_ID + " INTEGER, " +
                "FOREIGN KEY(" + QuestionsTable2.COLUMN_CATEGORY_ID + ") REFERENCES " +
                CategoriesTable2.TABLE_NAME + "(" + CategoriesTable2._ID + ")" + "ON DELETE CASCADE" +
                ")";
        final String SQL_CREATE_QUESTIONS_TABLE3 = "CREATE TABLE " +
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

        db.execSQL( SQL_CREATE_CATEGORIES_TABLE );
        db.execSQL( SQL_CREATE_CATEGORIES_TABLE2 );
        db.execSQL( SQL_CREATE_CATEGORIES_TABLE3 );

        db.execSQL( SQL_CREATE_QUESTIONS_TABLE );
        db.execSQL( SQL_CREATE_QUESTIONS_TABLE2 );
        db.execSQL( SQL_CREATE_QUESTIONS_TABLE3 );


        fillCategoriesTable();

        fillCategoriesTable2();

        fillCategoriesTable3();

        new WEBSERVICE().execute( "https://api.jsonbin.io/b/5fd5bfeb7e2e9559b15c2324/latest" );




    }
    private void insertCategory(Category category) {
        ContentValues cv = new ContentValues();
        cv.put( CategoriesTable.COLUMN_NAME, category.getName() );
        db.insert( CategoriesTable.TABLE_NAME, null, cv );
    }
    private void insertCategory(com.example.Bsecho.Eng.Category category) {
        ContentValues cv = new ContentValues();
        cv.put( CategoriesTable2.COLUMN_NAME, category.getName() );
        db.insert( CategoriesTable2.TABLE_NAME, null, cv );
    }
    private void insertCategory(com.example.Bsecho.ryadyat.Category category) {
        ContentValues cv = new ContentValues();
        cv.put( CategoriesTable3.COLUMN_NAME, category.getName() );
        db.insert( CategoriesTable3.TABLE_NAME, null, cv );
    }



    public void fillCategoriesTable() {
        // name the categories

        Category c1 = new Category( "كلمات وتعابير" );
        insertCategory( c1 );
        Category c2 = new Category( "مقابلات " );
        insertCategory( c2 );
        Category c3 = new Category( "استبدال حروف" );
        insertCategory( c3 );
        Category c4 = new Category( "اكمال جمل " );
        insertCategory( c4 );
        Category c5 = new Category( " منطق " );
        insertCategory( c5 );
        Category c6 = new Category( " فهم مقروء " );
        insertCategory( c6 );

    }

    public void fillCategoriesTable2() {
        // name the categories
        com.example.Bsecho.Eng.Category c1 = new com.example.Bsecho.Eng.Category( "مقارنات كمية" );
        insertCategory( c1 );
        com.example.Bsecho.Eng.Category c2 = new com.example.Bsecho.Eng.Category( "مسائل كلامية" );
        insertCategory( c2 );
    }

    public void fillCategoriesTable3() {
        // name the categories

        com.example.Bsecho.ryadyat.Category c1 = new com.example.Bsecho.ryadyat.Category( " sentence completation " );
        insertCategory( c1 );
        com.example.Bsecho.ryadyat.Category c2 = new com.example.Bsecho.ryadyat.Category( "restatments" );
        insertCategory( c2 );

    }




    private void insertQuestion(com.example.Bsecho.Eng.Question question) {
        ContentValues cv = new ContentValues();
        cv.put( QuestionsTable2.COLUMN_QUESTION, question.getQuestion() );
        cv.put( QuestionsTable2.COLUMN_OPTION1, question.getOption1() );
        cv.put( QuestionsTable2.COLUMN_OPTION2, question.getOption2() );
        cv.put( QuestionsTable2.COLUMN_OPTION3, question.getOption3() );
        cv.put( QuestionsTable2.COLUMN_OPTION4, question.getOption4() );
        cv.put( QuestionsTable2.COLUMN_ANSWER_NR, question.getAnswerNr() );
        cv.put( QuestionsTable2.COLUMN_DIFFICULTY, question.getDifficulty() );
        cv.put( QuestionsTable2.COLUMN_CATEGORY_ID, question.getCategoryID() );
        db.insert( QuestionsTable2.TABLE_NAME, null, cv );
    }

    private void insertQuestion(com.example.Bsecho.ryadyat.Question question) {
        ContentValues cv = new ContentValues();
        cv.put( QuestionsTable3.COLUMN_QUESTION, question.getQuestion() );
        cv.put( QuestionsTable3.COLUMN_OPTION1, question.getOption1() );
        cv.put( QuestionsTable3.COLUMN_OPTION2, question.getOption2() );
        cv.put( QuestionsTable3.COLUMN_OPTION3, question.getOption3() );
        cv.put( QuestionsTable3.COLUMN_OPTION4, question.getOption4() );
        cv.put( QuestionsTable3.COLUMN_ANSWER_NR, question.getAnswerNr() );
        cv.put( QuestionsTable3.COLUMN_DIFFICULTY, question.getDifficulty() );
        cv.put( QuestionsTable3.COLUMN_CATEGORY_ID, question.getCategoryID() );
        db.insert( QuestionsTable3.TABLE_NAME, null, cv );
    }

    private void insertQuestion(Question question) {
        ContentValues cv = new ContentValues();
        cv.put( QuestionsTable.COLUMN_QUESTION, question.getQuestion() );
        cv.put( QuestionsTable.COLUMN_OPTION1, question.getOption1() );
        cv.put( QuestionsTable.COLUMN_OPTION2, question.getOption2() );
        cv.put( QuestionsTable.COLUMN_OPTION3, question.getOption3() );
        cv.put( QuestionsTable.COLUMN_OPTION4, question.getOption4() );
        cv.put( QuestionsTable.COLUMN_ANSWER_NR, question.getAnswerNr() );
        cv.put( QuestionsTable.COLUMN_DIFFICULTY, question.getDifficulty() );
        cv.put( QuestionsTable.COLUMN_CATEGORY_ID, question.getCategoryID() );
        db.insert( QuestionsTable.TABLE_NAME, null, cv );
    }

    public List<Category> getAllCategories() {
        List<Category> categoryList = new ArrayList<>();
        db = getReadableDatabase();
        Cursor c = db.rawQuery( "SELECT * FROM " + CategoriesTable.TABLE_NAME, null );

        if (c.moveToFirst()) {
            do {
                Category category = new Category( toString() );
                category.setId( c.getInt( c.getColumnIndex( CategoriesTable._ID ) ) );
                category.setName( c.getString( c.getColumnIndex( CategoriesTable.COLUMN_NAME ) ) );
                categoryList.add( category );
            } while (c.moveToNext());
        }

        c.close();
        return categoryList;
    }

    public ArrayList<Question> getQuestions(int categoryID, String difficulty) {
        ArrayList<Question> questionList = new ArrayList<>();
        db = getReadableDatabase();
        String selection = QuestionsTable.COLUMN_CATEGORY_ID + " = ? " +
                " AND " + QuestionsTable.COLUMN_DIFFICULTY + " = ? ";
        String[] selectionArgs = new String[]{String.valueOf(categoryID), difficulty};
        Cursor c = db.query(
                QuestionsTable.TABLE_NAME,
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
                question.setId(c.getInt(c.getColumnIndex(QuestionsTable._ID)));
                question.setQuestion(c.getString(c.getColumnIndex(QuestionsTable.COLUMN_QUESTION)));
                question.setOption1(c.getString(c.getColumnIndex(QuestionsTable.COLUMN_OPTION1)));
                question.setOption2(c.getString(c.getColumnIndex(QuestionsTable.COLUMN_OPTION2)));
                question.setOption3(c.getString(c.getColumnIndex(QuestionsTable.COLUMN_OPTION3)));
                question.setOption4(c.getString(c.getColumnIndex(QuestionsTable.COLUMN_OPTION4)));
                question.setAnswerNr(c.getInt(c.getColumnIndex(QuestionsTable.COLUMN_ANSWER_NR)));
                question.setDifficulty(c.getString(c.getColumnIndex(QuestionsTable.COLUMN_DIFFICULTY)));
                question.setCategoryID(c.getInt(c.getColumnIndex(QuestionsTable.COLUMN_CATEGORY_ID)));
                questionList.add(question);
            } while (c.moveToNext());
        }

        c.close();
        return questionList;
    }
    @SuppressLint("StaticFieldLeak")

    private class WEBSERVICE extends AsyncTask<String, Void, Void> {

        String content;
        String error;
        @Override
        protected Void doInBackground(String... strings) {

            BufferedReader reader=null;
            //Reads text from a character-input stream, buffering characters so as to provide for the efficient
            // reading of characters, arrays, and lines.

            try
            {
                // Defined URL  where to send data
                URL url = new URL(strings[0]);

                // Send POST data request
                URLConnection conn = url.openConnection();
                conn.setDoOutput(false);

                // Get the server response
                reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder(); // String sb = "";
                String line ;

                // Read Server Response
                while((line = reader.readLine()) != null)
                {
                    // Append server response in string
                    sb.append( line ); // sb = sb + " "+ line;
                }

                // Append Server Response To Content String
                content = sb.toString();
            }
                catch(Exception ex){
                error = ex.getMessage();
                System.err.println("error: "+error);
            }

            finally
            {
                try
                {
                    reader.close();
                }
                catch(Exception ignored) {}
            }
            return null;
        }



        protected void onPostExecute(Void unused) {

            try {
                JSONObject result = new JSONObject( content );
                JSONArray data = result.getJSONArray( "data" );
                for (int i=0 ; i<data.length(); i++) {
                    JSONObject el = data.getJSONObject( i );
                    int type = el.getInt( "type" );
                    String question = el.getString( "question" );
                    String op1 = el.getString( "op1" );
                    String op2 = el.getString( "op2" );
                    String op3 = el.getString( "op3" );
                    String op4 = el.getString( "op4" );
                    int answer = el.getInt( "answer" );
                    int difficulty = el.getInt( "difficulty" );
                    String dif = "";
                    if(difficulty == 1) dif = "سهل";
                    if(difficulty == 2) dif = "متوسط";
                    if(difficulty == 3) dif = "صعب";
                    int cat = el.getInt( "cat" );

                    if (type==1 ) {
                        Question q1 = new Question(question,
                            op1, op2, op3, op4, answer,
                        dif, cat);
                              insertQuestion(q1);
                    }
                    if (type==2 ) {
                        com.example.Bsecho.Eng.Question q2 = new com.example.Bsecho.Eng.Question(question,
                                op1, op2, op3, op4, answer,
                                dif, cat);
                        insertQuestion(q2);
                    }
                    if (type==3 ) {
                        com.example.Bsecho.ryadyat.Question q3 = new com.example.Bsecho.ryadyat.Question(question,
                                op1, op2, op3, op4, answer,
                                dif, cat);
                        insertQuestion(q3);
                    }
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
}
}