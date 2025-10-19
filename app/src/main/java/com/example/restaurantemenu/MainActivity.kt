    package com.example.restaurantemenu

    import android.os.Bundle
    import android.text.Editable
    import android.text.TextWatcher
    import android.widget.EditText
    import android.widget.Switch
    import android.widget.TextView
    import androidx.appcompat.app.AppCompatActivity
    import com.example.restaurantemenu.R
    import com.example.restaurantemenu.modelo.Plato
    import java.text.NumberFormat
    import java.util.Locale
    import kotlin.math.roundToInt

    class MainActivity : AppCompatActivity() {

        // UI
        private lateinit var etCantPastel: EditText
        private lateinit var etCantCazuela: EditText
        private lateinit var tvSubtotalPastel: TextView
        private lateinit var tvSubtotalCazuela: TextView
        private lateinit var tvSubtotal: TextView
        private lateinit var tvPropina: TextView
        private lateinit var tvTotal: TextView
        private lateinit var swPropina: Switch


        private val pastel = Plato(nombre = "Pastel de Choclo", precio = 12000)
        private val cazuela = Plato(nombre = "Cazuela", precio = 10000)

        // Formato moneda CLP
        private val formato: NumberFormat by lazy {
            NumberFormat.getCurrencyInstance(Locale("es", "CL"))
        }

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            // Referencias a la UI
            etCantPastel = findViewById(R.id.cantidadPastel)
            etCantCazuela = findViewById(R.id.cantidadCazuela)
            tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
            tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
            tvSubtotal = findViewById(R.id.tvSubtotal)
            tvPropina = findViewById(R.id.tvPropina)
            tvTotal = findViewById(R.id.tvTotal)
            swPropina = findViewById(R.id.swPropina)

            // Listeners
            val watcher = object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) { actualizarTotales() }
            }
            etCantPastel.addTextChangedListener(watcher)
            etCantCazuela.addTextChangedListener(watcher)
            swPropina.setOnCheckedChangeListener { _, _ -> actualizarTotales() }

            actualizarTotales()
        }

        private fun actualizarTotales() {
            // Actualiza cantidades del modelo desde la UI
            pastel.cantidad = etCantPastel.text.toString().toIntOrNull() ?: 0
            cazuela.cantidad = etCantCazuela.text.toString().toIntOrNull() ?: 0

            // Usa el comportamiento del modelo
            val subPastel = pastel.calcularSubtotal()
            val subCazuela = cazuela.calcularSubtotal()
            val subtotal = subPastel + subCazuela

            val propina = if (swPropina.isChecked) (subtotal * 0.10).roundToInt() else 0
            val total = subtotal + propina


            tvSubtotalPastel.text = formato.format(subPastel)
            tvSubtotalCazuela.text = formato.format(subCazuela)
            tvSubtotal.text = "Subtotal: ${formato.format(subtotal)}"
            tvPropina.text = "Propina: ${formato.format(propina)}"
            tvTotal.text = "Total: ${formato.format(total)}"
        }
    }
