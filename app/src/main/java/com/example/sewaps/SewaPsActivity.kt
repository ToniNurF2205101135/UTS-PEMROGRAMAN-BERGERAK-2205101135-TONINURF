package com.example.sewaps

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import java.text.NumberFormat
import java.util.Locale

class SewaPsActivity : AppCompatActivity() {

    // simpan total harga sebagai angka (PENTING)
    private var totalHarga = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sewa_ps)

        val edtNama = findViewById<EditText>(R.id.edtNama)
        val spinnerPs = findViewById<Spinner>(R.id.spinnerPs)
        val edtHari = findViewById<EditText>(R.id.edtHari)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)
        val edtBayar = findViewById<EditText>(R.id.edtBayar)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val btnProses = findViewById<Button>(R.id.btnProses)

        // Spinner PS
        val psList = arrayOf("PS 3", "PS 4", "PS 5")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, psList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerPs.adapter = adapter

        // HITUNG HARGA
        btnHitung.setOnClickListener {

            val lamaText = edtHari.text.toString()

            if (lamaText.isEmpty()) {
                Toast.makeText(this, "Masukkan lama sewa", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val lama = lamaText.toInt()

            val hargaPerHari = when (spinnerPs.selectedItem.toString()) {
                "PS 3" -> 50000
                "PS 4" -> 100000
                else -> 150000
            }

            totalHarga = hargaPerHari * lama

            // tampilkan dengan format rupiah
            tvHarga.text = formatRupiah(totalHarga)
        }

        // PROSES SEWA
        btnProses.setOnClickListener {

            if (edtNama.text.isEmpty() || edtBayar.text.isEmpty()) {
                Toast.makeText(this, "Lengkapi data terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val nama = edtNama.text.toString()
            val ps = spinnerPs.selectedItem.toString()
            val hari = edtHari.text.toString().toInt()
            val bayar = edtBayar.text.toString().toInt()

            val intent = Intent(this, StrukActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("ps", ps)
            intent.putExtra("hari", hari)
            intent.putExtra("total", totalHarga)
            intent.putExtra("bayar", bayar)

            startActivity(intent)
        }
    }

    // FUNGSI FORMAT RUPIAH (POSISI SUDAH BENAR)
    private fun formatRupiah(angka: Int): String {
        val localeID = Locale("in", "ID")
        val format = NumberFormat.getCurrencyInstance(localeID)
        return format.format(angka).replace(",00", "")
    }
}
