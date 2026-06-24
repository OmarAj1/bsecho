package com.example.Bsecho.MainPage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.Bsecho.R;

public class categories2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );

        setContentView( R.layout.activity_all_categories );

        Button button = (Button) findViewById( R.id.button );
        Button button2 = (Button) findViewById( R.id.button2 );
        Button button3 = (Button) findViewById( R.id.button3 );

        button.setOnClickListener( v -> openActivity1() );
        button2.setOnClickListener( v -> openActivity2() );
        button3.setOnClickListener( v -> openActivity3() );
    }

    public void openActivity1() {
        Intent intent = new Intent( this, com.example.Bsecho.Arabic.MainActivity.class );
        startActivity( intent ); }

    public void openActivity2() {
        Intent intent2 = new Intent( this, com.example.Bsecho.ryadyat.MainActivity.class );
        startActivity( intent2 ); }

    public void openActivity3() {
        Intent intent3 = new Intent( this, com.example.Bsecho.Eng.MainActivity.class );
        startActivity( intent3 );}
}
// training questions main page
