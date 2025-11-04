package student.projects.fkj_consultants_app.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth
import student.projects.fkj_consultants_app.R

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var bottomNav: BottomNavigationView

    private lateinit var btnUserQuotations: Button
    private lateinit var btnInventory: Button
    private lateinit var btnMessaging: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        auth = FirebaseAuth.getInstance()

        btnUserQuotations = findViewById(R.id.btnUserQuotations)
        btnInventory = findViewById(R.id.btnInventory)
        btnMessaging = findViewById(R.id.btnMessaging)
        bottomNav = findViewById(R.id.bottomNavigation)

        btnUserQuotations.setOnClickListener {
            startActivity(Intent(this, AdminQuotationListActivity::class.java))
        }

        btnInventory.setOnClickListener {
            startActivity(Intent(this, InventoryActivity::class.java))
        }

        btnMessaging.setOnClickListener {
            Toast.makeText(this, "Messaging Selected", Toast.LENGTH_SHORT).show()
        }

        // Bottom navigation handling
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Navigate to Admin Dashboard
                    startActivity(Intent(this, AdminDashboardActivity::class.java))
                    true
                }
                R.id.nav_catalog -> {
                    // Navigate to CatalogActivity (replace with your catalog activity)
                    startActivity(Intent(this, CatalogActivity::class.java))
                    true
                }
                R.id.nav_dashboard -> {
                    // Navigate to DashboardActivity (replace with your dashboard activity)
                    startActivity(Intent(this, AdminDashboardActivity::class.java))
                    true
                }
                R.id.nav_messages -> {
                    // Navigate to MessagesActivity (replace with your messages activity)
                    startActivity(Intent(this, AdminDashboardActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    // Navigate to ProfileActivity
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

    }
}