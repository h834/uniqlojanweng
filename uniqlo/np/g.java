package np;

import java.io.InputStream;
import java.util.ArrayDeque;
import np.c3;
import np.z1;

/* compiled from: ApplicationThreadDeframerListener.java */
/* loaded from: classes2.dex */
public final class g implements z1.b {

    /* renamed from: a, reason: collision with root package name */
    public final d f24838a;

    /* renamed from: b, reason: collision with root package name */
    public final z1.b f24839b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f24840c = new ArrayDeque();

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24841a;

        public a(int i10) {
            this.f24841a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.this.f24839b.d(this.f24841a);
        }
    }

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f24843a;

        public b(boolean z10) {
            this.f24843a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.this.f24839b.c(this.f24843a);
        }
    }

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f24845a;

        public c(Throwable th2) {
            this.f24845a = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.this.f24839b.e(this.f24845a);
        }
    }

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes2.dex */
    public interface d {
        void f(Runnable runnable);
    }

    public g(z2 z2Var, y0 y0Var) {
        this.f24839b = z2Var;
        this.f24838a = y0Var;
    }

    @Override // np.z1.b
    public final void a(c3.a aVar) {
        while (true) {
            InputStream next = aVar.next();
            if (next != null) {
                this.f24840c.add(next);
            } else {
                return;
            }
        }
    }

    @Override // np.z1.b
    public final void c(boolean z10) {
        this.f24838a.f(new b(z10));
    }

    @Override // np.z1.b
    public final void d(int i10) {
        this.f24838a.f(new a(i10));
    }

    @Override // np.z1.b
    public final void e(Throwable th2) {
        this.f24838a.f(new c(th2));
    }
}
