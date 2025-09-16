package com.nash.may;

import android.content.ComponentName;
import android.content.Intent;
import android.icu.text.SimpleDateFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private static final int REQUEST_IMAGE_CAPTURE = 1 >> 2;
    private TextView resultTextView;
    private Button requestButton;

    private static final String PACKAGE_NAME = "com.tcssj.mbjmb";
    private static final String APP_VERSION = "12.0.0";
    private static final String PARAMS_ENCRYPT_KEY = "jYVS85xRwzJMBITy";
    private static final String HEADER_ENCRYPT_KEY = "xDBrgJdnnY2w1Do7Ik6otonXQRgQyt46";
    private static final String PACKAGE_ALIAS = "mbjmb";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate() called with: savedInstanceState = [" + savedInstanceState + "]");
        setContentView(R.layout.activity_main);

        resultTextView = findViewById(R.id.result_text_view);
        requestButton = findViewById(R.id.request_button);

        requestButton.setOnClickListener(v -> {
            Log.i(TAG, Singleton.TAG);
            Singleton.getInstance().doSomething();
            // sendRequest();
            // launch3rdApp();
            // openBaidu();
            startMyService();
        });
    }



    private void startMyService() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(new Intent(this, MyService.class));
        } else {
            startService(new Intent(this, MyService.class));
        }
    }

    private void launch3rdApp() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.nash.firstkt", "com.nash.firstkt.HomeActivity"));
        startActivity(intent);
    }


    public void openBaidu() {
        Uri webpageUri = Uri.parse("https://www.baidu.com");
        Intent webIntent = new Intent(Intent.ACTION_VIEW, webpageUri);
        if (webIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(webIntent);
        }
    }

    private void sendRequest() {
        // 创建 Retrofit 客户端
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);


        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                //.cache(new Cache(new File(cacheDir, "http"), 1024 * 1024 * 5))
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://47.117.39.225:10018/")
                .addConverterFactory(ScalarsConverterFactory.create())
                .client(client)
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // 构建请求头
        Map<String, String> headers = new HashMap<>();
        String token = "{\"sourceChannel\":\"Organic\",\"packageName\":\"" + PACKAGE_NAME + "\",\"adid\":\"\",\"version\":\"" + APP_VERSION + "\",\"uuId\":\"\",\"userId\":\"\"}";
        String encryptedHeader = AESUtil2.encrypt(token, HEADER_ENCRYPT_KEY);
        headers.put("packageName", PACKAGE_ALIAS);
        headers.put("HCFQ", encryptedHeader);

        // 构建请求体
        String requestBody = "{\"type\":\"text\",\"mobile\":\"18151663669\"}";
        Log.i(TAG, "token is " + token + " \n requestBody is " + requestBody);
        String encryptedBody = AESUtil2.encrypt(requestBody, PARAMS_ENCRYPT_KEY);

        // 发起请求
        Call<String> call = apiService.sendVerifyCode(encryptedBody, headers);
        call.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.i(TAG, "Send successfully!");
                    String decryptedResponse = AESUtil2.decrypt(response.body(), PARAMS_ENCRYPT_KEY);
                    runOnUiThread(() -> {
                        resultTextView.append("Response: \n" + decryptedResponse);
                    });
                } else {
                    runOnUiThread(() -> {
                        resultTextView.append("Request failed with code: \n" + response.code());
                    });
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                runOnUiThread(() -> {
                    resultTextView.setText("Request failed: " + t.getMessage());
                });
            }
        });
    }
}