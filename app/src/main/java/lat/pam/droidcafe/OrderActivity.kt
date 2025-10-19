package lat.pam.droidcafe

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // Inisialisasi Spinner
        val spinner: Spinner = findViewById(R.id.city_spinner)
        ArrayAdapter.createFromResource(
            this,
            R.array.city_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter
        }
    }

    fun onRadioButtonClicked(view: View) {
        val checked = (view as RadioButton).isChecked
        if (checked) {
            val deliveryMethod = when (view.id) {
                R.id.sameday -> getString(R.string.same_day_messenger_service)
                R.id.nextday -> getString(R.string.next_day_ground_delivery)
                R.id.pickup -> getString(R.string.pick_up)
                else -> ""
            }
            Toast.makeText(this, deliveryMethod, Toast.LENGTH_SHORT).show()
        }
    }
}
