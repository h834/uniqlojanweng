package ij;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentWebBinding.java */
/* loaded from: classes2.dex */
public abstract class qp extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final CollapsingToolbarLayout C;

    @NonNull
    public final CoordinatorLayout D;

    @NonNull
    public final jv E;

    @NonNull
    public final ow F;

    @NonNull
    public final Toolbar G;

    @NonNull
    public final WebView H;
    public xm.m I;

    public qp(Object obj, View view, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, jv jvVar, ow owVar, Toolbar toolbar, WebView webView) {
        super(5, view, obj);
        this.C = collapsingToolbarLayout;
        this.D = coordinatorLayout;
        this.E = jvVar;
        this.F = owVar;
        this.G = toolbar;
        this.H = webView;
    }

    public abstract void n0(xm.m mVar);
}
