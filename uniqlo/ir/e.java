package ir;

/* compiled from: SingleDoOnSubscribe.java */
/* loaded from: classes2.dex */
public final class e<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17467a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super xq.b> f17468b;

    /* compiled from: SingleDoOnSubscribe.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17469a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.e<? super xq.b> f17470b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f17471c;

        public a(wq.r<? super T> rVar, yq.e<? super xq.b> eVar) {
            this.f17469a = rVar;
            this.f17470b = eVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            wq.r<? super T> rVar = this.f17469a;
            try {
                this.f17470b.accept(bVar);
                rVar.b(bVar);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f17471c = true;
                bVar.dispose();
                zq.c.error(th2, rVar);
            }
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            if (this.f17471c) {
                rr.a.a(th2);
            } else {
                this.f17469a.onError(th2);
            }
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            if (this.f17471c) {
                return;
            }
            this.f17469a.onSuccess(t7);
        }
    }

    public e(wq.t<T> tVar, yq.e<? super xq.b> eVar) {
        this.f17467a = tVar;
        this.f17468b = eVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17467a.c(new a(rVar, this.f17468b));
    }
}
