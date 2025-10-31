package mq;

import hq.a;
import io.reactivex.exceptions.CompositeException;

/* compiled from: MaybePeek.java */
/* loaded from: classes2.dex */
public final class q<T> extends mq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.b<? super dq.b> f23662b;

    /* renamed from: c, reason: collision with root package name */
    public final fq.b<? super T> f23663c;

    /* renamed from: d, reason: collision with root package name */
    public final fq.b<? super Throwable> f23664d;

    /* renamed from: e, reason: collision with root package name */
    public final fq.a f23665e;

    /* renamed from: f, reason: collision with root package name */
    public final fq.a f23666f;

    /* renamed from: i, reason: collision with root package name */
    public final fq.a f23667i;

    /* compiled from: MaybePeek.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23668a;

        /* renamed from: b, reason: collision with root package name */
        public final q<T> f23669b;

        /* renamed from: c, reason: collision with root package name */
        public dq.b f23670c;

        public a(bq.k<? super T> kVar, q<T> qVar) {
            this.f23668a = kVar;
            this.f23669b = qVar;
        }

        @Override // bq.k
        public final void a() {
            q<T> qVar = this.f23669b;
            dq.b bVar = this.f23670c;
            gq.b bVar2 = gq.b.DISPOSED;
            if (bVar == bVar2) {
                return;
            }
            try {
                qVar.f23665e.run();
                this.f23670c = bVar2;
                this.f23668a.a();
                try {
                    qVar.f23666f.run();
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    uq.a.b(th2);
                }
            } catch (Throwable th3) {
                a7.g.P(th3);
                c(th3);
            }
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            bq.k<? super T> kVar = this.f23668a;
            if (gq.b.validate(this.f23670c, bVar)) {
                try {
                    this.f23669b.f23662b.accept(bVar);
                    this.f23670c = bVar;
                    kVar.b(this);
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    bVar.dispose();
                    this.f23670c = gq.b.DISPOSED;
                    gq.c.error(th2, kVar);
                }
            }
        }

        public final void c(Throwable th2) {
            q<T> qVar = this.f23669b;
            try {
                qVar.f23664d.accept(th2);
            } catch (Throwable th3) {
                a7.g.P(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f23670c = gq.b.DISPOSED;
            this.f23668a.onError(th2);
            try {
                qVar.f23666f.run();
            } catch (Throwable th4) {
                a7.g.P(th4);
                uq.a.b(th4);
            }
        }

        @Override // dq.b
        public final void dispose() {
            try {
                this.f23669b.f23667i.run();
            } catch (Throwable th2) {
                a7.g.P(th2);
                uq.a.b(th2);
            }
            this.f23670c.dispose();
            this.f23670c = gq.b.DISPOSED;
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            if (this.f23670c == gq.b.DISPOSED) {
                uq.a.b(th2);
            } else {
                c(th2);
            }
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            q<T> qVar = this.f23669b;
            dq.b bVar = this.f23670c;
            gq.b bVar2 = gq.b.DISPOSED;
            if (bVar == bVar2) {
                return;
            }
            try {
                qVar.f23663c.accept(t7);
                this.f23670c = bVar2;
                this.f23668a.onSuccess(t7);
                try {
                    qVar.f23666f.run();
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    uq.a.b(th2);
                }
            } catch (Throwable th3) {
                a7.g.P(th3);
                c(th3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(bq.l lVar, fq.b bVar, fq.b bVar2) {
        super(lVar);
        a.c cVar = hq.a.f16138d;
        a.b bVar3 = hq.a.f16137c;
        this.f23662b = cVar;
        this.f23663c = bVar;
        this.f23664d = bVar2;
        this.f23665e = bVar3;
        this.f23666f = bVar3;
        this.f23667i = bVar3;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f23611a.a(new a(kVar, this));
    }
}
