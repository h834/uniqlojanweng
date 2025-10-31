package lq;

import hq.a;
import io.reactivex.exceptions.CompositeException;
import tq.e;

/* compiled from: FlowableDoOnEach.java */
/* loaded from: classes2.dex */
public final class d<T> extends lq.a<T, T> {

    /* renamed from: c, reason: collision with root package name */
    public final fq.b<? super T> f22760c;

    /* renamed from: d, reason: collision with root package name */
    public final fq.b<? super Throwable> f22761d;

    /* renamed from: e, reason: collision with root package name */
    public final fq.a f22762e;

    /* renamed from: f, reason: collision with root package name */
    public final fq.a f22763f;

    /* compiled from: FlowableDoOnEach.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends rq.a<T, T> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.b<? super T> f22764f;

        /* renamed from: i, reason: collision with root package name */
        public final fq.b<? super Throwable> f22765i;

        /* renamed from: p, reason: collision with root package name */
        public final fq.a f22766p;

        /* renamed from: q, reason: collision with root package name */
        public final fq.a f22767q;

        public a(iq.a<? super T> aVar, fq.b<? super T> bVar, fq.b<? super Throwable> bVar2, fq.a aVar2, fq.a aVar3) {
            super(aVar);
            this.f22764f = bVar;
            this.f22765i = bVar2;
            this.f22766p = aVar2;
            this.f22767q = aVar3;
        }

        @Override // rq.a, qt.b
        public final void a() {
            if (this.f30038d) {
                return;
            }
            try {
                this.f22766p.run();
                this.f30038d = true;
                this.f30035a.a();
                try {
                    this.f22767q.run();
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    uq.a.b(th2);
                }
            } catch (Throwable th3) {
                b(th3);
            }
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f30038d) {
                return;
            }
            int i10 = this.f30039e;
            qt.b bVar = this.f30035a;
            if (i10 != 0) {
                bVar.c(null);
                return;
            }
            try {
                this.f22764f.accept(t7);
                bVar.c(t7);
            } catch (Throwable th2) {
                b(th2);
            }
        }

        @Override // iq.a
        public final boolean e(T t7) {
            if (this.f30038d) {
                return false;
            }
            try {
                this.f22764f.accept(t7);
                return this.f30035a.e(t7);
            } catch (Throwable th2) {
                b(th2);
                return false;
            }
        }

        @Override // rq.a, qt.b
        public final void onError(Throwable th2) {
            qt.b bVar = this.f30035a;
            if (this.f30038d) {
                uq.a.b(th2);
                return;
            }
            boolean z10 = true;
            this.f30038d = true;
            try {
                this.f22765i.accept(th2);
            } catch (Throwable th3) {
                a7.g.P(th3);
                bVar.onError(new CompositeException(th2, th3));
                z10 = false;
            }
            if (z10) {
                bVar.onError(th2);
            }
            try {
                this.f22767q.run();
            } catch (Throwable th4) {
                a7.g.P(th4);
                uq.a.b(th4);
            }
        }

        @Override // iq.j
        public final T poll() {
            fq.b<? super Throwable> bVar = this.f22765i;
            try {
                T poll = this.f30037c.poll();
                fq.a aVar = this.f22767q;
                if (poll != null) {
                    try {
                        this.f22764f.accept(poll);
                    } catch (Throwable th2) {
                        try {
                            a7.g.P(th2);
                            try {
                                bVar.accept(th2);
                                e.a aVar2 = tq.e.f31913a;
                                if (th2 instanceof Exception) {
                                    throw th2;
                                }
                                throw th2;
                            } catch (Throwable th3) {
                                throw new CompositeException(th2, th3);
                            }
                        } finally {
                            aVar.run();
                        }
                    }
                } else if (this.f30039e == 1) {
                    this.f22766p.run();
                }
                return poll;
            } catch (Throwable th4) {
                a7.g.P(th4);
                try {
                    bVar.accept(th4);
                    e.a aVar3 = tq.e.f31913a;
                    if (th4 instanceof Exception) {
                        throw th4;
                    }
                    throw th4;
                } catch (Throwable th5) {
                    throw new CompositeException(th4, th5);
                }
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return f(i10);
        }
    }

    /* compiled from: FlowableDoOnEach.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends rq.b<T, T> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.b<? super T> f22768f;

        /* renamed from: i, reason: collision with root package name */
        public final fq.b<? super Throwable> f22769i;

        /* renamed from: p, reason: collision with root package name */
        public final fq.a f22770p;

        /* renamed from: q, reason: collision with root package name */
        public final fq.a f22771q;

        public b(qt.b<? super T> bVar, fq.b<? super T> bVar2, fq.b<? super Throwable> bVar3, fq.a aVar, fq.a aVar2) {
            super(bVar);
            this.f22768f = bVar2;
            this.f22769i = bVar3;
            this.f22770p = aVar;
            this.f22771q = aVar2;
        }

        @Override // rq.b, qt.b
        public final void a() {
            if (this.f30043d) {
                return;
            }
            try {
                this.f22770p.run();
                this.f30043d = true;
                this.f30040a.a();
                try {
                    this.f22771q.run();
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    uq.a.b(th2);
                }
            } catch (Throwable th3) {
                a7.g.P(th3);
                this.f30041b.cancel();
                onError(th3);
            }
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f30043d) {
                return;
            }
            int i10 = this.f30044e;
            qt.b<? super R> bVar = this.f30040a;
            if (i10 != 0) {
                bVar.c(null);
                return;
            }
            try {
                this.f22768f.accept(t7);
                bVar.c(t7);
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f30041b.cancel();
                onError(th2);
            }
        }

        @Override // rq.b, qt.b
        public final void onError(Throwable th2) {
            qt.b<? super R> bVar = this.f30040a;
            if (this.f30043d) {
                uq.a.b(th2);
                return;
            }
            boolean z10 = true;
            this.f30043d = true;
            try {
                this.f22769i.accept(th2);
            } catch (Throwable th3) {
                a7.g.P(th3);
                bVar.onError(new CompositeException(th2, th3));
                z10 = false;
            }
            if (z10) {
                bVar.onError(th2);
            }
            try {
                this.f22771q.run();
            } catch (Throwable th4) {
                a7.g.P(th4);
                uq.a.b(th4);
            }
        }

        @Override // iq.j
        public final T poll() {
            fq.b<? super Throwable> bVar = this.f22769i;
            try {
                T poll = this.f30042c.poll();
                fq.a aVar = this.f22771q;
                if (poll != null) {
                    try {
                        this.f22768f.accept(poll);
                    } catch (Throwable th2) {
                        try {
                            a7.g.P(th2);
                            try {
                                bVar.accept(th2);
                                e.a aVar2 = tq.e.f31913a;
                                if (th2 instanceof Exception) {
                                    throw th2;
                                }
                                throw th2;
                            } catch (Throwable th3) {
                                throw new CompositeException(th2, th3);
                            }
                        } finally {
                            aVar.run();
                        }
                    }
                } else if (this.f30044e == 1) {
                    this.f22770p.run();
                }
                return poll;
            } catch (Throwable th4) {
                a7.g.P(th4);
                try {
                    bVar.accept(th4);
                    e.a aVar3 = tq.e.f31913a;
                    if (th4 instanceof Exception) {
                        throw th4;
                    }
                    throw th4;
                } catch (Throwable th5) {
                    throw new CompositeException(th4, th5);
                }
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return b(i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(bq.e eVar, ag.v vVar) {
        super(eVar);
        a.c cVar = hq.a.f16138d;
        a.b bVar = hq.a.f16137c;
        this.f22760c = vVar;
        this.f22761d = cVar;
        this.f22762e = bVar;
        this.f22763f = bVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        boolean z10 = bVar instanceof iq.a;
        bq.e<T> eVar = this.f22723b;
        if (z10) {
            eVar.d(new a((iq.a) bVar, this.f22760c, this.f22761d, this.f22762e, this.f22763f));
        } else {
            eVar.d(new b(bVar, this.f22760c, this.f22761d, this.f22762e, this.f22763f));
        }
    }
}
