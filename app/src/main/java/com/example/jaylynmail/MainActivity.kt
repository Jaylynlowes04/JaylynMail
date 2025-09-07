package com.example.jaylynmail

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager // Import LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView // Import RecyclerView

class MainActivity : AppCompatActivity() {
    lateinit var emails: List<Email> // Assuming Email is a defined data class
    // Declare emailsRv as a class member if you need to access it from other methods
    // lateinit var emailsRv: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main) // Make sure this layout contains R.id.emailsRv
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- Start of RecyclerView setup ---
        // Lookup the RecyclerView in activity layout
        val emailsRv = findViewById<RecyclerView>(R.id.emailsRv) // emailsRv can be a local variable if only used here

        // Fetch the list of emails
        // Make sure EmailFetcher and getEmails() are correctly defined and accessible
        emails = EmailFetcher.getEmails()

        // Create adapter passing in the list of emails
        // Make sure EmailAdapter is correctly defined and takes List<Email>
        val adapter = EmailAdapter(emails)

        // Attach the adapter to the RecyclerView to populate items
        emailsRv.adapter = adapter

        // Set layout manager to position the items
        emailsRv.layoutManager = LinearLayoutManager(this) // 'this' refers to the Activity context
        // --- End of RecyclerView setup ---


        }
    }

