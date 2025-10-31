package kq;

import hq.a;
import io.reactivex.exceptions.CompositeException;

/* compiled from: CompletablePeek.java */
/* loaded from: classes2.dex */
public final class f extends bq.b {

    /* renamed from: a, reason: collision with root package name */
    public final bq.d f21868a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.b<? super dq.b> f21869b;

    /* renamed from: c, reason: collision with root package name */
    public final fq.b<? super Throwable> f21870c;

    /* renamed from: d, reason: collision with root package name */
    public final fq.a f21871d;

    /* renamed from: e, reason: collision with root package name */
    public final fq.a f21872e;

    /* renamed from: f, reason: collision with root package name */
    public final fq.a f21873f;

    /* renamed from: i, reason: collision with root package name */
    public final fq.a f21874i;

    /* compiled from: CompletablePeek.java */
    /* loaded from: classes2.dex */
    public final class a implements bq.c, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.c f21875a;

        /* renamed from: b, reason: collision with root package name */
        public dq.b f21876b;

        public a(bq.c cVar) {
            this.f21875a = cVar;
        }

        @Override // bq.c
        public final void a() {
            bq.c cVar = this.f21875a;
            f fVar = f.this;
            if (this.f21876b == gq.b.DISPOSED) {
                return;
            }
            try {
                fVar.f21871d.run();
                fVar.f21872e.run();
                cVar.a();
                try {
                    fVar.f21873f.run();
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    uq.a.b(th2);
                }
            } catch (Throwable th3) {
                a7.g.P(th3);
                cVar.onError(th3);
            }
        }

        @Override // bq.c
        public final void b(dq.b bVar) {
            bq.c cVar = this.f21875a;
            try {
                f.this.f21869b.accept(bVar);
                if (gq.b.validate(this.f21876b, bVar)) {
                    this.f21876b = bVar;
                    cVar.b(this);
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                bVar.dispose();
                this.f21876b = gq.b.DISPOSED;
                gq.c.error(th2, cVar);
            }
        }

        @Override // dq.b
        public final void dispose() {
            try {
                f.this.f21874i.run();
            } catch (Throwable th2) {
                a7.g.P(th2);
                uq.a.b(th2);
            }
            this.f21876b.dispose();
        }

        @Override // bq.c
        public final void onError(Throwable th2) {
            f fVar = f.this;
            if (this.f21876b == gq.b.DISPOSED) {
                uq.a.b(th2);
                return;
            }
            try {
                fVar.f21870c.accept(th2);
                fVar.f21872e.run();
            } catch (Throwable th3) {
                a7.g.P(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f21875a.onError(th2);
            try {
                fVar.f21873f.run();
            } catch (Throwable th4) {
                a7.g.P(th4);
                uq.a.b(th4);
            }
        }
    }

    public f(bq.d dVar, fq.b bVar, fq.a aVar) {
        a.c cVar = hq.a.f16138d;
        a.b bVar2 = hq.a.f16137c;
        this.f21868a = dVar;
        this.f21869b = cVar;
        this.f21870c = bVar;
        this.f21871d = aVar;
        this.f21872e = bVar2;
        this.f21873f = bVar2;
        this.f21874i = bVar2;
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        this.f21868a.b(new a(cVar));
    }
}
