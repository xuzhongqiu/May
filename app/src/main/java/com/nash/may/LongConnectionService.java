//package com.nash.may;
//
//import android.app.Service;
//import android.content.Intent;
//import android.os.IBinder;
//
//public class LongConnectionService extends Service {
//    private TCPClient tcpClient;
//
//    @Override
//    public IBinder onBind(Intent intent) {
//        return null;
//    }
//
//    @Override
//    public void onCreate() {
//        super.onCreate();
//        tcpClient = new TCPClient();
//        tcpClient.start();
//    }
//
//    @Override
//    public void onDestroy() {
//        super.onDestroy();
//        if (tcpClient != null) {
//            tcpClient.interrupt();
//        }
//    }
//}