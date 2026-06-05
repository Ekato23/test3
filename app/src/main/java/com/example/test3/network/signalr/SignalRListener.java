package com.example.test3.network.signalr;

public interface SignalRListener {
    void onConnected();
    void onMessageReceived(String message);
    void onConnectionError(String error);
    void onConnectionClosed(Exception exception);
    void onReconnecting();
    void onSendError(String error);
}