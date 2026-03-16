package cn.cnxfs.xhslogintest;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.hi.login.hiEnter.HiLoginBuilder;
import com.hi.login.hiEnter.HiLoginUtils;
import com.hi.login.hiEnter.IHiLoginCallback;

import cn.cnxfs.xhslogintest.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        binding.fab.setOnClickListener(view -> {
            HiLoginBuilder builder = new HiLoginBuilder()
                    .setActivity(MainActivity.this)
                    .setClientId("app7540695c7562869e33f6e6c596678e55")
                    .setScope("contact:account:read")
                    .setState("123")
                    .setCodeChallenge("challenge")
                    .setSource("libai");

            HiLoginUtils.Companion.getINSTANCE().startHiAuthLogin(builder, new IHiLoginCallback() {
                @Override
                public void onSuccess(String code) {
                    String displayText = "Login success, code: " + code;
                    Log.w("MainActivity123", displayText);
                    showResultAndCopyCode(displayText, code);
                }

                @Override
                public void onError(String errorCode, String errorMessage) {
                    String displayText = "Login failed, code: " + errorCode + ", errorMessage: " + errorMessage;
                    Log.e("MainActivity123", displayText);
                    showResultAndCopyCode(displayText, errorCode);
                }

                @Override
                public void onCancel() {
                    String cancelText = "Login canceled";
                    Log.w("MainActivity123", cancelText);
                    Toast.makeText(MainActivity.this, cancelText, Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void showResultAndCopyCode(String displayText, String code) {
        runOnUiThread(() -> {
            Toast.makeText(MainActivity.this, displayText, Toast.LENGTH_SHORT).show();

            TextView resultTextView = findViewById(R.id.textview_first);
            if (resultTextView != null) {
                resultTextView.setText(displayText);
            }

            ClipboardManager clipboardManager =
                    (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboardManager != null) {
                String safeCode = code == null ? "" : code;
                ClipData clipData = ClipData.newPlainText("xhs_login_code", safeCode);
                clipboardManager.setPrimaryClip(clipData);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}

