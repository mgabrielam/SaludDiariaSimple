package com.example.bbddsimple

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bbddsimple.databinding.ActivityMainBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var database: FirebaseDatabase
    private lateinit var ref: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = FirebaseDatabase.getInstance()
        ref = database.getReference("registros_salud")

        binding.btnGuardar.setOnClickListener {
            guardarRegistro()
        }
    }

    private fun guardarRegistro() {
        val nombre = binding.etNombre.text.toString().trim()
        val animoTexto = binding.etAnimo.text.toString().trim()
        val estresTexto = binding.etEstres.text.toString().trim()
        val horasTexto = binding.etHorasSueno.text.toString().trim()
        val observacion = binding.etObservacion.text.toString().trim()

        if (nombre.isEmpty() || animoTexto.isEmpty() || estresTexto.isEmpty() || horasTexto.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val animo = animoTexto.toIntOrNull()
        val estres = estresTexto.toIntOrNull()
        val horas = horasTexto.toIntOrNull()

        if (animo == null || estres == null || horas == null) {
            Toast.makeText(this, "Ingrese valores numéricos válidos", Toast.LENGTH_SHORT).show()
            return
        }

        if (animo !in 1..5 || estres !in 1..5) {
            Toast.makeText(this, "Ánimo y estrés deben estar entre 1 y 5", Toast.LENGTH_SHORT).show()
            return
        }

        val id = ref.push().key
        if (id == null) {
            Toast.makeText(this, "No se pudo generar el identificador", Toast.LENGTH_SHORT).show()
            return
        }

        val registro = RegistroSalud(
            id = id,
            nombre = nombre,
            animo = animo,
            estres = estres,
            horasSueno = horas,
            observacion = observacion
        )

        ref.child(id).setValue(registro)
            .addOnSuccessListener {
                Toast.makeText(this, "Registro guardado correctamente", Toast.LENGTH_SHORT).show()
                limpiarCampos()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }

    private fun limpiarCampos() {
        binding.etNombre.text?.clear()
        binding.etAnimo.text?.clear()
        binding.etEstres.text?.clear()
        binding.etHorasSueno.text?.clear()
        binding.etObservacion.text?.clear()
    }
}