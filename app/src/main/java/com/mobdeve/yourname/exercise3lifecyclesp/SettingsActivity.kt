package com.mobdeve.yourname.exercise3lifecyclesp

import android.content.Context
import android.os.Bundle
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    // Views for the switches
    private lateinit var linearViewSwitch: Switch
    private lateinit var hideLikeSwitch: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Instantiation of the Switch views
        this.linearViewSwitch = findViewById(R.id.viewSwitch)
        this.hideLikeSwitch = findViewById(R.id.hideLikeSwitch)
    }

    /*
     * Reading of the saved settings is done in onStart. We pull the persisted values from
     * SharedPreferences and set the switch states so the UI matches what is currently saved.
     * */
    override fun onStart() {
        super.onStart()
        val sp = getSharedPreferences(SettingsPrefs.SP_FILE_NAME, Context.MODE_PRIVATE)
        val viewType = sp.getInt(SettingsPrefs.VIEW_TYPE_KEY, SettingsPrefs.DEFAULT_VIEW_TYPE)
        val hideLike = sp.getBoolean(SettingsPrefs.HIDE_LIKE_KEY, SettingsPrefs.DEFAULT_HIDE_LIKE)

        // viewSwitch checked == Linear view; unchecked == Grid view
        this.linearViewSwitch.isChecked = returnBoolean(viewType)
        this.hideLikeSwitch.isChecked = hideLike
    }

    /*
     * Writing of the settings is done in onPause, following the Activity lifecycle guidance
     * (persist changes as the activity loses focus). This way, when the user navigates back to
     * MainActivity, the new values are already committed and MainActivity's onStart can read them.
     * */
    override fun onPause() {
        super.onPause()
        val sp = getSharedPreferences(SettingsPrefs.SP_FILE_NAME, Context.MODE_PRIVATE)
        val editor = sp.edit()
        editor.putInt(SettingsPrefs.VIEW_TYPE_KEY, returnInt(this.linearViewSwitch.isChecked))
        editor.putBoolean(SettingsPrefs.HIDE_LIKE_KEY, this.hideLikeSwitch.isChecked)
        editor.apply()
    }

    /*
     * Method to map an integer to the appropriate boolean value based on the given LayoutType.
     * (Linear -> switch checked/true, Grid -> switch unchecked/false.)
     * */
    private fun returnBoolean(value: Int): Boolean {
        if (value == LayoutType.LINEAR_VIEW_TYPE.ordinal)
            return true
        else
            return false
    }

    /*
     * Method to map a boolean value (representing whether the linearViewSwitch is checked or not)
     * to appropriate LayoutType in ordinal representation.
     * */
    private fun returnInt(value: Boolean): Int {
        if (value == true)
            return LayoutType.LINEAR_VIEW_TYPE.ordinal
        else
            return LayoutType.GRID_VIEW_TYPE.ordinal
    }
}
