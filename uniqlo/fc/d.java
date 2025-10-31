package fc;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import v0.u;
import v0.v0;

/* compiled from: CollapsingToolbarLayout.java */
/* loaded from: classes2.dex */
public final class d implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollapsingToolbarLayout f13735a;

    public d(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f13735a = collapsingToolbarLayout;
    }

    @Override // v0.u
    public final v0 b(View view, @NonNull v0 v0Var) {
        v0 v0Var2;
        CollapsingToolbarLayout collapsingToolbarLayout = this.f13735a;
        collapsingToolbarLayout.getClass();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.b(collapsingToolbarLayout)) {
            v0Var2 = v0Var;
        } else {
            v0Var2 = null;
        }
        if (!u0.b.a(collapsingToolbarLayout.I, v0Var2)) {
            collapsingToolbarLayout.I = v0Var2;
            collapsingToolbarLayout.requestLayout();
        }
        return v0Var.f32913a.c();
    }
}
