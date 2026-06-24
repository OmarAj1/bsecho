package com.example.Bsecho.Eng;

import android.provider.BaseColumns;

public final class QuizContruct {

    public QuizContruct() {
    }

    public static class CategoriesTable2 implements BaseColumns {
        public static final String TABLE_NAME = "quiz_categories1";
        public static final String COLUMN_NAME = "name";
    }

    public static class QuestionsTable2 implements BaseColumns {
        public static final String TABLE_NAME = "quiz_questions1";
        public static final String COLUMN_QUESTION = "question";
        public static final String COLUMN_OPTION1 = "option1";
        public static final String COLUMN_OPTION2 = "option2";
        public static final String COLUMN_OPTION3 = "option3";
        public static final String COLUMN_OPTION4 = "option4";
        public static final String COLUMN_ANSWER_NR = "answer_nr";
        public static final String COLUMN_DIFFICULTY = "difficulty";
        public static final String COLUMN_CATEGORY_ID = "category_id";
    }
}