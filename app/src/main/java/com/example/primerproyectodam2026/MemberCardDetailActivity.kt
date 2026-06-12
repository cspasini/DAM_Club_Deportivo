package com.example.primerproyectodam2026

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.pdf.PdfDocument
import java.text.SimpleDateFormat
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.File
import java.io.FileOutputStream
import java.util.Date
import java.util.Locale

class MemberCardDetailActivity : AppCompatActivity() {

    private lateinit var helper: SQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member_card_detail)


        helper = SQLiteHelper(this)

        val idPersona =
            intent.getIntExtra(
                "ID_PERSONA",
                -1
            )

        val tvNumeroSocio =
            findViewById<TextView>(
                R.id.tvNumeroSocio
            )

        val tvNombreSocio =
            findViewById<TextView>(
                R.id.tvNombreSocio
            )

        val tvDniSocio =
            findViewById<TextView>(
                R.id.tvDniSocio
            )

        val tvEstado = findViewById<TextView>(
            R.id.tvEstado
        )

        val layoutCarnet = findViewById<LinearLayout>(R.id.layoutCarnet)

        val socio =
            helper.obtenerPersonaPorId(
                idPersona
            )

        if (socio != null) {

            tvNumeroSocio.text =
                "Socio N° %05d".format(socio.idPersona)

            tvNombreSocio.text =
                "${socio.nombre} ${socio.apellido}"

            tvDniSocio.text =
                "DNI: ${socio.dni}"


            val tvFechaEmision =
                findViewById<TextView>(
                    R.id.tvFechaEmision
                )

            tvFechaEmision.text =
                "Emitido: ${
                    SimpleDateFormat(
                        "dd/MM/yyyy",
                        Locale.getDefault()
                    ).format(Date())
                }"


            tvEstado.text = "SOCIO ACTIVO"

            //Boton compartir
            val btnCompartir =
                findViewById<Button>(R.id.btnCompartir)

            btnCompartir.setOnClickListener {

                val texto = """
                    CLUB DEPORTIVO
        
                    Socio N° ${socio.idPersona}
        
                    ${socio.nombre} ${socio.apellido}
        
                    DNI: ${socio.dni}
                """.trimIndent()

                val intent = Intent(Intent.ACTION_SEND)

                intent.type = "text/plain"

                intent.putExtra(
                    Intent.EXTRA_TEXT,
                    texto
                )

                startActivity(
                    Intent.createChooser(
                        intent,
                        "Compartir carnet"
                    )
                )
                // Boton descargar
                val btnDescargar =
                    findViewById<Button>(
                        R.id.btnDescargar
                    )

                btnDescargar.setOnClickListener {

                    val nombreArchivo =
                        "Carnet_.${socio.nombre}_${socio.apellido}.pdf"

                    generarPdf(layoutCarnet, nombreArchivo)
                }

            }
        }

    }

    // metodo para generar el PDF
    private fun generarPdf(
        carnetView: View,
        nombreArchivo: String
    ) {

        val bitmap =
            obtenerBitmapDesdeView(
                carnetView
            )

        val pdf =
            PdfDocument()

        val paginaInfo =
            PdfDocument.PageInfo.Builder(
                bitmap.width,
                bitmap.height,
                1
            ).create()

        val pagina =
            pdf.startPage(
                paginaInfo
            )


        pagina.canvas.drawBitmap(
            bitmap,
            0f,
            0f,
            null
        )

        pdf.finishPage(
            pagina
        )

        val archivo = File(
            getExternalFilesDir(null),
            nombreArchivo
        )

        pdf.writeTo(
            FileOutputStream(
                archivo
            )
        )

        pdf.close()

        Toast.makeText(
            this,
            "PDF guardado correctamente",
            Toast.LENGTH_LONG
        ).show()

    }

    // crea un carnet como Bitmap
    private fun obtenerBitmapDesdeView(
        view: View
    ): Bitmap {

        val bitmap =
            Bitmap.createBitmap(
                view.width,
                view.height,
                Bitmap.Config.ARGB_8888
            )

        val canvas =
            Canvas(bitmap)

        view.draw(canvas)

        return bitmap
    }
}
