package zi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.util.Log;
import android.webkit.CookieSyncManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import yb.w5;

/* compiled from: QueueActivityBase.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: j, reason: collision with root package name */
    public static WebView f38412j;

    /* renamed from: a, reason: collision with root package name */
    public final Activity f38413a;

    /* renamed from: b, reason: collision with root package name */
    public String f38414b;

    /* renamed from: c, reason: collision with root package name */
    public String f38415c;

    /* renamed from: d, reason: collision with root package name */
    public WebView f38416d;

    /* renamed from: e, reason: collision with root package name */
    public String f38417e;

    /* renamed from: f, reason: collision with root package name */
    public w5 f38418f;

    /* renamed from: g, reason: collision with root package name */
    public final hb.b f38419g;

    /* renamed from: i, reason: collision with root package name */
    public final a f38420i = new a();
    public s h = new s((Object) null);

    /* compiled from: QueueActivityBase.java */
    /* loaded from: classes2.dex */
    public class a extends WebViewClient {

        /* compiled from: QueueActivityBase.java */
        /* renamed from: zi.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0548a extends androidx.datastore.preferences.protobuf.f {
            public C0548a() {
            }

            public final void e0() {
                a aVar = a.this;
                hb.b bVar = b.this.f38419g;
                bVar.getClass();
                z1.a.a((Context) bVar.f15764b).c(new Intent("on-webview-close"));
                b bVar2 = b.this;
                b.a(bVar2, bVar2.f38416d);
            }

            public final void f0(String str) {
                a aVar = a.this;
                hb.b bVar = b.this.f38419g;
                bVar.getClass();
                Intent intent = new Intent("on-queue-passed");
                intent.putExtra("queue-it-token", str);
                z1.a.a((Context) bVar.f15764b).c(intent);
                b bVar2 = b.this;
                b.a(bVar2, bVar2.f38416d);
            }

            public final void g0(String str) {
                hb.b bVar = b.this.f38419g;
                bVar.getClass();
                Intent intent = new Intent("on-changed-queue-url");
                intent.putExtra("url", str);
                z1.a.a((Context) bVar.f15764b).c(intent);
            }

            public final void h0() {
                a aVar = a.this;
                hb.b bVar = b.this.f38419g;
                bVar.getClass();
                z1.a.a((Context) bVar.f15764b).c(new Intent("on-session-restart"));
                b bVar2 = b.this;
                b.a(bVar2, bVar2.f38416d);
            }
        }

        public a() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            CookieSyncManager.getInstance().sync();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Log.v("QueueActivity", String.format("%s: %s", "onReceivedError", String.format("%s %s: %s %s", webResourceRequest.getMethod(), webResourceRequest.getUrl(), Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription())));
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            Log.v("QueueActivity", String.format("%s: %s", "onReceivedHttpError", String.format("%s %s: %s %s", webResourceRequest.getMethod(), webResourceRequest.getUrl(), Integer.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase())));
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
            b bVar = b.this;
            hb.b bVar2 = bVar.f38419g;
            String str = "SslError, code: " + sslError.getPrimaryError();
            bVar2.getClass();
            Intent intent = new Intent("on-queue-error");
            intent.putExtra("error-message", str);
            z1.a.a((Context) bVar2.f15764b).c(intent);
            b.a(bVar, bVar.f38416d);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean equals;
            b bVar = b.this;
            w5 w5Var = bVar.f38418f;
            WebView webView2 = bVar.f38416d;
            C0548a c0548a = new C0548a();
            w5Var.getClass();
            Log.v("QueueITEngine", "URI loading: " + str);
            Uri parse = Uri.parse(str);
            boolean z13 = false;
            if (parse.getScheme() != null && (parse.getScheme().equals("http") || parse.getScheme().equals("https"))) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (!parse.getScheme().equals("queueit")) {
                    equals = false;
                } else {
                    equals = parse.getHost().equals("close");
                }
                if (equals) {
                    c0548a.e0();
                } else {
                    if (parse.getScheme().equals("queueit")) {
                        z13 = parse.getHost().equals("restartSession");
                    }
                    if (z13) {
                        c0548a.h0();
                    } else {
                        webView2.getContext().startActivity(new Intent("android.intent.action.VIEW", parse));
                    }
                }
            } else if (!parse.getPath().startsWith("/what-is-this.html")) {
                String host = parse.getHost();
                String host2 = ((Uri) w5Var.f37425b).getHost();
                if (host != null && host2 != null && host2.equals(host)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    boolean b9 = u.b(parse, (String) w5Var.f37424a);
                    if (b9) {
                        parse = u.a(parse, (String) w5Var.f37424a);
                        Log.v("QueueITEngine", "URL intercepting: " + parse);
                    }
                    c0548a.g0(parse.toString());
                    if (b9) {
                        webView2.loadUrl(parse.toString());
                    }
                }
                String host3 = parse.getHost();
                String path = parse.getPath();
                String host4 = ((Uri) w5Var.f37426c).getHost();
                String path2 = ((Uri) w5Var.f37426c).getPath();
                if (host3.equalsIgnoreCase(host4) && path.equals(path2)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    c0548a.f0(parse.getQueryParameter("queueittoken"));
                } else {
                    if (z11) {
                        return false;
                    }
                    webView2.getContext().startActivity(new Intent("android.intent.action.VIEW", parse));
                }
            }
            return true;
        }
    }

    public b(Activity activity) {
        this.f38413a = activity;
        this.f38419g = new hb.b(activity, 9);
    }

    public static void a(b bVar, WebView webView) {
        bVar.getClass();
        webView.loadUrl("about:blank");
        bVar.f38413a.finish();
    }
}
