package hr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableRefCount.java */
/* loaded from: classes2.dex */
public final class m0<T> extends wq.j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final pr.a<T> f16367a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16368b;

    /* renamed from: c, reason: collision with root package name */
    public a f16369c;

    /* compiled from: ObservableRefCount.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements Runnable, yq.e<xq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final m0<?> f16370a;

        /* renamed from: b, reason: collision with root package name */
        public long f16371b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f16372c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16373d;

        public a(m0<?> m0Var) {
            this.f16370a = m0Var;
        }

        @Override // yq.e
        public final void accept(xq.b bVar) {
            zq.b.replace(this, bVar);
            synchronized (this.f16370a) {
                if (this.f16373d) {
                    this.f16370a.f16367a.E();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f16370a.E(this);
        }
    }

    /* compiled from: ObservableRefCount.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends AtomicBoolean implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16374a;

        /* renamed from: b, reason: collision with root package name */
        public final m0<T> f16375b;

        /* renamed from: c, reason: collision with root package name */
        public final a f16376c;

        /* renamed from: d, reason: collision with root package name */
        public xq.b f16377d;

        public b(wq.n<? super T> nVar, m0<T> m0Var, a aVar) {
            this.f16374a = nVar;
            this.f16375b = m0Var;
            this.f16376c = aVar;
        }

        @Override // wq.n
        public final void a() {
            if (compareAndSet(false, true)) {
                this.f16375b.D(this.f16376c);
                this.f16374a.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16377d, bVar)) {
                this.f16377d = bVar;
                this.f16374a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16374a.c(t7);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16377d.dispose();
            if (compareAndSet(false, true)) {
                m0<T> m0Var = this.f16375b;
                a aVar = this.f16376c;
                synchronized (m0Var) {
                    a aVar2 = m0Var.f16369c;
                    if (aVar2 != null && aVar2 == aVar) {
                        long j10 = aVar.f16371b - 1;
                        aVar.f16371b = j10;
                        if (j10 == 0 && aVar.f16372c) {
                            m0Var.E(aVar);
                        }
                    }
                }
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (compareAndSet(false, true)) {
                this.f16375b.D(this.f16376c);
                this.f16374a.onError(th2);
            } else {
                rr.a.a(th2);
            }
        }
    }

    public m0(l0 l0Var) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f16367a = l0Var;
        this.f16368b = 1;
    }

    public final void D(a aVar) {
        synchronized (this) {
            if (this.f16369c == aVar) {
                aVar.getClass();
                long j10 = aVar.f16371b - 1;
                aVar.f16371b = j10;
                if (j10 == 0) {
                    this.f16369c = null;
                    this.f16367a.E();
                }
            }
        }
    }

    public final void E(a aVar) {
        synchronized (this) {
            if (aVar.f16371b == 0 && aVar == this.f16369c) {
                this.f16369c = null;
                xq.b bVar = aVar.get();
                zq.b.dispose(aVar);
                if (bVar == null) {
                    aVar.f16373d = true;
                } else {
                    this.f16367a.E();
                }
            }
        }
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        a aVar;
        boolean z10;
        synchronized (this) {
            aVar = this.f16369c;
            if (aVar == null) {
                aVar = new a(this);
                this.f16369c = aVar;
            }
            long j10 = aVar.f16371b;
            int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
            long j11 = j10 + 1;
            aVar.f16371b = j11;
            if (!aVar.f16372c && j11 == this.f16368b) {
                z10 = true;
                aVar.f16372c = true;
            } else {
                z10 = false;
            }
        }
        this.f16367a.d(new b(nVar, this, aVar));
        if (z10) {
            this.f16367a.D(aVar);
        }
    }
}
