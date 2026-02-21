package org.delcom.pam_2026_p3_ifs23055_dongenganak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.delcom.pam_2026_p3_ifs23055_dongenganak.ui.UIApp
import org.delcom.pam_2026_p3_ifs23055_dongenganak.ui.theme.DongengTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DongengTheme {
                UIApp()
            }
        }
    }
}
