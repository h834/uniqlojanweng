package i9;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: LibPaymentFragmentDpayRegistrationWebBinding.java */
/* loaded from: classes.dex */
public abstract class w1 extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final e3 D;

    @NonNull
    public final Toolbar E;

    @NonNull
    public final WebView F;
    public q9.g G;

    public w1(Object obj, View view, AppBarLayout appBarLayout, e3 e3Var, Toolbar toolbar, WebView webView) {
        super(5, view, obj);
        this.C = appBarLayout;
        this.D = e3Var;
        this.E = toolbar;
        this.F = webView;
    }

    public abstract void n0(q9.g gVar);
}
