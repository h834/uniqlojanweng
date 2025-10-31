package m;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import v0.p0;
import v0.q0;
import v0.r0;

/* compiled from: ViewPropertyAnimatorCompatSet.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public Interpolator f23004c;

    /* renamed from: d, reason: collision with root package name */
    public q0 f23005d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f23006e;

    /* renamed from: b, reason: collision with root package name */
    public long f23003b = -1;

    /* renamed from: f, reason: collision with root package name */
    public final a f23007f = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<p0> f23002a = new ArrayList<>();

    /* compiled from: ViewPropertyAnimatorCompatSet.java */
    /* loaded from: classes.dex */
    public class a extends r0 {

        /* renamed from: a, reason: collision with root package name */
        public boolean f23008a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f23009b = 0;

        public a() {
        }

        @Override // v0.r0, v0.q0
        public final void b() {
            if (this.f23008a) {
                return;
            }
            this.f23008a = true;
            q0 q0Var = g.this.f23005d;
            if (q0Var != null) {
                q0Var.b();
            }
        }

        @Override // v0.q0
        public final void c() {
            int i10 = this.f23009b + 1;
            this.f23009b = i10;
            g gVar = g.this;
            if (i10 == gVar.f23002a.size()) {
                q0 q0Var = gVar.f23005d;
                if (q0Var != null) {
                    q0Var.c();
                }
                this.f23009b = 0;
                this.f23008a = false;
                gVar.f23006e = false;
            }
        }
    }

    public final void a() {
        if (!this.f23006e) {
            return;
        }
        Iterator<p0> it = this.f23002a.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f23006e = false;
    }

    public final void b() {
        View view;
        if (this.f23006e) {
            return;
        }
        Iterator<p0> it = this.f23002a.iterator();
        while (it.hasNext()) {
            p0 next = it.next();
            long j10 = this.f23003b;
            if (j10 >= 0) {
                next.c(j10);
            }
            Interpolator interpolator = this.f23004c;
            if (interpolator != null && (view = next.f32877a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f23005d != null) {
                next.d(this.f23007f);
            }
            View view2 = next.f32877a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f23006e = true;
    }
}
