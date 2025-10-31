package an;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsCallbackBroker.kt */
/* loaded from: classes2.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final jh.h f1709a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q8.a f1710b;

    public v0(@NotNull jh.h gson, @NotNull q8.a accountPreferences) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        this.f1709a = gson;
        this.f1710b = accountPreferences;
    }

    public final void a(WebView webView, String str, xm.g gVar) {
        String i10 = ag.x.i("javascript:", str, "(", this.f1709a.j(gVar), ")");
        vt.a.f33658a.a(a0.a.k("callback to webview...: ", i10), new Object[0]);
        webView.evaluateJavascript(i10, new ValueCallback() { // from class: an.u0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                vt.a.f33658a.a(a0.a.k("result: ", (String) obj), new Object[0]);
            }
        });
    }
}
