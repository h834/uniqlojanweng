package i9;

import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

/* compiled from: LibPaymentFragmentPayWebBinding.java */
/* loaded from: classes.dex */
public abstract class c2 extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final Toolbar D;

    @NonNull
    public final WebView E;
    public o9.v F;

    public c2(Object obj, View view, TextView textView, Toolbar toolbar, WebView webView) {
        super(3, view, obj);
        this.C = textView;
        this.D = toolbar;
        this.E = webView;
    }

    public abstract void n0(o9.v vVar);
}
