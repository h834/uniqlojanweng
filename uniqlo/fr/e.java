package fr;

import java.util.concurrent.atomic.AtomicReference;
import wq.i;
import wq.o;

/* compiled from: MaybeObserveOn.java */
/* loaded from: classes2.dex */
public final class e<T> extends fr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final o f14456b;

    /* compiled from: MaybeObserveOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.h<T>, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.h<? super T> f14457a;

        /* renamed from: b, reason: collision with root package name */
        public final o f14458b;

        /* renamed from: c, reason: collision with root package name */
        public T f14459c;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f14460d;

        public a(wq.h<? super T> hVar, o oVar) {
            this.f14457a = hVar;
            this.f14458b = oVar;
        }

        @Override // wq.h
        public final void a() {
            zq.b.replace(this, this.f14458b.b(this));
        }

        @Override // wq.h
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f14457a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.h
        public final void onError(Throwable th2) {
            this.f14460d = th2;
            zq.b.replace(this, this.f14458b.b(this));
        }

        @Override // wq.h
        public final void onSuccess(T t7) {
            this.f14459c = t7;
            zq.b.replace(this, this.f14458b.b(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f14460d;
            wq.h<? super T> hVar = this.f14457a;
            if (th2 != null) {
                this.f14460d = null;
                hVar.onError(th2);
                return;
            }
            T t7 = this.f14459c;
            if (t7 != null) {
                this.f14459c = null;
                hVar.onSuccess(t7);
            } else {
                hVar.a();
            }
        }
    }

    public e(i<T> iVar, o oVar) {
        super(iVar);
        this.f14456b = oVar;
    }

    @Override // wq.g
    public final void e(wq.h<? super T> hVar) {
        this.f14443a.b(new a(hVar, this.f14456b));
    }
}
