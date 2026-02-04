package cn.cnxfs.xhslogintest;

import android.os.Bundle;

import com.hi.login.hiEnter.HiLoginBuilder;
import com.hi.login.hiEnter.HiLoginUtils;
import com.hi.login.hiEnter.IHiLoginCallback;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import cn.cnxfs.xhslogintest.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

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
            HiLoginBuilder builder = new HiLoginBuilder().setActivity(MainActivity.this).setClientId("app7540695c7562869e33f6e6c596678e55")
                    .setScope("contact:account:read").setState("123")
                    .setCodeChallenge("challenge").setSource("libai");

            // 调用 HiLoginUtils 启动认证流程
            HiLoginUtils.Companion.getINSTANCE().startHiAuthLogin(builder, new IHiLoginCallback() {
                @Override
                public void onSuccess(String code) {
                    // 登录成功，打印并显示 code
                    Log.w("MainActivity123", "登录成功，code：" + code);
                    Toast.makeText(MainActivity.this, "登录成功，code：" + code, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onError(String errorCode, String errorMessage) {
                    // 登录失败，打印并显示错误信息
                    Log.e("MainActivity123", "登录失败，errorCode:" + errorCode + " errorMessage:" + errorMessage);
                    Toast.makeText(MainActivity.this, "登录失败，errorCode: " + errorCode + ", errorMessage: " + errorMessage, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onCancel() {
                    // 登录取消，打印并显示取消信息
                    Log.w("MainActivity123", "登录取消");
                    Toast.makeText(MainActivity.this, "登录取消", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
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