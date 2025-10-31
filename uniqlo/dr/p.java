package dr;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: CompletableOnErrorComplete.java */
/* loaded from: classes2.dex */
public final class p extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12301a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.k<? super Throwable> f12302b;

    /* compiled from: CompletableOnErrorComplete.java */
    /* loaded from: classes2.dex */
    public final class a implements wq.c {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12303a;

        public a(wq.c cVar) {
            this.f12303a = cVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f12303a.a();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            this.f12303a.b(bVar);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            wq.c cVar = this.f12303a;
            try {
                if (p.this.f12302b.test(th2)) {
                    cVar.a();
                } else {
                    cVar.onError(th2);
                }
            } catch (Throwable th3) {
                fe.b.o(th3);
                cVar.onError(new CompositeException(th2, th3));
            }
        }
    }

    public p(wq.d dVar, yq.k<? super Throwable> kVar) {
        this.f12301a = dVar;
        this.f12302b = kVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12301a.b(new a(cVar));
    }
}
