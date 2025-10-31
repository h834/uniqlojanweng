package mq;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeOnErrorNext.java */
/* loaded from: classes2.dex */
public final class p<T> extends mq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super Throwable, ? extends bq.l<? extends T>> f23655b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f23656c;

    /* compiled from: MaybeOnErrorNext.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<dq.b> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23657a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super Throwable, ? extends bq.l<? extends T>> f23658b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f23659c;

        /* compiled from: MaybeOnErrorNext.java */
        /* renamed from: mq.p$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0315a<T> implements bq.k<T> {

            /* renamed from: a, reason: collision with root package name */
            public final bq.k<? super T> f23660a;

            /* renamed from: b, reason: collision with root package name */
            public final AtomicReference<dq.b> f23661b;

            public C0315a(bq.k<? super T> kVar, AtomicReference<dq.b> atomicReference) {
                this.f23660a = kVar;
                this.f23661b = atomicReference;
            }

            @Override // bq.k
            public final void a() {
                this.f23660a.a();
            }

            @Override // bq.k
            public final void b(dq.b bVar) {
                gq.b.setOnce(this.f23661b, bVar);
            }

            @Override // bq.k
            public final void onError(Throwable th2) {
                this.f23660a.onError(th2);
            }

            @Override // bq.k
            public final void onSuccess(T t7) {
                this.f23660a.onSuccess(t7);
            }
        }

        public a(bq.k<? super T> kVar, fq.c<? super Throwable, ? extends bq.l<? extends T>> cVar, boolean z10) {
            this.f23657a = kVar;
            this.f23658b = cVar;
            this.f23659c = z10;
        }

        @Override // bq.k
        public final void a() {
            this.f23657a.a();
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.setOnce(this, bVar)) {
                this.f23657a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            boolean z10 = this.f23659c;
            bq.k<? super T> kVar = this.f23657a;
            if (!z10 && !(th2 instanceof Exception)) {
                kVar.onError(th2);
                return;
            }
            try {
                bq.l<? extends T> apply = this.f23658b.apply(th2);
                aj.t.Z(apply, "The resumeFunction returned a null MaybeSource");
                bq.l<? extends T> lVar = apply;
                gq.b.replace(this, null);
                lVar.a(new C0315a(kVar, this));
            } catch (Throwable th3) {
                a7.g.P(th3);
                kVar.onError(new CompositeException(th2, th3));
            }
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            this.f23657a.onSuccess(t7);
        }
    }

    public p(bq.l lVar, fq.c cVar) {
        super(lVar);
        this.f23655b = cVar;
        this.f23656c = true;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f23611a.a(new a(kVar, this.f23655b, this.f23656c));
    }
}
