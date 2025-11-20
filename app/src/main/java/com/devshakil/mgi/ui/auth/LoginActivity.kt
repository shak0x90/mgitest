package com.devshakil.mgi.ui.auth

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.devshakil.mgi.R
import com.devshakil.mgi.base.BaseActivity
import com.devshakil.mgi.databinding.ActivityLoginBinding
import com.devshakil.mgi.network.DataObserver
import com.devshakil.mgi.network.DataResource
import com.devshakil.mgi.network.Status
import com.devshakil.mgi.prefmanager.AppPreference.Companion.FNAME
import com.devshakil.mgi.prefmanager.AppPreference.Companion.TOKEN
import com.devshakil.mgi.prefmanager.AppPreference.Companion.USERID
import com.devshakil.mgi.prefmanager.AppPreference.Companion.USERLAT
import com.devshakil.mgi.prefmanager.AppPreference.Companion.USERLONG
import com.devshakil.mgi.prefmanager.AppPreference.Companion.USERNAME
import com.devshakil.mgi.ui.auth.model.LoginDT
import com.devshakil.mgi.ui.home.HomeActivity
import com.devshakil.mgi.utils.hideLoader
import com.devshakil.mgi.utils.showLoader
import com.google.android.material.snackbar.Snackbar

class LoginActivity : BaseActivity() {
    lateinit var binding: ActivityLoginBinding
    private val viewModel: authViewModel by viewModels()
    val getLoginaObserver = DataObserver { getLoginResponse(it) }
    val TAG = "LoginaActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityLoginBinding.inflate(layoutInflater)

        super.onCreate(savedInstanceState)

        setContentView(binding.root)

    }

    override fun observeClickEvents() {

    }

    override fun setUpView(savedInstanceState: Bundle?) {

    }

    override fun observeViewModelEvents() {
        viewModel.getLoginLoveData.observe(this, getLoginaObserver)
    }
    private fun getLoginResponse(response: DataResource<*>) {

        showLoader()
        when (response.status) {
            Status.SUCCESS -> {
                hideLoader()
                Toast.makeText(this, "Log in Successfully", Toast.LENGTH_SHORT).show()

                val logindata = response.data as LoginDT



                if (logindata.data?.user?.isActive == true) {
                    appPreference.setToken(TOKEN, logindata.data?.token.toString().trim())

                    appPreference.setUserName(USERNAME, logindata.data?.user?.username)
                    appPreference.setNamer(FNAME, logindata.data?.user?.firstName)
                    appPreference.setUserID(USERID, logindata.data?.user?.id)
                    appPreference.setuserLat(USERLAT, logindata.data?.user?.homeLat.toString())
                    appPreference.setuserLong(USERLONG, logindata.data?.user?.homeLong.toString())
                    //appPreference.setUserType(USERTYPE, logindata.data?.user?.usertype)



                    gohome()

                } else {
                    Toast.makeText(this, "Not A Valid USer", Toast.LENGTH_SHORT).show()
                }

            }

            Status.ERROR -> {
                hideLoader()
                Log.d(TAG, "Full Response: $response")
                Log.d(TAG, "Response Data: ${response.data}")
                Log.d(TAG, "Extracted Message: ${response.message}")

                val errorMessage = response.message ?: "An error occurred. Please try again."
                // errorMessage.toast(this) // Display the error message
                Snackbar.make(binding.root, errorMessage, Snackbar.LENGTH_SHORT).show()
                gohome()
            }

            Status.LOADING -> {
                showLoader()
            }
        }


    }

    private fun gohome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }
}