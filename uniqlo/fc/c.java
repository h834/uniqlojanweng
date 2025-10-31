package fc;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import v0.u;
import v0.v0;

/* compiled from: AppBarLayout.java */
/* loaded from: classes2.dex */
public final class c implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f13734a;

    public c(AppBarLayout appBarLayout) {
        this.f13734a = appBarLayout;
    }

    @Override // v0.u
    public final v0 b(View view, v0 v0Var) {
        v0 v0Var2;
        boolean z10;
        AppBarLayout appBarLayout = this.f13734a;
        appBarLayout.getClass();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.b(appBarLayout)) {
            v0Var2 = v0Var;
        } else {
            v0Var2 = null;
        }
        if (!u0.b.a(appBarLayout.f8921i, v0Var2)) {
            appBarLayout.f8921i = v0Var2;
            if (appBarLayout.D != null && appBarLayout.getTopInset() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            appBarLayout.setWillNotDraw(!z10);
            appBarLayout.requestLayout();
        }
        return v0Var;
    }
}
