package lat.pam.droidcafe

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment


class FirstFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.first_fragment, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageView>(R.id.donut).setOnClickListener {
            toast(getString(R.string.donut_order_message))
        }
        view.findViewById<ImageView>(R.id.ice_cream).setOnClickListener {
            toast(getString(R.string.ice_cream_order_message))
        }
        view.findViewById<ImageView>(R.id.froyo).setOnClickListener {
            toast(getString(R.string.froyo_order_message))
        }
    }

    private fun toast(msg: String) = Toast.makeText(requireActivity(), msg, Toast.LENGTH_SHORT).show()
}