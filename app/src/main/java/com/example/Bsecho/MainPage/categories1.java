package com.example.Bsecho.MainPage;
//the very main page that lead user to app main pages (exams, exercizes, books)
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.Bsecho.R;

public class categories1 extends AppCompatActivity {

    // ***define buttons as "Button" class so xml R.layout.main_page can read it and initialize those parameters as buttons

    @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate( savedInstanceState );

 // *2 attach this class "categories1" to layout.main_page
                setContentView( R.layout.main_page );

 //categorise button as "Button" class so it can be effective and attach buttons values to @buttons_ids at xml page
            // *1 Define it
        Button button1 = (Button) findViewById( R.id.button );
        Button button2 = (Button) findViewById( R.id.button2 );
        Button button3 = (Button) findViewById( R.id.button3 );


            //set buttons as OnClickListener for a callback to be invoked when a view is clicked
            // and the view here is the main pages
            // so if we want to translate it to english when the id of buttonX is called
                        button1.setOnClickListener( v -> openActivity1() );
                        button2.setOnClickListener( v -> openActivity2() );
                        button3.setOnClickListener( v -> openActivity3() );

    }
    //methods that called openActivityx mainly its for connect the 3 categories classes to the xml buttons (intents)

    public void openActivity1() {
        Intent intent = new Intent( this, categories2.class );
        startActivity( intent );

    }
    public void openActivity2() {
        Intent intent2 = new Intent( this, categories3.class );
        startActivity( intent2 );
    }

    public void openActivity3() {
        Intent intent3 = new Intent( this, categories4.class );
        startActivity( intent3 );
    }





}



