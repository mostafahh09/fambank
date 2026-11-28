package ir.familyfund.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * بانک حقیقی - اپ اندروید
 * نسخه آنلاین (GitHub Pages) را بارگذاری می‌کند؛ در نبود اینترنت
 * به نسخه داخلی assets (همگام با نسخه وب) برمی‌گردد.
 */
public class MainActivity extends Activity {
    private WebView webView;
    private boolean fellBackToLocal = false;

    private static final String ONLINE_URL = "https://mostafahh09.github.io/fambank/";
    private static final String LOCAL_URL = "file:///android_asset/index.html";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().requestFeature(Window.FEATURE_NO_TITLE);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        webView = new WebView(this);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);   // localStorage داده‌ها
        s.setDatabaseEnabled(true);
        s.setSupportZoom(false);
        webView.setBackgroundColor(Color.rgb(243, 245, 251)); // --page

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                // فقط خطای صفحه اصلی (نه منابع فرعی مثل فونت) → نسخه آفلاین محلی
                if (request.isForMainFrame() && !fellBackToLocal) {
                    fellBackToLocal = true;
                    view.loadUrl(LOCAL_URL);
                }
            }
        });
        webView.setWebChromeClient(new WebChromeClient());

        setContentView(webView);
        webView.loadUrl(ONLINE_URL);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (webView != null) webView.destroy();
        super.onDestroy();
    }
}
