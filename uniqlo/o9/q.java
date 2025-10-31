package o9;

import android.webkit.WebView;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingAdapters.kt */
/* loaded from: classes.dex */
public final class q {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r3v0, types: [h1.m] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.LinkedHashMap] */
    public static final void a(@NotNull WebView webView, String str, h1.m mVar) {
        boolean z10;
        Intrinsics.checkNotNullParameter(webView, "<this>");
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        if (mVar == 0) {
            mVar = new LinkedHashMap();
        }
        webView.loadUrl(str, mVar);
    }
}
