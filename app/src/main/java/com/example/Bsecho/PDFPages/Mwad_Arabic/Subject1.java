package com.example.Bsecho.PDFPages.Mwad_Arabic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.example.Bsecho.R;


public class Subject1 extends AppCompatActivity {

    PDFView mPDFView;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_arabic_book1);

        //PDF View
        PDFView pdfView = findViewById(R.id.pdfView);
        pdfView.fromAsset("book-arabic.pdf")
                .enableSwipe( ) // allows to block changing pages using swipe
                .swipeHorizontal(false)// allows to make the swiping Horizontal
                .enableDoubletap(true) // when doubled tapped itll zoom.
                .defaultPage(0)// to start from the very frist page at the chosen page
                .enableAnnotationRendering(false) // render annotations (such as comments, colors or forms)
                .password(null)
                .scrollHandle(null)
                .enableAntialiasing(true) // improve rendering a little bit on low-res screens
                // spacing between pages in dp. To define spacing color, set view background
                .spacing(0)
                .pageFitPolicy( FitPolicy.WIDTH)
                .load();
    }
}

