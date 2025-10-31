package mq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeObserveOn.java */
/* loaded from: classes2.dex */
public final class o<T> extends mq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.p f23650b;

    /* compiled from: MaybeObserveOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<dq.b> implements bq.k<T>, dq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23651a;

        /* renamed from: b, reason: collision with root package name */
        public final bq.p f23652b;

        /* renamed from: c, reason: collision with root package name */
        public T f23653c;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f23654d;

        public a(bq.k<? super T> kVar, bq.p pVar) {
            this.f23651a = kVar;
            this.f23652b = pVar;
        }

        @Override // bq.k
        public final void a() {
            gq.b.replace(this, this.f23652b.b(this));
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.setOnce(this, bVar)) {
                this.f23651a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23654d = th2;
            gq.b.replace(this, this.f23652b.b(this));
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            this.f23653c = t7;
            gq.b.replace(this, this.f23652b.b(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f23654d;
            bq.k<? super T> kVar = this.f23651a;
            if (th2 != null) {
                this.f23654d = null;
                kVar.onError(th2);
                return;
            }
            T t7 = this.f23653c;
            if (t7 != null) {
                this.f23653c = null;
                kVar.onSuccess(t7);
            } else {
                kVar.a();
            }
        }
    }

    public o(bq.i iVar, bq.p pVar) {
        super(iVar);
        this.f23650b = pVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f23611a.a(new a(kVar, this.f23650b));
    }
}
