package com.devshakil.mgi.utils


import android.annotation.SuppressLint
import android.app.Service
import android.content.Context
import android.content.res.ColorStateList
import android.content.res.TypedArray
import android.net.ConnectivityManager
import android.view.View
import android.view.animation.Animation
import android.view.animation.Transformation
import android.widget.LinearLayout
import androidx.annotation.StyleableRes
import androidx.appcompat.content.res.AppCompatResources
import androidx.lifecycle.MutableLiveData
import com.devshakil.mgi.network.DataResource
import com.devshakil.mgi.network.safeApiCall
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object Utils {

    fun contains(str: String?, str2: String?): Boolean {
        if (str == null || str2 == null) {
            return false
        }
        if (!str2.contains("|")) {
            return str.lowercase(Locale.getDefault()).contains(str2.lowercase(Locale.getDefault()))
        }
        for (str3 in str2.split("\\|".toRegex()).toTypedArray()) {
            if (str.lowercase(Locale.getDefault())
                    .contains(str3.lowercase(Locale.getDefault()))
            ) {
                return true
            }
        }
        return false
    }

    /**
     * Generic method to fetch data from repository
     */
    fun CoroutineScope.callRepo(
        dispatcher: CoroutineDispatcher,
        liveData: MutableLiveData<DataResource<*>>,
        repoMethod: suspend () -> DataResource<*>?
    ) {
        liveData.postValue(DataResource.loading(null))
        launch(dispatcher) {
            liveData.postValue(repoMethod.invoke())
        }
    }

    /**
     * Generic method to call api within Coroutine Scope
     */
    fun <T> CoroutineScope.callApi(
        dispatcher: CoroutineDispatcher,
        liveData: MutableLiveData<DataResource<*>>,
        api: suspend () -> T
    ) {
        liveData.postValue(DataResource.loading(null))
        launch(dispatcher) {
            liveData.postValue(safeApiCall(dispatcher, api))
        }
    }

//    fun getNavOptions(): NavOptions {
//        return NavOptions.Builder()
//            .setEnterAnim(R.anim.slide_in_left)
//            .setExitAnim(R.anim.slide_out_right)
//            .setPopEnterAnim(R.anim.slide_in_left)
//            .setPopExitAnim(R.anim.slide_out_right)
//            .build()
//    }

    fun getColorStateList(
        context: Context, attributes: TypedArray, @StyleableRes index: Int
    ): ColorStateList? {
        if (attributes.hasValue(index)) {
            val resourceId = attributes.getResourceId(index, 0)
            if (resourceId != 0) {
                val value = AppCompatResources.getColorStateList(context, resourceId)
                if (value != null) {
                    return value
                }
            }
        }

        return attributes.getColorStateList(index)
    }

    //Kotlin
    fun expand(v: View) {
        val measureSpecParams = View.MeasureSpec.getSize(View.MeasureSpec.UNSPECIFIED)
        v.measure(measureSpecParams, measureSpecParams)
        val targetHeight: Int = v.measuredHeight

        v.layoutParams.height = 0
        v.visibility = View.VISIBLE

        val a: Animation = object : Animation() {
            override fun applyTransformation(interpolatedTime: Float, t: Transformation?) {
                v.layoutParams.height = if (interpolatedTime == 1f)
                    LinearLayout.LayoutParams.WRAP_CONTENT
                else
                    (targetHeight * interpolatedTime).toInt()
                v.requestLayout()

            }

            override fun willChangeBounds(): Boolean {
                return false
            }
        }

        a.duration = 1
        v.startAnimation(a)
    }

    fun collapse(v: View) {
        val initialHeight: Int = v.measuredHeight
        val a: Animation = object : Animation() {
            override fun applyTransformation(interpolatedTime: Float, t: Transformation?) {
                if (interpolatedTime == 1f) {
                    v.visibility = View.VISIBLE
                } else {
                    //v.layoutParams.height = initialHeight - (initialHeight * interpolatedTime).toInt()
                    v.layoutParams.height = (initialHeight * interpolatedTime).toInt()
                    v.requestLayout()
                }
            }

            override fun willChangeBounds(): Boolean {
                return false
            }
        }

        a.duration = 800
        v.startAnimation(a)
    }

    fun String.toUiDate(
        input: String = DateFormat.GIVEN_DATE_TIME_ZONE.value,
        output: String = DateFormat.REQUIRED_DATE_DD_MM_YYYY.value
    ): String {
        val inputFormat = SimpleDateFormat(input, Locale("en"))
        val outputFormat = SimpleDateFormat(output, Locale("en"))
        var formattedDate = ""
        try {
            inputFormat.parse(this)
            val date = inputFormat.parse(this)
            formattedDate = date?.let { outputFormat.format(it) }.toString()
        } catch (e: Exception) {
            formattedDate = this
        } finally {
            return formattedDate
        }

    }

    enum class DateFormat(val value: String) {
        GIVEN_DATE_FORMAT("yyyy-MM-dd HH:mm:ss"),
        GIVEN_DATE_TIME_ZONE("yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'"),
        GIVEN_DATE_TIME_ZONE1("yyyy-MM-dd'T'HH:mm:ss.SSSSSSSXXX"),
        GIVEN_DATE_TIME_ZONE2("yyyy-MM-dd'T'HH:mm:ss'Z'"),
        GIVEN_DATE_TIME_ZONE3("yyyy-MM-dd'T'HH:mm:ss"),
        REQUIRED_DATE_DD_MM_YYYY("dd MMM, yyyy"),
        REQUIRED_DATE_DD_MM_YYYY2("M/d/yyyy"),
        REQUIRED_DATE_DD("dd"),
        REQUIRED_TIME_AM_PM("hh:mm a"),
        REQUIRED_DATE_MMM_DD("MMMM dd"),
        REQUIRED_DATE_MMM("MMM"),
        REQUIRED_DATE_DD_EEE("dd EEE"),
        REQUIRED_DATE_D_MMM_H_MM("d MMM, H:mm"),
        REQUIRED_TIME_HOUR_MIN("HH:mm:ss")
    }

    fun hasNetworkConnection(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Service.CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkInfo = connectivityManager.activeNetworkInfo
        return networkInfo != null && networkInfo.isConnected
    }

    @SuppressLint("SimpleDateFormat")
    fun getCurrentDateTime(input: String = DateFormat.REQUIRED_DATE_DD_MM_YYYY.value): String {
        val cal = Calendar.getInstance()
        val s = SimpleDateFormat(input, Locale("en"))
        return s.format(Date(cal.timeInMillis))
    }

    fun showMaterialSuccessDialog(context: Context) {
        val dialog = MaterialAlertDialogBuilder(context)
            .setTitle("Successfully Created")
            .setMessage("Your item has been created successfully.")
            .setPositiveButton("OK") { dialogInterface, _ ->
                dialogInterface.dismiss()
            }
            .setCancelable(false)
            .create()

        dialog.show()

    }


//    fun userActionSuccessPb(context: Context, content: String): SweetAlertDialog {
//        val pDialog = SweetAlertDialog(context, SweetAlertDialog.SUCCESS_TYPE)
//        pDialog.titleText = " সফল !"
//        pDialog.contentText = content
//        pDialog.show()
//        pDialog.setCancelable(false)
//        return pDialog
//    }
}