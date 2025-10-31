package com.queue_it.androidsdk;

import a0.a;
import a7.g;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.uniqlo.sg.catalogue.R;
import yb.w5;
import zi.b;
import zi.c;
import zi.s;

/* loaded from: classes2.dex */
public class QueueActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public final b f10601a = new b(this);

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (this.f10601a.h.f38489a) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w5 w5Var = new w5();
        b bVar = this.f10601a;
        bVar.f38418f = w5Var;
        Activity activity = bVar.f38413a;
        activity.setContentView(R.layout.activity_queue);
        if (bundle == null) {
            Bundle extras = activity.getIntent().getExtras();
            if (extras == null) {
                bVar.f38414b = null;
                bVar.f38415c = null;
                bVar.f38417e = null;
            } else {
                bVar.f38414b = extras.getString("queueUrl");
                bVar.f38415c = extras.getString("targetUrl");
                bVar.f38417e = extras.getString("webViewUserAgent");
                bVar.f38418f.f37424a = extras.getString("userId");
                bVar.h = (s) extras.getParcelable("options");
            }
        } else {
            bVar.f38414b = (String) bundle.getSerializable("queueUrl");
            bVar.f38415c = (String) bundle.getSerializable("targetUrl");
            bVar.f38417e = (String) bundle.getSerializable("webViewUserAgent");
            bVar.f38418f.f37424a = (String) bundle.getSerializable("userId");
        }
        bVar.f38418f.f37426c = Uri.parse(bVar.f38415c);
        bVar.f38418f.f37425b = Uri.parse(bVar.f38414b);
        WebView webView = b.f38412j;
        if (webView != null) {
            webView.destroy();
            b.f38412j = null;
        }
        ProgressBar progressBar = (ProgressBar) activity.findViewById(R.id.progressBar);
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.relativeLayout);
        WebView webView2 = new WebView(activity);
        bVar.f38416d = webView2;
        frameLayout.addView(webView2);
        WebView webView3 = bVar.f38416d;
        b.f38412j = webView3;
        webView3.getSettings().setJavaScriptEnabled(true);
        bVar.f38416d.setWebChromeClient(new c(progressBar));
        bVar.f38416d.setWebViewClient(bVar.f38420i);
        Log.v("QueueITEngine", "Loading initial URL: " + bVar.f38414b);
        String str = bVar.f38417e;
        if (str == null) {
            str = a.n(new StringBuilder(), g.f344b, " (sdk: com.queue_it.androidsdk@2.1.7)");
        }
        System.setProperty("http.agent", str);
        bVar.f38416d.getSettings().setUserAgentString(str);
        bVar.f38416d.loadUrl(bVar.f38414b);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        b bVar = this.f10601a;
        if (bVar.f38413a.isFinishing()) {
            hb.b bVar2 = bVar.f38419g;
            bVar2.getClass();
            z1.a.a((Context) bVar2.f15764b).c(new Intent("queue-activity-closed"));
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        b bVar = this.f10601a;
        bundle.putString("queueUrl", bVar.f38414b);
        bundle.putString("targetUrl", bVar.f38415c);
        bundle.putString("webViewUserAgent", bVar.f38417e);
        bundle.putString("userId", (String) bVar.f38418f.f37424a);
    }
}
