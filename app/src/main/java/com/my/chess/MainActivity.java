package com.my.chess;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        // Файлы из assets отдаются как обычный сайт, чтобы движок мог работать в фоне
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
                if (!"appassets.androidplatform.net".equals(r.getUrl().getHost())) return null;
                String path = r.getUrl().getPath().substring(1);
                try {
                    String mime = path.endsWith(".js") ? "application/javascript" : "text/html";
                    return new WebResourceResponse(mime, "utf-8", getAssets().open(path));
                } catch (java.io.IOException e) {
                    return null;
                }
            }
        });
        setContentView(web);
        web.loadUrl("https://appassets.androidplatform.net/index.html");
    }
}
