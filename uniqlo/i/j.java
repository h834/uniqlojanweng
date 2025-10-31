package i;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import v0.r0;

/* compiled from: AppCompatDelegateImpl.java */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f16664a;

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class a extends r0 {
        public a() {
        }

        @Override // v0.r0, v0.q0
        public final void b() {
            j.this.f16664a.D.setVisibility(0);
        }

        @Override // v0.q0
        public final void c() {
            j jVar = j.this;
            jVar.f16664a.D.setAlpha(1.0f);
            g gVar = jVar.f16664a;
            gVar.G.d(null);
            gVar.G = null;
        }
    }

    public j(g gVar) {
        this.f16664a = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z10;
        ViewGroup viewGroup;
        g gVar = this.f16664a;
        gVar.E.showAtLocation(gVar.D, 55, 0, 0);
        p0 p0Var = gVar.G;
        if (p0Var != null) {
            p0Var.b();
        }
        if (gVar.I && (viewGroup = gVar.J) != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.g.c(viewGroup)) {
                z10 = true;
                if (!z10) {
                    gVar.D.setAlpha(0.0f);
                    p0 a10 = e0.a(gVar.D);
                    a10.a(1.0f);
                    gVar.G = a10;
                    a10.d(new a());
                    return;
                }
                gVar.D.setAlpha(1.0f);
                gVar.D.setVisibility(0);
                return;
            }
        }
        z10 = false;
        if (!z10) {
        }
    }
}
