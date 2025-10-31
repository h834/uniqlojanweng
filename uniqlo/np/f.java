package np;

import java.io.Closeable;
import java.io.InputStream;
import np.c3;

/* compiled from: ApplicationThreadDeframer.java */
/* loaded from: classes2.dex */
public final class f implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final z2 f24790a;

    /* renamed from: b, reason: collision with root package name */
    public final np.g f24791b;

    /* renamed from: c, reason: collision with root package name */
    public final z1 f24792c;

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24793a;

        public a(int i10) {
            this.f24793a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f fVar = f.this;
            if (fVar.f24792c.isClosed()) {
                return;
            }
            try {
                fVar.f24792c.a(this.f24793a);
            } catch (Throwable th2) {
                fVar.f24791b.e(th2);
                fVar.f24792c.close();
            }
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j2 f24795a;

        public b(op.m mVar) {
            this.f24795a = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f fVar = f.this;
            try {
                fVar.f24792c.C(this.f24795a);
            } catch (Throwable th2) {
                fVar.f24791b.e(th2);
                fVar.f24792c.close();
            }
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes2.dex */
    public class c implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j2 f24797a;

        public c(op.m mVar) {
            this.f24797a = mVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f24797a.close();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.this.f24792c.M();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.this.f24792c.close();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* renamed from: np.f$f, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0335f extends g implements Closeable {

        /* renamed from: d, reason: collision with root package name */
        public final Closeable f24800d;

        public C0335f(f fVar, b bVar, c cVar) {
            super(bVar);
            this.f24800d = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f24800d.close();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes2.dex */
    public class g implements c3.a {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f24801a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f24802b = false;

        public g(Runnable runnable) {
            this.f24801a = runnable;
        }

        @Override // np.c3.a
        public final InputStream next() {
            if (!this.f24802b) {
                this.f24801a.run();
                this.f24802b = true;
            }
            return (InputStream) f.this.f24791b.f24840c.poll();
        }
    }

    public f(y0 y0Var, y0 y0Var2, z1 z1Var) {
        z2 z2Var = new z2(y0Var);
        this.f24790a = z2Var;
        np.g gVar = new np.g(z2Var, y0Var2);
        this.f24791b = gVar;
        z1Var.f25402a = gVar;
        this.f24792c = z1Var;
    }

    @Override // np.a0
    public final void C(j2 j2Var) {
        op.m mVar = (op.m) j2Var;
        this.f24790a.a(new C0335f(this, new b(mVar), new c(mVar)));
    }

    @Override // np.a0
    public final void M() {
        this.f24790a.a(new g(new d()));
    }

    @Override // np.a0
    public final void a(int i10) {
        this.f24790a.a(new g(new a(i10)));
    }

    @Override // np.a0
    public final void close() {
        this.f24792c.A = true;
        this.f24790a.a(new g(new e()));
    }

    @Override // np.a0
    public final void d0(mp.p pVar) {
        this.f24792c.d0(pVar);
    }

    @Override // np.a0
    public final void h(int i10) {
        this.f24792c.f25403b = i10;
    }
}
