package org.freedu.basicrecyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import org.freedu.basicrecyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var flagAdapter: FlagAdapter
    private lateinit var flagList: List<FlagModel>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadFlags()


        flagAdapter = FlagAdapter(flagList)


        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = flagAdapter
        }
    }

    private fun loadFlags() {
        // Add your flags here
        flagList = listOf(
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("india", "Dhaka", R.drawable.bd_img),
            FlagModel("pakistan", "Dhaka", R.drawable.bd_img),
            FlagModel("nepal", "Dhaka", R.drawable.bd_img),
            FlagModel("noakhali", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),
            FlagModel("Bangladesh", "Dhaka", R.drawable.bd_img),


        )

        // Add as many flags as you want
    }
}