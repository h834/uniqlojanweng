package kq;

import hq.a;
import io.reactivex.exceptions.CompositeException;

/* compiled from: CompletableOnErrorComplete.java */
/* loaded from: classes2.dex */
public final class e extends bq.b {

    /* renamed from: a, reason: collision with root package name */
    public final bq.d f21864a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.d<? super Throwable> f21865b;

    /* compiled from: CompletableOnErrorComplete.java */
    /* loaded from: classes2.dex */
    public final class a implements bq.c {

        /* renamed from: a, reason: collision with root package name */
        public final bq.c f21866a;

        public a(bq.c cVar) {
            this.f21866a = cVar;
        }

        @Override // bq.c
        public final void a() {
            this.f21866a.a();
        }

        @Override // bq.c
        public final void b(dq.b bVar) {
            this.f21866a.b(bVar);
        }

        @Override // bq.c
        public final void onError(Throwable th2) {
            bq.c cVar = this.f21866a;
            try {
                if (e.this.f21865b.test(th2)) {
                    cVar.a();
                } else {
                    cVar.onError(th2);
                }
            } catch (Throwable th3) {
                a7.g.P(th3);
                cVar.onError(new CompositeException(th2, th3));
            }
        }
    }

    public e(f fVar) {
        a.j jVar = hq.a.f16140f;
        this.f21864a = fVar;
        this.f21865b = jVar;
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        this.f21864a.b(new a(cVar));
    }
}
