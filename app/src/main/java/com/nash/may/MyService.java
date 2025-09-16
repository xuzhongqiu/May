package com.nash.may;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import android.util.LruCache;

import androidx.core.app.NotificationCompat;

import java.util.concurrent.locks.ReentrantLock;

public class MyService extends Service {
    private static final String CHANNEL_ID = "my_service_channel";
    private static final String TAG = "MyService";
    private static final int NOTIFICATION_ID = 1;
    private final IBinder mBinder = new MyBinder();
    ReentrantLock lock = new ReentrantLock();
    LruCache<String, Bitmap> mCache;


    @Override
    public void onCreate() {
        super.onCreate();
        mCache = new LruCache<String, Bitmap>(10);
        Log.d(TAG, "onCreate() called");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel("channel_id", "channel_name", NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            manager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "channel_id")
                .setSmallIcon(R.drawable.ic_launcher_background)
                .setContentTitle("Notification")
                .setContentText("冰橙时代的服务正在运行中...");

        // 设置通知的点击行为
        Intent intent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent,
                PendingIntent.FLAG_MUTABLE );
        builder.setContentIntent(pendingIntent);

        // 启动前台服务
        startForeground(1, builder.build());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand() startId = " + startId);
        // 在这里执行服务的逻辑
        return START_STICKY; // 如果系统杀死了服务，服务会在资源允许的情况下重新启动
    }

    @Override
    public IBinder onBind(Intent intent) {
        if (checkCallingOrSelfPermission("com.example.yourapp.permission.ACCESS_MY_SERVICE")
                != PackageManager.PERMISSION_GRANTED) {
            return null; // 没有权限，不提供绑定服务
        }
        return mBinder;
    }

    public class MyBinder extends Binder {
        final String url = "http://example.com/image.jpg";
        final Bitmap bitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.RGB_565);

        public void performAction() {
            // 执行操作，例如调用某些方法等
            int maxMem = (int) (Runtime.getRuntime().maxMemory() / 1024);
            int cacheSize = maxMem / 8;
            LruCache<String, Bitmap> memoryCache = new LruCache<String, Bitmap>(cacheSize) {
                @Override
                protected int sizeOf(String key, Bitmap bitmap) {
                    return bitmap.getByteCount() / 1024;
                }
            };

            memoryCache.put(url, bitmap);

            Bitmap bmp = memoryCache.get(url);

        }
    }
}