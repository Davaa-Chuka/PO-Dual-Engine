package com.podualengine.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.FrameLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private WebView pocketView, analyzerView;
    private Button pocketTab, analyzerTab;
    private ValueCallback<Uri[]> fileCallback;
    private static final int FILE_CHOOSER = 701;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(8,13,24));
        getWindow().setNavigationBarColor(Color.rgb(8,13,24));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(8,13,24));

        TextView title = new TextView(this);
        title.setText("PO DUAL ENGINE ANALYZER");
        title.setTextColor(Color.WHITE);
        title.setTextSize(18);
        title.setPadding(16, 14, 16, 12);
        title.setBackgroundColor(Color.rgb(13,21,36));
        root.addView(title);

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        pocketTab = makeTab("① POCKET OPTION");
        analyzerTab = makeTab("② SIGNAL & ANALYSIS");
        tabs.addView(pocketTab, new LinearLayout.LayoutParams(0, dp(52), 1));
        tabs.addView(analyzerTab, new LinearLayout.LayoutParams(0, dp(52), 1));
        root.addView(tabs);

        FrameLayout frame = new FrameLayout(this);
        root.addView(frame, new LinearLayout.LayoutParams(-1, 0, 1));

        pocketView = makeWebView();
        analyzerView = makeWebView();
        frame.addView(pocketView, new FrameLayout.LayoutParams(-1, -1));
        frame.addView(analyzerView, new FrameLayout.LayoutParams(-1, -1));
        analyzerView.setVisibility(View.GONE);

        pocketView.loadUrl("https://pocketoption.com/en/");
        analyzerView.loadUrl("file:///android_asset/analyzer.html");

        pocketTab.setOnClickListener(v -> showPocket());
        analyzerTab.setOnClickListener(v -> showAnalyzer());
        setContentView(root);
        showPocket();
    }

    private Button makeTab(String text) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextSize(12);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackgroundColor(Color.rgb(31,49,77));
        return b;
    }

    private WebView makeWebView() {
        WebView w = new WebView(this);
        w.setBackgroundColor(Color.rgb(8,13,24));
        w.getSettings().setJavaScriptEnabled(true);
        w.getSettings().setDomStorageEnabled(true);
        w.getSettings().setDatabaseEnabled(true);
        w.getSettings().setSupportMultipleWindows(true);
        w.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        w.getSettings().setAllowFileAccess(true);
        w.getSettings().setAllowContentAccess(true);
        w.getSettings().setMediaPlaybackRequiresUserGesture(true);
        CookieManager cm = CookieManager.getInstance();
        cm.setAcceptCookie(true);
        cm.setAcceptThirdPartyCookies(w, true);

        w.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String u = request.getUrl().toString();
                return !(u.startsWith("https://") || u.startsWith("http://") || u.startsWith("file:///android_asset/"));
            }
        });
        w.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> callback, FileChooserParams params) {
                if (fileCallback != null) fileCallback.onReceiveValue(null);
                fileCallback = callback;
                Intent intent = params.createIntent();
                try { startActivityForResult(intent, FILE_CHOOSER); }
                catch (Exception e) { fileCallback = null; return false; }
                return true;
            }
        });
        return w;
    }

    private void showPocket() {
        pocketView.setVisibility(View.VISIBLE);
        analyzerView.setVisibility(View.GONE);
        pocketTab.setBackgroundColor(Color.rgb(20,105,165));
        analyzerTab.setBackgroundColor(Color.rgb(31,49,77));
    }
    private void showAnalyzer() {
        pocketView.setVisibility(View.GONE);
        analyzerView.setVisibility(View.VISIBLE);
        analyzerTab.setBackgroundColor(Color.rgb(20,105,165));
        pocketTab.setBackgroundColor(Color.rgb(31,49,77));
    }
    private int dp(int x) { return (int)(x * getResources().getDisplayMetrics().density + 0.5f); }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == FILE_CHOOSER && fileCallback != null) {
            Uri[] result = WebChromeClient.FileChooserParams.parseResult(resultCode, data);
            fileCallback.onReceiveValue(result);
            fileCallback = null;
        }
    }
    @Override public void onBackPressed() {
        WebView current = pocketView.getVisibility() == View.VISIBLE ? pocketView : analyzerView;
        if (current != null && current.canGoBack()) current.goBack();
        else if (analyzerView.getVisibility() == View.VISIBLE) showPocket();
        else super.onBackPressed();
    }
    @Override protected void onDestroy() {
        if (pocketView != null) pocketView.destroy();
        if (analyzerView != null) analyzerView.destroy();
        super.onDestroy();
    }
}
