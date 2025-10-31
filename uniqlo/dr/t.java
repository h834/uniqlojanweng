package dr;

/* compiled from: CompletableToSingle.java */
/* loaded from: classes2.dex */
public final class t<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12325a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.l<? extends T> f12326b;

    /* renamed from: c, reason: collision with root package name */
    public final T f12327c = null;

    /* compiled from: CompletableToSingle.java */
    /* loaded from: classes2.dex */
    public final class a implements wq.c {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f12328a;

        public a(wq.r<? super T> rVar) {
            this.f12328a = rVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            T t7;
            t tVar = t.this;
            yq.l<? extends T> lVar = tVar.f12326b;
            wq.r<? super T> rVar = this.f12328a;
            if (lVar != null) {
                try {
                    t7 = lVar.get();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    rVar.onError(th2);
                    return;
                }
            } else {
                t7 = tVar.f12327c;
            }
            if (t7 == null) {
                rVar.onError(new NullPointerException("The value supplied is null"));
            } else {
                rVar.onSuccess(t7);
            }
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            this.f12328a.b(bVar);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12328a.onError(th2);
        }
    }

    public t(q qVar, nj.c cVar) {
        this.f12325a = qVar;
        this.f12326b = cVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f12325a.b(new a(rVar));
    }
}
