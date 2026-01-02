package lat.pam.droidcafe

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // Setup Spinner City: default Jakarta seperti di screenshot
        val spinner: Spinner = findViewById(R.id.city_spinner)
        val cities = arrayOf("Jakarta", "Kota Bandung", "Kota Cimahi", "Kabupaten Bandung", "Bekasi", "Depok")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, cities)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        spinner.setSelection(0) // default "Jakarta"
    }

    // Handler RadioButton (Toast konfirmasi pilihan)
    fun onRadioButtonClicked(view: View) {
        val checked = (view as RadioButton).isChecked
        when (view.id) {
            R.id.sameday -> if (checked) toast("Same day messenger service")
            R.id.nextday -> if (checked) toast("Next day ground delivery")
            R.id.pickup  -> if (checked) toast("Pick up")
        }
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}