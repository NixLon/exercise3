package com.mobdeve.yourname.exercise3lifecyclesp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    // Data for the application
    private lateinit var data: ArrayList<PostModel>

    // RecyclerView components
    private lateinit var recyclerView: RecyclerView
    private lateinit var myAdapter: MyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize the data, recyclerView and adapter
        this.data = DataHelper.initializeData()
        this.recyclerView = findViewById(R.id.recyclerView)
        this.myAdapter = MyAdapter(this.data)

        // Sets the adapter of the recycler view. The layout manager and the adapter's
        // view-type / hide-like settings are (re)applied in onStart, since those come
        // from SharedPreferences and may have changed while the user was in Settings.
        this.recyclerView.adapter = this.myAdapter
    }

    /*
     * Reading of the saved settings is done in onStart so that when the user returns from
     * the SettingsActivity (which calls onStart again), the feed reflects the latest choices.
     * This follows the Activity lifecycle guidance: read persisted preferences in onStart.
     * */
    override fun onStart() {
        super.onStart()
        applySettings()
    }

    /*
     * Pull the saved view type and hide-like flag from SharedPreferences, then apply them
     * to the RecyclerView's layout manager and the adapter.
     * */
    private fun applySettings() {
        val sp = getSharedPreferences(SettingsPrefs.SP_FILE_NAME, Context.MODE_PRIVATE)
        val viewType = sp.getInt(SettingsPrefs.VIEW_TYPE_KEY, SettingsPrefs.DEFAULT_VIEW_TYPE)
        val hideLikeButtons = sp.getBoolean(SettingsPrefs.HIDE_LIKE_KEY, SettingsPrefs.DEFAULT_HIDE_LIKE)

        // Apply the layout manager (linear feed vs 2-column grid)
        this.recyclerView.layoutManager = getLayoutManager(viewType)

        // Push the settings into the adapter and rebuild the item views
        this.myAdapter.setViewType(viewType)
        this.myAdapter.setHideLikeBtn(hideLikeButtons)
        this.myAdapter.notifyDataSetChanged()
    }

    /*
     * Just a method to return a specific LayoutManager based on the ViewType provided.
     * */
    private fun getLayoutManager(value: Int): RecyclerView.LayoutManager {
        if (value == LayoutType.LINEAR_VIEW_TYPE.ordinal)
            return LinearLayoutManager(this)
        else
            return GridLayoutManager(this, 2)
    }

    /*
    * Responsible for inflating the options menu on the upper right corner of the screen.
    * */
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    /*
     * A little overkill tbh, but this method is responsible for handling the selection of items
     * in the options menu. There's only one item anyway -- Settings, which leads the user to the
     * Settings activity.
     * */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                val i = Intent(this@MainActivity, SettingsActivity::class.java)
                startActivity(i)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
