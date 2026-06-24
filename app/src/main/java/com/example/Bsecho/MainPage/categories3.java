package com.example.Bsecho.MainPage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.Bsecho.PDFPages.Arabic_category;
import com.example.Bsecho.PDFPages.Eng_category;
import com.example.Bsecho.PDFPages.Math_category;
import com.example.Bsecho.R;

//pdfffffffff main page
public class categories3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.main_pdf_page );

        Button button1 = findViewById( R.id.button );
        Button button2 = findViewById( R.id.button2 );
        Button button3 = findViewById( R.id.button3 );

        button1.setOnClickListener( v -> openActivity1() );
        button2.setOnClickListener( v -> openActivity2() );
        button3.setOnClickListener( v -> openActivity3() );
    }

    public void openActivity1() {
        Intent intent1 = new Intent( this, Arabic_category.class );
        startActivity( intent1 );
    }
    public void openActivity2() {
        Intent intent2 = new Intent( this, Math_category.class );
        startActivity( intent2 );
    }
    public void openActivity3() {
        Intent intent3 = new Intent( this, Eng_category.class );
        startActivity( intent3 );
    }
}
