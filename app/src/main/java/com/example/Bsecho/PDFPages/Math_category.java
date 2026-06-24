package com.example.Bsecho.PDFPages;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.Bsecho.R;

public class Math_category extends AppCompatActivity {

    private Button button;
    private Button button2;
    private Button button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.pdf_2ndpage );
        button = (Button) findViewById( R.id.button );
        button2 = (Button) findViewById( R.id.button2 );
        button3 = (Button) findViewById( R.id.button3 );


        button.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity1();
            }
        } );
        button2.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity2();
            }
        } );
        button3.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity3();
            }
        } );


    }
    public void openActivity1() {
        Intent intent = new Intent( this, com.example.Bsecho.PDFPages.Mwad_math.Subject1.class );
        startActivity( intent );
    }
    public void openActivity2() {
        Intent intent2 = new Intent( this, com.example.Bsecho.PDFPages.Mwad_math.Subject2.class );
        startActivity( intent2 );
    }
    public void openActivity3() {
        Intent intent3 = new Intent( this, com.example.Bsecho.PDFPages.Mwad_math.Subject3.class );
        startActivity( intent3 );
    }
}
