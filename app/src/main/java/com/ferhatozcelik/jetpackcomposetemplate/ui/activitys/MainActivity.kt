package com.ferhatozcelik.jetpackcomposetemplate.ui.activitys

import android.content.Intent
import android.os.Bundle
import android.os.Process
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.ferhatozcelik.jetpackcomposetemplate.ui.home.LauncherScreen
import com.ferhatozcelik.jetpackcomposetemplate.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installCrashHandler()
        super.onCreate(savedInstanceState)

        try {
            enableEdgeToEdge()
        } catch (exception: Exception) {
            Log.w(TAG, "enableEdgeToEdge failed; using WindowCompat fallback", exception)
            try {
                WindowCompat.setDecorFitsSystemWindows(window, false)
            } catch (fallbackException: Exception) {
                Log.e(TAG, "Unable to configure edge-to-edge window layout", fallbackException)
            }
        }

        try {
            WindowInsetsControllerCompat(window, window.decorView).apply {
                hide(WindowInsetsCompat.Type.systemBars())
                systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        } catch (exception: Exception) {
            Log.e(TAG, "Unable to hide system bars", exception)
        }

        setContent {
            MyApplicationTheme(dynamicColor = false) { LauncherScreen() }
        }
    }

    private fun installCrashHandler() {
        synchronized(MainActivity::class.java) {
            if (crashHandlerInstalled) return

            val previousHandler = Thread.getDefaultUncaughtExceptionHandler()
            Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
                try {
                    val intent = Intent(applicationContext, CrashReportActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                        putExtra(CrashReportActivity.EXTRA_STACK_TRACE, Log.getStackTraceString(throwable))
                    }
                    applicationContext.startActivity(intent)
                } catch (handlerException: Exception) {
                    Log.e(TAG, "Unable to open crash report screen", handlerException)
                } finally {
                    if (previousHandler != null) {
                        previousHandler.uncaughtException(thread, throwable)
                    } else {
                        Process.killProcess(Process.myPid())
                    }
                }
            }
            crashHandlerInstalled = true
        }
    }

    private companion object {
        const val TAG = "GtaLauncher"

        @Volatile
        var crashHandlerInstalled = false
    }
}