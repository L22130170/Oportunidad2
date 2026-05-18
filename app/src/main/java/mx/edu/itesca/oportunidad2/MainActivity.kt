package mx.edu.itesca.oportunidad2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cantidades
        val edtCantidad1 = findViewById<EditText>(R.id.edtCantidad1)
        val edtCantidad2 = findViewById<EditText>(R.id.edtCantidad2)
        val edtCantidad3 = findViewById<EditText>(R.id.edtCantidad3)

        // Precios
        val edtPrecio1 = findViewById<EditText>(R.id.edtPrecio1)
        val edtPrecio2 = findViewById<EditText>(R.id.edtPrecio2)
        val edtPrecio3 = findViewById<EditText>(R.id.edtPrecio3)

        // Resultados
        val txtSubtotal = findViewById<TextView>(R.id.txtSubtotal)
        val txtIVA = findViewById<TextView>(R.id.txtIVA)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        // Botón
        val btnFacturar = findViewById<Button>(R.id.btnFacturar)

        val formato = DecimalFormat("#,##0.00")

        btnFacturar.setOnClickListener {

            // Obtener valores (si están vacíos, usar 0)
            val cantidad1 = edtCantidad1.text.toString().toDoubleOrNull() ?: 0.0
            val cantidad2 = edtCantidad2.text.toString().toDoubleOrNull() ?: 0.0
            val cantidad3 = edtCantidad3.text.toString().toDoubleOrNull() ?: 0.0

            val precio1 = edtPrecio1.text.toString().toDoubleOrNull() ?: 0.0
            val precio2 = edtPrecio2.text.toString().toDoubleOrNull() ?: 0.0
            val precio3 = edtPrecio3.text.toString().toDoubleOrNull() ?: 0.0

            // Calcular importe por producto
            val importe1 = cantidad1 * precio1
            val importe2 = cantidad2 * precio2
            val importe3 = cantidad3 * precio3

            // Subtotal
            val subtotal = importe1 + importe2 + importe3

            // IVA 16%
            val iva = subtotal * 0.16

            // Total
            val total = subtotal + iva

            // Mostrar resultados
            txtSubtotal.text = "Subtotal: $${formato.format(subtotal)}"
            txtIVA.text = "IVA (16%): $${formato.format(iva)}"
            txtTotal.text = "Total: $${formato.format(total)}"

            // Mensaje
            Toast.makeText(
                this,
                "Factura generada correctamente",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}