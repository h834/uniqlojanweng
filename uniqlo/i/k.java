package i;

import android.view.View;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import v0.r0;

/* compiled from: AppCompatDelegateImpl.java */
/* loaded from: classes.dex */
public final class k extends r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f16666a;

    public k(g gVar) {
        this.f16666a = gVar;
    }

    @Override // v0.r0, v0.q0
    public final void b() {
        g gVar = this.f16666a;
        gVar.D.setVisibility(0);
        if (gVar.D.getParent() instanceof View) {
            View view = (View) gVar.D.getParent();
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.h.c(view);
        }
    }

    @Override // v0.q0
    public final void c() {
        g gVar = this.f16666a;
        gVar.D.setAlpha(1.0f);
        gVar.G.d(null);
        gVar.G = null;
    }
}
