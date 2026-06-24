package com.example.Bsecho.MainPage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.Bsecho.R;
//exams main page
public class categories4 extends AppCompatActivity {

    String exam1 = "https://www.nite.org.il/wp-content/uploads/2020/11/psychometric_fall_2020_acc_AR.pdf";
    String exam2 = "https://www.nite.org.il/wp-content/uploads/2020/09/psychometric_summer_2020_AR-2_acc.pdf";
    String exam3 = "https://www.nite.org.il/wp-content/uploads/2020/10/psychometric_spring_2020_AR_acc-1.pdf";
    String exam4 = "https://www.nite.org.il/wp-content/uploads/2020/11/psychometric_winter_2019_acc_AR.pdf";
    String exam5 = "https://www.nite.org.il/wp-content/uploads/2019/10/autumn19-AR.pdf";
    String exam6 = "https://www.nite.org.il/wp-content/uploads/2019/08/summer19-AR.pdf";
    String exam7 = "hhttps://www.nite.org.il/wp-content/uploads/2019/05/1904-PIRSUM-ARAB.pdf";
    String exam8 = "https://www.nite.org.il/wp-content/uploads/2019/05/psychometric_dec_2018_arab.pdf";
    String exam9 = "https://nite.org.il/files/psych/psychometric_september_2018_arab.pdf";
    String exam10 = "https://www.nite.org.il/wp-content/uploads/2019/05/psychometric_july_2018_arab.pdf";
    String exam11= "https://www.nite.org.il/files/psych/psychometric_april_2018_arab.pdf";
    String exam12 = "https://www.nite.org.il/files/psych/psychometric_dec_2017_arab.pdf";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.exams_main_page );
        Button button1 = findViewById( R.id.button1 );
        Button button2 = findViewById( R.id.button2 );
        Button button3 = findViewById( R.id.button3 );
        Button button4 = findViewById( R.id.button4 );
        Button button5 = findViewById( R.id.button5 );
        Button button6 = findViewById( R.id.button6 );
        Button button7 = findViewById( R.id.button7 );
        Button button8 = findViewById( R.id.button8 );
        Button button9 = findViewById( R.id.button9 );
        Button button10 = findViewById( R.id.button10 );
        Button button11 = findViewById( R.id.button11 );
        Button button12 = findViewById( R.id.button12 );

        button1.setOnClickListener( v -> openActivity1() );
        button2.setOnClickListener( v -> openActivity2() );
        button3.setOnClickListener( v -> openActivity3() );
        button4.setOnClickListener( v -> openActivity4() );
        button5.setOnClickListener( v -> openActivity5() );
        button6.setOnClickListener( v -> openActivity6() );
        button7.setOnClickListener( v -> openActivity7() );
        button8.setOnClickListener( v -> openActivity8() );
        button9.setOnClickListener( v -> openActivity9() );
        button10.setOnClickListener( v -> openActivity10() );
        button11.setOnClickListener( v -> openActivity11() );
        button12.setOnClickListener( v -> openActivity12() );

    }

    Intent i = new Intent(Intent.ACTION_VIEW);

    public void openActivity1() {
        i.setData( Uri.parse(exam1));
        startActivity(i);
    }
    public void openActivity2() {
        i.setData( Uri.parse(exam2));
        startActivity(i);
    }
    public void openActivity3() {
        i.setData( Uri.parse(exam3));
        startActivity(i);
    }
    public void openActivity4() {
        i.setData( Uri.parse(exam4));
        startActivity(i);
    }
    public void openActivity5() {
        i.setData( Uri.parse(exam5));
        startActivity(i);
    }
    public void openActivity6() {
        i.setData( Uri.parse(exam6));
        startActivity(i);
    }
    public void openActivity7() {
        i.setData( Uri.parse(exam7));
        startActivity(i);
    }
    public void openActivity8() {
        i.setData( Uri.parse(exam8));
        startActivity(i);
    }
    public void openActivity9() {
        i.setData( Uri.parse(exam9));
        startActivity(i);
    }
    public void openActivity10() {
        i.setData( Uri.parse(exam10));
        startActivity(i);
    }
    public void openActivity11() {
        i.setData( Uri.parse(exam11));
        startActivity(i);
    }
    public void openActivity12() {
        i.setData( Uri.parse(exam12));
        startActivity(i);
    }}