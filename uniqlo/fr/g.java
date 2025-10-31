package fr;

import ar.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import wq.i;

/* compiled from: MaybePeek.java */
/* loaded from: classes2.dex */
public final class g<T> extends fr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super xq.b> f14464b;

    /* renamed from: c, reason: collision with root package name */
    public final yq.e<? super T> f14465c;

    /* renamed from: d, reason: collision with root package name */
    public final yq.e<? super Throwable> f14466d;

    /* renamed from: e, reason: collision with root package name */
    public final yq.a f14467e;

    /* renamed from: f, reason: collision with root package name */
    public final yq.a f14468f;

    /* renamed from: i, reason: collision with root package name */
    public final yq.a f14469i;

    /* compiled from: MaybePeek.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.h<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.h<? super T> f14470a;

        /* renamed from: b, reason: collision with root package name */
        public final g<T> f14471b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f14472c;

        public a(wq.h<? super T> hVar, g<T> gVar) {
            this.f14470a = hVar;
            this.f14471b = gVar;
        }

        @Override // wq.h
        public final void a() {
            g<T> gVar = this.f14471b;
            xq.b bVar = this.f14472c;
            zq.b bVar2 = zq.b.DISPOSED;
            if (bVar == bVar2) {
                return;
            }
            try {
                gVar.f14467e.run();
                this.f14472c = bVar2;
                this.f14470a.a();
                try {
                    gVar.f14468f.run();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    rr.a.a(th2);
                }
            } catch (Throwable th3) {
                fe.b.o(th3);
                c(th3);
            }
        }

        @Override // wq.h
        public final void b(xq.b bVar) {
            wq.h<? super T> hVar = this.f14470a;
            if (zq.b.validate(this.f14472c, bVar)) {
                try {
                    this.f14471b.f14464b.accept(bVar);
                    this.f14472c = bVar;
                    hVar.b(this);
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    bVar.dispose();
                    this.f14472c = zq.b.DISPOSED;
                    zq.c.error(th2, hVar);
                }
            }
        }

        public final void c(Throwable th2) {
            g<T> gVar = this.f14471b;
            try {
                gVar.f14466d.accept(th2);
            } catch (Throwable th3) {
                fe.b.o(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f14472c = zq.b.DISPOSED;
            this.f14470a.onError(th2);
            try {
                gVar.f14468f.run();
            } catch (Throwable th4) {
                fe.b.o(th4);
                rr.a.a(th4);
            }
        }

        @Override // xq.b
        public final void dispose() {
            try {
                this.f14471b.f14469i.run();
            } catch (Throwable th2) {
                fe.b.o(th2);
                rr.a.a(th2);
            }
            this.f14472c.dispose();
            this.f14472c = zq.b.DISPOSED;
        }

        @Override // wq.h
        public final void onError(Throwable th2) {
            if (this.f14472c == zq.b.DISPOSED) {
                rr.a.a(th2);
            } else {
                c(th2);
            }
        }

        @Override // wq.h
        public final void onSuccess(T t7) {
            g<T> gVar = this.f14471b;
            xq.b bVar = this.f14472c;
            zq.b bVar2 = zq.b.DISPOSED;
            if (bVar == bVar2) {
                return;
            }
            try {
                gVar.f14465c.accept(t7);
                this.f14472c = bVar2;
                this.f14470a.onSuccess(t7);
                try {
                    gVar.f14468f.run();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    rr.a.a(th2);
                }
            } catch (Throwable th3) {
                fe.b.o(th3);
                c(th3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, yq.e eVar) {
        super(iVar);
        a.i iVar2 = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        this.f14464b = iVar2;
        this.f14465c = eVar;
        this.f14466d = iVar2;
        this.f14467e = hVar;
        this.f14468f = hVar;
        this.f14469i = hVar;
    }

    @Override // wq.g
    public final void e(wq.h<? super T> hVar) {
        this.f14443a.b(new a(hVar, this));
    }
}
