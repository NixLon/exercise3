package com.mobdeve.yourname.exercise3lifecyclesp

/*
 *  Central place for the SharedPreferences file name and keys so the same
 *  strings are referenced everywhere (avoids typos, mirrors the DbReferences
 *  pattern from the SQLite discussion). Both MainActivity and SettingsActivity
 *  read/write through these constants.
 * */
object SettingsPrefs {
    const val SP_FILE_NAME = "settings_prefs"

    // Stores the ordinal of the selected LayoutType (LINEAR = 0, GRID = 1)
    const val VIEW_TYPE_KEY = "VIEW_TYPE_KEY"

    // Stores whether the like buttons should be hidden
    const val HIDE_LIKE_KEY = "HIDE_LIKE_KEY"

    // Defaults used when nothing has been saved yet
    val DEFAULT_VIEW_TYPE = LayoutType.LINEAR_VIEW_TYPE.ordinal
    const val DEFAULT_HIDE_LIKE = false
}
