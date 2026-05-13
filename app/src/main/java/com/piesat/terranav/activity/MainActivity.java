package com.piesat.terranav.activity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.piesat.terranav.R;
import com.piesat.terranav.python.PythonBridge;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView test = findViewById(R.id.tv_python_demo);
        test.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                testPython();
            }
        });


    }

    private void testPython() {
        try {
            String result = PythonBridge.test(this);
            Log.d("PythonDemo", result);
            Toast.makeText(this, result, 0).show();
        } catch (Exception e) {
            Log.e("PythonDemo", "run python demo failed", e);
            Toast.makeText(this, "Python demo failed: " + e.getMessage(), 0).show();
        }
    }
}