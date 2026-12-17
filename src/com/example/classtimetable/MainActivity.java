package com.example.classtimetable.tester;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/** Offline WebView wrapper for the Class Timetable app. */
public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0xFF000000));
        web = new WebView(this);
        web.setBackgroundColor(0xFF000000);
        web.setOverScrollMode(View.OVER_SCROLL_NEVER);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setLoadWithOverviewMode(false);
        s.setTextZoom(100);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        s.setDisplayZoomControls(false);
        s.setUseWideViewPort(true);
        s.setAllowFileAccess(true);
        s.setAllowFileAccessFromFileURLs(false);
        s.setAllowUniversalAccessFromFileURLs(false);
        s.setGeolocationEnabled(false);
        s.setSavePassword(false);
        s.setSaveFormData(false);
        s.setAllowContentAccess(false);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setRenderPriority(WebSettings.RenderPriority.HIGH);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                return !url.startsWith("file:///android_asset/");
            }
        });
        web.addJavascriptInterface(new RemindersBridge(), "AndroidReminders");
        web.loadUrl("file:///android_asset/index.html");
    }

    /** JS bridge: schedule/cancel native reminder alarms that fire when the app is closed. */
    class RemindersBridge {
        @JavascriptInterface
        public void requestPermission() {
            try {
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        try {
                            if (Build.VERSION.SDK_INT >= 33
                                    && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                                    != PackageManager.PERMISSION_GRANTED) {
                                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 7);
                            }
                        } catch (Exception ignored) {}
                    }
                });
            } catch (Exception ignored) {}
        }

        @JavascriptInterface
        public void schedule(int id, String title, long atMs) {
            try {
                final MainActivity a = MainActivity.this;
                final int fid = id; final String ft = title; final long fat = atMs;
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        try {
                            if (Build.VERSION.SDK_INT >= 33
                                    && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                                    != PackageManager.PERMISSION_GRANTED) {
                                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 7);
                            }
                            BootReceiver.save(a, fid, ft, fat);
                            ReminderReceiver.schedule(a, fid, ft, fat);
                        } catch (Exception ignored) {}
                    }
                });
            } catch (Exception ignored) {}
        }

        @JavascriptInterface
        public void cancel(int id) {
            try {
                final MainActivity a = MainActivity.this; final int fid = id;
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        try { BootReceiver.remove(a, fid); ReminderReceiver.cancel(a, fid); }
                        catch (Exception ignored) {}
                    }
                });
            } catch (Exception ignored) {}
        }
    }

    @Override
    protected void onPause() {
        if (web != null) web.onPause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        if (web != null) web.onResume();
        super.onResume();
        if (web != null) web.loadUrl("javascript:render()");
    }
}
