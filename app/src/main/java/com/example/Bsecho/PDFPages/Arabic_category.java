package com.example.Bsecho.PDFPages;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.Bsecho.R;

public class Arabic_category extends AppCompatActivity {
    // define parameters from Button type
    private Button button;
    private Button button2;
    private Button button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.pdf_1stpage ); //attach this class.java to layout.xml
        button = findViewById( R.id.button );
        button2 = findViewById( R.id.button2 );
        button3 = findViewById( R.id.button3 );// attach the button ids that alread gven at xml
        button.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity1();
            }
        } );
        button2.setOnClickListener( v -> openActivity2() );
        button3.setOnClickListener( v -> openActivity3() );
        //let the button open another activity when its onClicked
    }
    // define the activities and customize it to open specific wanted class.java
    public void openActivity1() {
        Intent intent = new Intent( this, com.example.Bsecho.PDFPages.Mwad_Arabic.Subject1.class );
        startActivity( intent );
    }
    public void openActivity2() {
        Intent intent2 = new Intent( this, com.example.Bsecho.PDFPages.Mwad_Arabic.Subject2.class );
        startActivity( intent2 );
    }
    public void openActivity3() {
        Intent intent3 = new Intent( this, com.example.Bsecho.PDFPages.Mwad_Arabic.Subject3.class );
        startActivity( intent3 );
    }
}
