package com.pi.tpsqlitelim_2_c;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EnregistrementActivity extends AppCompatActivity {

    ImageButton ibtnSaveUser;
    EditText edtLoginE, edtMPE,edtMPE2;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_enregistrement);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = openOrCreateDatabase("mabase",MODE_PRIVATE,null);
        ibtnSaveUser = findViewById(R.id.ibtnSaveUser);
        edtLoginE = findViewById(R.id.edtLoginE);
        edtMPE = findViewById(R.id.edtMPE);
        edtMPE2 = findViewById(R.id.edtMPE2);

        ibtnSaveUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            String sLogin = edtLoginE.getText().toString();
                String sMP1 = edtMPE.getText().toString();
                String sMP2 = edtMPE2.getText().toString();


            }
        });

    }
}