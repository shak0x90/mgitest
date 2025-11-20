package com.devshakil.mgi.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.util.Log
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import cn.pedant.SweetAlert.SweetAlertDialog
import com.devshakil.mgi.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar


object Apputils {
    private const val TAG = "AppUtils"

    private var pDialog: SweetAlertDialog? = null
    private var pmDialog: SweetAlertDialog? = null
    private var networkDialog: SweetAlertDialog? = null
    private var ncPDialog: SweetAlertDialog? = null

    fun showProgress(context: Context) {
        pDialog = SweetAlertDialog(context, SweetAlertDialog.PROGRESS_TYPE).apply {
            progressHelper.setBarColor(Color.parseColor("#D5191E"))
            titleText = "Loading ..."
            setCancelable(true)
            show()
        }
    }

    fun hideProgress() {
        pDialog?.dismissWithAnimation() ?: Log.d(TAG, "hideNetworkProgress: Nothing to dismiss!")
    }

    fun showMessageProgress(context: Context, msg: String) {
        pmDialog = SweetAlertDialog(context, SweetAlertDialog.PROGRESS_TYPE).apply {
            progressHelper.setBarColor(Color.parseColor("#D5191E"))
            titleText = msg
            setCancelable(true)
            show()
        }
    }

    fun hideMessageProgress() {
        pmDialog?.dismissWithAnimation() ?: Log.d(TAG, "hideNetworkProgress: Nothing to dismiss!")
    }

    fun showNCProgress(context: Context) {
        ncPDialog = SweetAlertDialog(context, SweetAlertDialog.PROGRESS_TYPE).apply {
            progressHelper.setBarColor(Color.parseColor("#D5191E"))
            titleText = "Loading ..."
            setCancelable(false)
            show()
        }
    }

    fun hideNCProgress() {
        ncPDialog?.dismissWithAnimation() ?: Log.d(TAG, "hideNetworkProgress: Nothing to dismiss!")
    }

    fun hideNetworkProgress() {
        networkDialog?.dismissWithAnimation() ?: Log.d(TAG, "hideNetworkProgress: Nothing to dismiss!")
    }

    fun showErrorProgressBar(context: Context, title: String, content: String, icon: Drawable) {
        pDialog = SweetAlertDialog(context, SweetAlertDialog.CUSTOM_IMAGE_TYPE).apply {
            this.titleText = title
            this.contentText = content
           // setCustomImage(icon)
            //setConfirmButtonBackgroundColor(Color.parseColor("#E21F26"))
            show()
            setCancelable(false)
        }
    }

    fun userAttentionPb(context: Context, content: String) {
        pDialog = SweetAlertDialog(context, SweetAlertDialog.WARNING_TYPE).apply {
            titleText = "নির্দেশনা !"
            this.contentText = content
           // setConfirmButtonBackgroundColor(Color.parseColor("#E21F26"))
            show()
            setCancelable(false)
        }
    }

    fun userActionSuccessPb(context: Context, content: String): SweetAlertDialog {
        pDialog = SweetAlertDialog(context, SweetAlertDialog.SUCCESS_TYPE).apply {
            titleText = "Success !"
            this.contentText = content
            show()
            setCancelable(false)
        }
        return pDialog!!
    }

    fun userActionSuccessPbWithNavigation(context: Context, content: String, targetActivity: Class<*>): SweetAlertDialog {
        val pDialog = SweetAlertDialog(context, SweetAlertDialog.SUCCESS_TYPE).apply {
            titleText = "Success !"
            this.contentText = content
            show()
            setCancelable(false)
        }

        pDialog.setOnDismissListener {
            val intent = Intent(context, targetActivity)
            context.startActivity(intent)
            (context as Activity).finish() // Optional: Finish current activity if desired
        }

        return pDialog
    }
    fun showConfirmationDialog(
        context: Context,
        title: String,
        message: String,
        negativeButtonText: String ="না",
        positiveButtonText: String =  "হ্যাঁ",
        onConfirm: () -> Unit,
        onCancel: () -> Unit
    ) {
        val builder = MaterialAlertDialogBuilder(context)

        // Create a custom TextView for the title
        val customTitle = TextView(context)
        customTitle.text = title
        customTitle.textSize = 20f
        customTitle.setTextColor(Color.BLACK)
        customTitle.gravity = Gravity.CENTER // Align the title in the center
        customTitle.setPadding(20, 20, 20, 20) // Add padding to make it look good

        builder.setCustomTitle(customTitle)
            .setMessage(message)
            .setPositiveButton(positiveButtonText) { dialog, _ ->
                onConfirm()
                dialog.dismiss()
            }
            .setNegativeButton(negativeButtonText) { dialog, _ ->
                onCancel()
                dialog.dismiss()
            }

        val alertDialog: AlertDialog = builder.create()

        // Show the dialog first to access the buttons
        alertDialog.show()

        // Access the positive button and set it to green
        val positiveButton: Button = alertDialog.getButton(AlertDialog.BUTTON_NEGATIVE)
        val negativeButton: Button = alertDialog.getButton(AlertDialog.BUTTON_POSITIVE)
        positiveButton.setTextColor(Color.parseColor("#4CAF50")) // Set the color to green
        negativeButton.setTextColor(Color.parseColor("#ebecfe")) // Set the color to red

        // Optionally, for older Android versions (before Material Design), align buttons
    }
    fun userActionConfirm(
        context: Context,
        content: String,
        onConfirmAction: (() -> Unit)? = null,
        onCancelAction: (() -> Unit)? = null
    ): SweetAlertDialog {
        return SweetAlertDialog(context, SweetAlertDialog.WARNING_TYPE).apply {
            titleText = "আপনি কি নিশ্চিত?"
            this.contentText = content
            setConfirmText("Yes")
            setCancelText("Na")

            setConfirmClickListener { sDialog ->
                sDialog.dismissWithAnimation()
                onConfirmAction?.invoke()
            }

            setCancelClickListener { sDialog ->
                sDialog.dismissWithAnimation()
                onCancelAction?.invoke()
            }

            show()
            setCancelable(true)
        }
    }

    fun userActionErrorPb(context: Context, content: String): SweetAlertDialog {
        pDialog = SweetAlertDialog(context, SweetAlertDialog.ERROR_TYPE).apply {
            titleText = "Failed !"
            this.contentText = content
            show()
        }
        return pDialog!!
    }

    fun warningDialog(context: Context, content: String): SweetAlertDialog {
        pDialog = SweetAlertDialog(context, SweetAlertDialog.WARNING_TYPE).apply {
            titleText = "নির্দেশনা !"
            this.contentText = content
            show()
            setCancelable(false)
        }
        return pDialog!!
    }

    fun networkConnectionPb(context: Context) {
        networkDialog = SweetAlertDialog(context, SweetAlertDialog.CUSTOM_IMAGE_TYPE).apply {
            setCancelable(false)
            titleText = "চালিয়ে যেতে"
            contentText = "মোবাইল ডেটা বা ওয়াই-ফাই চালু করুন"
            setCustomImage(R.drawable.ic_no_connection)
            //setConfirmButtonBackgroundColor(Color.parseColor("#E21F26"))
            show()
        }
    }

    fun showSnackBar(context: Context, view: View, text: String, colorId: Int) {
        Snackbar.make(view, text, Snackbar.LENGTH_LONG).apply {                   ///view.setBackgroundColor(ContextCompat.getColor(context, colorId))

            show()
        }
    }
}