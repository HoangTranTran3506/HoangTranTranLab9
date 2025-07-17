// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import androidx.appcompat.app.ActionBarDrawerToggle;


public class TranActivity9 extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private SharedPreferences sharedPreferences;
    private String PREFS_NAME;
    private String KEY_THEME;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        PREFS_NAME = getString(R.string.theme_prefs);
        KEY_THEME = getString(R.string.dark_mode);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean isDarkMode = sharedPreferences.getBoolean(KEY_THEME, false);
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.hoa_view);
        Toolbar toolbar = findViewById(R.id.hoa_toolbar);

        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.hoa_home) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new Ho1angFragment()).commit();
            } else if (itemId == R.id.hoa_settings) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new Tr2anFragment()).commit();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new Ho1angFragment()).commit();
            navigationView.setCheckedItem(R.id.hoa_home);
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.toolbar_menu, menu);

        MenuItem menuToggleMode = menu.findItem(R.id.hoa_menu_toggle_mode);
        MenuItem menuSearch = menu.findItem(R.id.hoa_menu_search);

        if (menuToggleMode != null) {
            SpannableString s = new SpannableString(menuToggleMode.getTitle());
            s.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.red)),
                    0, s.length(), 0);
            s.setSpan(new StyleSpan(android.graphics.Typeface.BOLD), 0, s.length(), 0);
            menuToggleMode.setTitle(s);
            if (menuToggleMode.getIcon() != null) {
                menuToggleMode.getIcon().setTint(ContextCompat.getColor(this, R.color.red));
            }
        }
        if (menuSearch != null) {
            SpannableString s = new SpannableString(menuSearch.getTitle());
            s.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.red)),
                    0, s.length(), 0);
            s.setSpan(new StyleSpan(android.graphics.Typeface.BOLD), 0, s.length(), 0);
            menuSearch.setTitle(s);
            if (menuSearch.getIcon() != null) {
                menuSearch.getIcon().setTint(ContextCompat.getColor(this, R.color.red));
            }
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.hoa_menu_toggle_mode) {
            toggleDarkMode();
            return true;
        } else if (id == R.id.hoa_menu_search) {
            showSearchDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void toggleDarkMode() {
        Ho1angFragment ho1angFragment = (Ho1angFragment) getSupportFragmentManager().findFragmentByTag(getString(R.string.ho1angfragmenttag));
        if (ho1angFragment != null) {
            ho1angFragment.saveData();
        }

        boolean isDarkMode = sharedPreferences.getBoolean(KEY_THEME, false);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            editor.putBoolean(KEY_THEME, false);
            Toast.makeText(this, getString(R.string.switched_to_light_mode), Toast.LENGTH_SHORT).show();
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            editor.putBoolean(KEY_THEME, true);
            Toast.makeText(this, getString(R.string.switched_to_dark_mode), Toast.LENGTH_SHORT).show();
        }

        editor.apply();
        recreate();
    }
    private void showSearchDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 30, 40, 30);

        final EditText input = new EditText(this);
        input.setHint(getString(R.string.enter_search_phrase));
        builder.setView(input);

        LinearLayout buttonContainer = new LinearLayout(this);
        buttonContainer.setOrientation(LinearLayout.HORIZONTAL);
        buttonContainer.setGravity(Gravity.START); // Aligns the button to the left

        Button searchButton = new Button(this);
        searchButton.setText(R.string.SEARCH);
        searchButton.setTextColor(Color.WHITE);
        searchButton.setBackgroundColor(Color.parseColor(getString(R.string.light_purple))); // Light purple
        searchButton.setPadding(40, 20, 40, 20);

        GradientDrawable buttonBackground = new GradientDrawable();
        buttonBackground.setColor(Color.parseColor(getString(R.string.blue)));
        buttonBackground.setCornerRadius(20); // Rounded corners
        searchButton.setBackground(buttonBackground);

        searchButton.setOnClickListener(v -> {
            String searchQuery = input.getText().toString().trim();
            if (!searchQuery.isEmpty()) {
                launchGoogleSearch(searchQuery);
            } else {
                Toast.makeText(this, getString(R.string.search_query_cannot_be_empty), Toast.LENGTH_SHORT).show();
            }
        });

        buttonContainer.addView(searchButton);
        layout.addView(input);
        layout.addView(buttonContainer);
        builder.setView(layout);
        builder.show();
    }

    private void launchGoogleSearch(String query) {
        String url = getString(R.string.link) + Uri.encode(query);
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}