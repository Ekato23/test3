package com.example.test3.network.datas.common;

import android.Manifest;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

import androidx.annotation.RequiresPermission;

public class CheckInternet {

    public ConnectivityManager Manager;

    public CheckInternet(Context context) {
        Manager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    public boolean isWiFiConnection() {
        if(Manager == null) return false;
        NetworkInfo WiFiNetwork = Manager.getNetworkInfo(ConnectivityManager.TYPE_WIFI);
        return WiFiNetwork != null && WiFiNetwork.isConnected();
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    public boolean isMobileConnection() {
        if(Manager == null) return false;
        NetworkInfo MobileNetwork = Manager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);
        return MobileNetwork != null && MobileNetwork.isConnected();
    }
}
