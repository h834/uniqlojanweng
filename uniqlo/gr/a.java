package gr;

import hr.e0;
import java.util.concurrent.atomic.AtomicReference;
import wq.c;
import wq.d;
import wq.j;
import wq.m;
import wq.n;
import xq.b;

/* compiled from: CompletableAndThenObservable.java */
/* loaded from: classes2.dex */
public final class a<R> extends j<R> {

    /* renamed from: a, reason: collision with root package name */
    public final d f14981a;

    /* renamed from: b, reason: collision with root package name */
    public final m<? extends R> f14982b;

    /* compiled from: CompletableAndThenObservable.java */
    /* renamed from: gr.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0203a<R> extends AtomicReference<b> implements n<R>, c, b {

        /* renamed from: a, reason: collision with root package name */
        public final n<? super R> f14983a;

        /* renamed from: b, reason: collision with root package name */
        public m<? extends R> f14984b;

        public C0203a(n<? super R> nVar, m<? extends R> mVar) {
            this.f14984b = mVar;
            this.f14983a = nVar;
        }

        @Override // wq.n
        public final void a() {
            m<? extends R> mVar = this.f14984b;
            if (mVar == null) {
                this.f14983a.a();
            } else {
                this.f14984b = null;
                mVar.d(this);
            }
        }

        @Override // wq.n
        public final void b(b bVar) {
            zq.b.replace(this, bVar);
        }

        @Override // wq.n
        public final void c(R r10) {
            this.f14983a.c(r10);
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f14983a.onError(th2);
        }
    }

    public a(d dVar, e0 e0Var) {
        this.f14981a = dVar;
        this.f14982b = e0Var;
    }

    @Override // wq.j
    public final void w(n<? super R> nVar) {
        C0203a c0203a = new C0203a(nVar, this.f14982b);
        nVar.b(c0203a);
        this.f14981a.b(c0203a);
    }
}
