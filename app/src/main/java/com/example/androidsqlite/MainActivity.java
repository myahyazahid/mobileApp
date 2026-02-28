package com.example.androidsqlite;

import androidx.appcompat.app.AppCompatActivity;
import android.view.*;
import java.util.ArrayList;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    DatabaseManager dm;
    private EditText eNm, eTelp, ekode;
    private Button bBaru, bSimpan, bUbah, bHapus;
    TableLayout tabel4data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dm = new DatabaseManager(this);

        tabel4data = findViewById(R.id.table_data);
        ekode = findViewById(R.id.edTextKode);
        eNm = findViewById(R.id.edTextNama);
        eTelp = findViewById(R.id.edTextPhone);

        bSimpan = findViewById(R.id.btnSimpan);
        bUbah = findViewById(R.id.btnUbah);
        bHapus = findViewById(R.id.btnHapus);
        bBaru = findViewById(R.id.btnBaru);

        bSimpan.setOnClickListener(v -> simpanTable());
        bUbah.setOnClickListener(v -> ubahTable());
        bHapus.setOnClickListener(v -> hapusTable());
        bBaru.setOnClickListener(v -> kosongkanField());

        updateTable();
    }

    protected void simpanTable() {
        try {
            dm.addRow(
                    Integer.parseInt(ekode.getText().toString()),
                    eNm.getText().toString(),
                    eTelp.getText().toString()
            );

            Toast.makeText(this,
                    eNm.getText().toString() + ", berhasil disimpan",
                    Toast.LENGTH_SHORT).show();

            updateTable();
            kosongkanField();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this,
                    "gagal simpan, " + e.toString(),
                    Toast.LENGTH_LONG).show();
        }
    }

    protected void ubahTable() {
        try {
            dm.UpdateRecord(
                    Integer.parseInt(ekode.getText().toString()),
                    eNm.getText().toString(),
                    eTelp.getText().toString()
            );

            Toast.makeText(this,
                    eNm.getText().toString() + ", berhasil diubah",
                    Toast.LENGTH_SHORT).show();

            updateTable();
            kosongkanField();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this,
                    "gagal ubah, " + e.toString(),
                    Toast.LENGTH_LONG).show();
        }
    }

    protected void hapusTable() {
        try {
            dm.DeleteRecord(Integer.parseInt(ekode.getText().toString()));

            Toast.makeText(this,
                    "Kode " + ekode.getText().toString() + " berhasil dihapus",
                    Toast.LENGTH_SHORT).show();

            updateTable();
            kosongkanField();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this,
                    "gagal hapus, " + e.toString(),
                    Toast.LENGTH_LONG).show();
        }
    }

    protected void kosongkanField() {
        eNm.setText("");
        eTelp.setText("");
        ekode.setText("");
    }

    protected void updateTable() {

        while (tabel4data.getChildCount() > 1) {
            tabel4data.removeViewAt(1);
        }

        ArrayList<ArrayList<Object>> data = dm.ambilSemuaBaris();

        for (int posisi = 0; posisi < data.size(); posisi++) {

            TableRow tabelBaris = new TableRow(this);
            ArrayList<Object> baris = data.get(posisi);

            TextView idTxt = new TextView(this);
            idTxt.setTextSize(18);
            idTxt.setText(" " + baris.get(0).toString() + ".");
            tabelBaris.addView(idTxt);

            TextView namaTxt = new TextView(this);
            namaTxt.setTextSize(18);
            namaTxt.setText(baris.get(1).toString());
            tabelBaris.addView(namaTxt);

            TextView telpTxt = new TextView(this);
            telpTxt.setTextSize(18);
            telpTxt.setText(baris.get(2).toString());
            tabelBaris.addView(telpTxt);

            tabel4data.addView(tabelBaris);
        }
    }
}