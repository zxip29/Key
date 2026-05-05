package com.our.key.auth

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.our.key.Functions.toastMessage
import com.our.key.Functions.visibilityFunction
import com.our.key.GoogleAuthHelper
import com.our.key.HomeActivity
import com.our.key.R

class SignUpActivity : AppCompatActivity() {
    private lateinit var auth : FirebaseAuth
    private lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        auth = FirebaseAuth.getInstance()

        val passwordImage = findViewById<ImageView>(R.id.passwordImage)
        val confirmPasswordImage = findViewById<ImageView>(R.id.confirmPasswordImage)

        val passwordEdit = findViewById<EditText>(R.id.etPassword)
        val confirmPasswordEdit = findViewById<EditText>(R.id.confirmPassword)

        val signIn = findViewById<TextView>(R.id.signupBtn)

        val googleBtn = findViewById<LinearLayout>(R.id.btnGoogle)

        passwordImage.setOnClickListener {
            visibilityFunction(passwordImage,passwordEdit)
        }
        confirmPasswordImage.setOnClickListener {
            visibilityFunction(confirmPasswordImage,confirmPasswordEdit)
        }
        signIn.setOnClickListener {
            onBackPressed()
        }


        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        googleBtn.setOnClickListener {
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