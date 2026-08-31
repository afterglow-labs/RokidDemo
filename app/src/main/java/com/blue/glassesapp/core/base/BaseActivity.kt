package com.blue.glassesapp.core.base

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.databinding.DataBindingUtil
import androidx.viewbinding.ViewBinding
import com.blankj.utilcode.util.NetworkUtils
import com.bumptech.glide.Glide
import kotlin.apply
import kotlin.let

/**
 * @Description TODO
 *
 *
 * @Author liux
 * @Date 2022/11/11 15:27
 * @Version 1.0
 */
open abstract class BaseActivity<T : ViewBinding>(val contentLayoutId: Int) :
    AppCompatActivity(contentLayoutId) {
    lateinit var binding: T
    var isFirstOpen = true
    lateinit var mContext: Context
    open var needFullScreen = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (needFullScreen) {
            setFullScreen()
        }
        mContext = getContext()
        binding = DataBindingUtil.setContentView(this, contentLayoutId)
        onCreate()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (needFullScreen) {
            setFullScreen()
        }
    }

    protected fun setFullScreen() {
        window.decorView.apply {
            // Hide both the navigation bar and the status bar.
            // SYSTEM_UI_FLAG_FULLSCREEN is only available on Android 4.1 and higher, but as
            // a general rule, you should design your app to hide the status bar whenever you
            // hide the navigation bar.
            systemUiVisibility =
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_FULLSCREEN
        }
        //Fill the full screen so activity drawing includes the status bar area.
        //This prevents layout distortion even with BEHAVIOR_SHOW_BARS_BY_SWIPE or BEHAVIOR_SHOW_BARS_BY_TOUCH.
        //The activity draw area will not be distorted when status bars appear.
        //This is also required for full-screen display on notch screens.
        WindowCompat.setDecorFitsSystemWindows(window, false)
        //Hide the status bar/navigation bar and configure interaction.
        WindowInsetsControllerCompat(window, window.decorView).let {
            //Hide status and navigation bars
            //Use WindowInsetsCompat.Type.systemBars() to hide both system bars.
            //Use WindowInsetsCompat.Type.statusBars() to hide only the status bar.
            //Use WindowInsetsCompat.Type.navigationBars() to hide only the navigation bar.
            it.hide(WindowInsetsCompat.Type.systemBars())
            //Interaction behavior
            //With BEHAVIOR_SHOW_BARS_BY_SWIPE, pulling down the status bar may distort the activity layout.
            //No obvious difference from BEHAVIOR_SHOW_BARS_BY_SWIPE was observed for BEHAVIOR_SHOW_BARS_BY_TOUCH.
            //With BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE, swipe interactions can temporarily show the status and navigation bars.
            it.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        // Configure the behavior of the hidden system bars.
        windowInsetsController.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        var lastInsets: WindowInsetsCompat? = null
        // Set a listener to resize views when system window insets change.
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { view, windowInsets ->
            // You can hide the caption bar even when the other system bars are visible.
            // To account for this, explicitly check the visibility of navigationBars()
            // and statusBars() rather than checking the visibility of systemBars().
            if (windowInsets.isVisible(WindowInsetsCompat.Type.navigationBars()) || windowInsets.isVisible(
                    WindowInsetsCompat.Type.statusBars()
                )
            ) {
                windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
            } else {
                // Show both the status bar and the navigation bar.
                windowInsetsController.show(WindowInsetsCompat.Type.systemBars())
            }
            ViewCompat.onApplyWindowInsets(view, windowInsets)
        }
    }

    protected abstract fun onCreate()

    fun getContext(): Context {
        return this
    }

    override fun onBackPressed() {
        if (canBack()) {
            super.onBackPressed()
        }
    }

    override fun onResume() {
        Glide.with(this).resumeRequests()
        super.onResume()
    }

    override fun onStart() {
        Glide.with(this).resumeRequests()
        super.onStart()

    }

    override fun onPause() {
        super.onPause()
        Glide.with(this).pauseRequests()
    }

    override fun onDestroy() {
        super.onDestroy()
        Glide.get(this).clearMemory()
    }


    /**
     * Whether back navigation is allowed
     * Used for exit confirmation checks
     */
    open fun canBack(): Boolean {
        return true
    }

    /**
     * Open page
     */
    open fun openPage(cls: Class<*>, flag: Int? = null) {
        startActivity(
            Intent(
                this, cls
            ).apply {
                flag?.let {
                    flags = flag
                }
            })
    }

}