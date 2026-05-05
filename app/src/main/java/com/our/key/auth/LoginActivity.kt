package com.our.key.auth

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.our.key.Functions.toastMessage
import com.our.key.Functions.visibilityFunction
import com.our.key.GoogleAuthHelper
import com.our.key.HomeActivity
import com.our.key.R

class LoginActivity : AppCompatActivity() {
    private lateinit var auth : FirebaseAuth
    private lateinit var googleSignInClient: GoogleSignInClient
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        auth = FirebaseAuth.getInstance()

        val rememberBox = findViewById<LinearLayout>(R.id.cbRemember)
        val box = findViewById<View>(R.id.box)
        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val googleSignIn = findViewById<LinearLayout>(R.id.btnGoogle)
        val signInBtn = findViewById<TextView>(R.id.signupBtn)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val visibilityImage = findViewById<ImageView>(R.id.visibilityImage)


        signInBtn.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
        loginBtn.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }


        visibilityImage.setOnClickListener {

            visibilityFunction(visibilityImage,etPassword)

        }



        var checked = false
        rememberBox.setOnClickListener {
            checked = !checked
            box.setBackgroundResource(
                if (checked)
                    R.drawable.ic_checkbox_checked
                else
                    R.drawable.ic_checkbox_unchecked
            )
        }
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        googleSignIn.setOnClickListener {
            launcher.launch(googleSignInClient.signInIntent)
        }


    }
    private val launcher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
                val account = task.result

                GoogleAuthHelper.firebaseAuthWithGoogle(
                    context = this,
                    auth = auth,
                    idToken = account.idToken!!,
                    onSuccess = { user ->
                        val intent = Intent(this, HomeActivity::class.java)
                        intent.putExtra("email", user?.email)
                        intent.putExtra("userName", user?.displayName)
                        startActivity(intent)
                        toastMessage(this, "Successful")
                    },
                    onFailure = {
                        toastMessage(this, "Failed")
                    }
                )
            }
        }
}