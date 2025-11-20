package com.devshakil.mgi.utils


import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.devshakil.mgi.R
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.*

private var loaderDialog: Dialog? = null

private var loaderVisible: Boolean = false

fun Fragment.showLoader() {
    if (loaderVisible) return // Prevent multiple dialogs

    loaderDialog = Dialog(requireContext())
    loaderDialog?.apply {
        requestWindowFeature(1)
        setContentView(R.layout.dialog_loader_view)
        setCanceledOnTouchOutside(false)
        window?.setBackgroundDrawableResource(android.R.color.transparent)
        show()
    }
    loaderVisible = true

    // Auto-dismiss handler
    val handler = Handler(Looper.getMainLooper())
    val runnable = Runnable {
        if (loaderVisible) {
            loaderDialog?.dismiss()
            loaderDialog = null
            loaderVisible = false
        }
    }
    loaderDialog?.setOnDismissListener {
        handler.removeCallbacks(runnable)
        loaderVisible = false
    }
    handler.postDelayed(runnable, 10000)
}

fun Activity.showLoader() {
    if (loaderVisible) return // Prevent multiple dialogs

    loaderDialog = Dialog(this)
    loaderDialog?.apply {
        requestWindowFeature(1)
        setContentView(R.layout.dialog_loader_view)
        setCanceledOnTouchOutside(false)
        window?.setBackgroundDrawableResource(android.R.color.transparent)
        show()
    }
    loaderVisible = true

    // Auto-dismiss handler
    val handler = Handler(Looper.getMainLooper())
    val runnable = Runnable {
        if (loaderVisible) {
            loaderDialog?.dismiss()
            loaderDialog = null
            loaderVisible = false
        }
    }
    loaderDialog?.setOnDismissListener {
        handler.removeCallbacks(runnable)
        loaderVisible = false
    }
    handler.postDelayed(runnable, 10000)
}

fun hideLoader() {
    try {
        if (loaderVisible) {
            loaderDialog?.dismiss()
            loaderDialog = null
            loaderVisible = false
        }
    } catch (e: Exception) {
        Log.e("exception", "loader exception", e)
    }
}



fun String.toast(context: Context, show: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(context, this, show).show()
}

fun Context.setAppLocale(language: String) {
    val locale = Locale(language)
    Locale.setDefault(locale)
    val config = resources.configuration
    config.setLocale(locale)
    createConfigurationContext(config)
    resources.updateConfiguration(
        config,
        resources.displayMetrics
    )
}

fun String.openBrowser(context: Context) {
    val defaultBrowser = Intent.makeMainSelectorActivity(
        Intent.ACTION_MAIN,
        Intent.CATEGORY_APP_BROWSER
    )
    defaultBrowser.data = Uri.parse(this)
    context.startActivity(defaultBrowser)
}

fun getLastKnownLocation(
    context: Context,
    onLocationReceived: (latitude: Double, longitude: Double) -> Unit
) {
    val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    // Check if permission is granted
    if (ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    ) {
        // Fetch the last known location
        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: Location? ->
                if (location != null) {
                    // Location is available, return latitude and longitude
                    onLocationReceived(location.latitude, location.longitude)
                } else {
                    // Location is null
                    Log.d("Location", "Location is null")
                }
            }
    } else {
        // Handle the case where permissions are not granted
        Log.d("Location", "Permission not granted")
    }
}

fun isEnglishText(input: String): Boolean {
    val pattern = "^[a-zA-Z0-9\\s.]+$" //  // Regex pattern for English letters, numbers, and spaces
    return input.matches(pattern.toRegex())
}

fun isNumber(input: String): Boolean {
    val pattern = "^[0-9]+$" // Regex pattern for English letters, numbers, and spaces
    return input.matches(pattern.toRegex())
}
fun extractDateBeforeT(isoDateTime: String): String {
    return isoDateTime.substringBefore("T")
}

fun formatDateTime(isoDateTime: String): String {
    return try {
        // Define input format (ISO 8601) and set timezone to UTC
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC")

        // Format the parsed date-time to a more readable format
        val outputFormat = SimpleDateFormat("MMMM d, yyyy", Locale.getDefault())
        val date = inputFormat.parse(isoDateTime)
        outputFormat.format(date ?: Date())
    } catch (e: Exception) {
        "Invalid Date-Time Format"
    }
}


fun formatTimeWithAmPm(isoTimestamp: String): String {
    // Define input format (ISO 8601)
    val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())

    // Define output format (with AM/PM)
    val outputFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())

    // Parse and format
    val date = inputFormat.parse(isoTimestamp)
    return outputFormat.format(date ?: Date())
}

fun getCurrentDate(): String {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val currentDate = Date()
    return dateFormat.format(currentDate)
}

fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
    val earthRadiusKm = 6371.0 // Radius of the Earth in kilometers

    val latDistance = Math.toRadians(lat2 - lat1)
    val lonDistance = Math.toRadians(lon2 - lon1)

    val a = sin(latDistance / 2) * sin(latDistance / 2) +
            cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
            sin(lonDistance / 2) * sin(lonDistance / 2)

    val c = 2 * atan2(sqrt(a), sqrt(1 - a))

    return earthRadiusKm * c // Distance in kilometers
}


fun showCustomDialog(
    context: Context,
    title: String,
    subtitle: String,
    confirmText: String = "Yes",
    cancelText: String = "Cancel",
    yesAction: () -> Unit,
    noAction: () -> Unit = {}
) {
    val dialog = Dialog(context)
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
    dialog.setContentView(R.layout.dialog_custom)
    dialog.setCancelable(false)

    val tvTitle = dialog.findViewById<TextView>(R.id.tvDialogTitle)
    val tvSubtitle = dialog.findViewById<TextView>(R.id.tvDialogSubtitle)
    val btnConfirm = dialog.findViewById<Button>(R.id.btnConfirm)
    val btnCancel = dialog.findViewById<Button>(R.id.btnCancel)

    tvTitle.text = title
    tvSubtitle.text = subtitle
    btnConfirm.text = confirmText
    btnCancel.text = cancelText

    btnConfirm.setOnClickListener {
        yesAction()
        dialog.dismiss()
    }

    btnCancel.setOnClickListener {
        noAction()
        dialog.dismiss()
    }

    dialog.show()
    dialog.window?.setLayout(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}

fun showCustomDialogwithAuth(
    context: Context,
    title: String,
    subtitle: String,
    confirmText: String = "Yes",
    cancelText: String = "Cancel",
    authbtntext:String = "Logout",
    yesAction: () -> Unit,
    authAction:() ->Unit,
    noAction: () -> Unit = {}
) {
    val dialog = Dialog(context)
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
    dialog.setContentView(R.layout.cutomdialogwithauthbtn)
    dialog.setCancelable(false)

    val tvTitle = dialog.findViewById<TextView>(R.id.tvDialogTitle)
    val tvSubtitle = dialog.findViewById<TextView>(R.id.tvDialogSubtitle)
    val btnConfirm = dialog.findViewById<Button>(R.id.btnConfirm)
    val btnCancel = dialog.findViewById<Button>(R.id.btnCancel)
    val btnauth = dialog.findViewById<Button>(R.id.btnAuthConfitm)

    tvTitle.text = title
    tvSubtitle.text = subtitle
    btnConfirm.text = confirmText
    btnCancel.text = cancelText
    btnauth.text = authbtntext

    btnConfirm.setOnClickListener {
        yesAction()
        dialog.dismiss()
    }

    btnauth.setOnClickListener {
        authAction()
        dialog.dismiss()
    }

    btnCancel.setOnClickListener {
        noAction()
        dialog.dismiss()
    }

    dialog.show()
    dialog.window?.setLayout(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}



fun convertNumberToWords(number: Long): String {
    val units = arrayOf(
        "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
        "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
    )
    val tens = arrayOf(
        "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
    )

    if (number < 20) {
        return units[number.toInt()]
    } else if (number < 100) {
        return tens[(number / 10).toInt()] + if (number % 10 != 0L) " " + units[(number % 10).toInt()] else ""
    } else if (number < 1000) {
        return units[(number / 100).toInt()] + " hundred" + if (number % 100 != 0L) " and " + convertNumberToWords(number % 100) else ""
    } else if (number < 1_00_000) { // Less than 1 lakh
        return convertNumberToWords(number / 1000) + " thousand" + if (number % 1000 != 0L) ", " + convertNumberToWords(number % 1000) else ""
    } else if (number < 1_00_00_000) { // Less than 1 crore
        return convertNumberToWords(number / 1_00_000) + " lakh" + if (number % 1_00_000 != 0L) ", " + convertNumberToWords(number % 1_00_000) else ""
    } else if (number < 1_00_00_00_000) { // Less than 1 hundred crore
        return convertNumberToWords(number / 1_00_00_000) + " crore" + if (number % 1_00_00_000 != 0L) ", " + convertNumberToWords(number % 1_00_00_000) else ""
    }

    return "Number too large"
}

enum class InputType {
    TEXT,
    PHONE,
    EMAIL,
    PASSWORD,
    EMAIL_PASSWORD,
    NID,
    NUMBER_AMOUNT
}