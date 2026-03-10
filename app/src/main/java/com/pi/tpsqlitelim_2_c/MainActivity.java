package com.pi.tpsqlitelim_2_c;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnSeConnecter,btnEnregistrer,btnMPOublie;
    EditText edtLogin,edtMP;
    TextView txtMessage;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = openOrCreateDatabase("mabase",MODE_PRIVATE,null);
        db.execSQL("create table if not exists users(userid int, login varchar, mp varchar)");
        SQLiteStatement s= db.compileStatement("select count(*) from users;");
        long count = s.simpleQueryForLong();
        if(count == 0){
            db.execSQL("insert into users values(1,'admin','123456')");
            db.execSQL("insert into users values(2,'toto','mptoto')");
        }
        //Emplacement de notre base de données:(voir Device Explorer) /data/data/com.pi.tpsqlitelim_2_c/databases/mabase
        btnSeConnecter = findViewById(R.id.btnSeConnecter);
        btnEnregistrer = findViewById(R.id.btnEnregistrer);
        btnMPOublie= findViewById(R.id.btnMPOublie);
        edtLogin= findViewById(R.id.edtLoginE);
        edtMP= findViewById(R.id.edtMPE);
        txtMessage = findViewById(R.id.txtMessage);

        btnEnregistrer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(),EnregistrementActivity.class);
                startActivity(i);
            }
        });
        btnSeConnecter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //VERSION STATIQUE
             /*   String sLogin = edtLogin.getText().toString();
                String sMP = edtMP.getText().toString();
                if(sLogin.equals("admin") && sMP.equals("123456")){
                    txtMessage.setText("Bonjour admin");
                }else{
                    txtMessage.setText("Problème de connexion...");
                }*/
                //VERSION DYNAMIQUE
                String sLogin = edtLogin.getText().toString();
                String sMP = edtMP.getText().toString();
                Cursor c = db.rawQuery("select mp from users where login=?",new String[]{sLogin});
                if(c.getCount() >0){
                    c.moveToFirst();
                    String dbMP = c.getString(0);
                    if(sMP.equals(dbMP)){
                       // txtMessage.setText("Bonjour " + sLogin);
                        Intent iWelcome = new Intent(getApplicationContext(), WelcomeActivity.class);
                        iWelcome.putExtra("NAME",sLogin);
                        startActivity(iWelcome);
                    }else{
                        edtLogin.setText("");
                        edtMP.setText("");
                        txtMessage.setText("Problème de connexion...");
                    }
                }else{
                    edtLogin.setText("");
                    edtMP.setText("");
                    txtMessage.setText("Problème de connexion...");
                }


            }
        });


    }
}