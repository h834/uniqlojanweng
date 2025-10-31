package np;

import java.io.InputStream;
import np.a;
import np.c3;
import np.g;
import np.z1;
import op.i;

/* compiled from: AbstractStream.java */
/* loaded from: classes2.dex */
public abstract class d implements b3 {

    /* compiled from: AbstractStream.java */
    /* loaded from: classes2.dex */
    public static abstract class a implements g.d, z1.b {

        /* renamed from: a, reason: collision with root package name */
        public a0 f24718a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f24719b = new Object();

        /* renamed from: c, reason: collision with root package name */
        public final g3 f24720c;

        /* renamed from: d, reason: collision with root package name */
        public final z1 f24721d;

        /* renamed from: e, reason: collision with root package name */
        public int f24722e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f24723f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f24724g;

        public a(int i10, a3 a3Var, g3 g3Var) {
            aj.t.t(g3Var, "transportTracer");
            this.f24720c = g3Var;
            z1 z1Var = new z1(this, i10, a3Var, g3Var);
            this.f24721d = z1Var;
            this.f24718a = z1Var;
        }

        @Override // np.z1.b
        public final void a(c3.a aVar) {
            ((a.b) this).f24629j.a(aVar);
        }

        public final void b(int i10) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            synchronized (this.f24719b) {
                aj.t.D("onStreamAllocated was not called, but it seems the stream is active", this.f24723f);
                int i11 = this.f24722e;
                z10 = false;
                if (i11 < 32768) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                int i12 = i11 - i10;
                this.f24722e = i12;
                if (i12 < 32768) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z11 && z12) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            if (z13) {
                synchronized (this.f24719b) {
                    synchronized (this.f24719b) {
                        if (this.f24723f && this.f24722e < 32768 && !this.f24724g) {
                            z10 = true;
                        }
                    }
                }
                if (z10) {
                    ((a.b) this).f24629j.d();
                }
            }
        }
    }

    @Override // np.b3
    public final void a(int i10) {
        a e10 = e();
        e10.getClass();
        aq.b.b();
        ((i.b) e10).f(new c(e10, i10));
    }

    @Override // np.b3
    public final void c(mp.j jVar) {
        aj.t.t(jVar, "compressor");
        ((np.a) this).f24618b.c(jVar);
    }

    public abstract a e();

    @Override // np.b3
    public final void flush() {
        t0 t0Var = ((np.a) this).f24618b;
        if (!t0Var.isClosed()) {
            t0Var.flush();
        }
    }

    @Override // np.b3
    public final void s(InputStream inputStream) {
        aj.t.t(inputStream, "message");
        try {
            if (!((np.a) this).f24618b.isClosed()) {
                ((np.a) this).f24618b.d(inputStream);
            }
        } finally {
            v0.b(inputStream);
        }
    }

    @Override // np.b3
    public final void x() {
        a e10 = e();
        z1 z1Var = e10.f24721d;
        z1Var.f25402a = e10;
        e10.f24718a = z1Var;
    }
}
