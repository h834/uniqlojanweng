package lq;

import com.google.protobuf.w;
import java.util.Iterator;

/* compiled from: FlowableFromIterable.java */
/* loaded from: classes2.dex */
public final class m<T> extends bq.e<T> {

    /* renamed from: b, reason: collision with root package name */
    public final Iterable<? extends T> f22856b;

    /* compiled from: FlowableFromIterable.java */
    /* loaded from: classes2.dex */
    public static abstract class a<T> extends sq.b<T> {

        /* renamed from: a, reason: collision with root package name */
        public Iterator<? extends T> f22857a;

        /* renamed from: b, reason: collision with root package name */
        public volatile boolean f22858b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f22859c;

        public a(Iterator<? extends T> it) {
            this.f22857a = it;
        }

        public abstract void a();

        public abstract void b(long j10);

        @Override // qt.c
        public final void cancel() {
            this.f22858b = true;
        }

        @Override // iq.j
        public final void clear() {
            this.f22857a = null;
        }

        @Override // iq.j
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.f22857a;
            if (it != null && it.hasNext()) {
                return false;
            }
            return true;
        }

        @Override // iq.j
        public final T poll() {
            Iterator<? extends T> it = this.f22857a;
            if (it == null) {
                return null;
            }
            if (!this.f22859c) {
                this.f22859c = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.f22857a.next();
            aj.t.Z(next, "Iterator.next() returned a null value");
            return next;
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10) && fe.b.d(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j10);
                }
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return i10 & 1;
        }
    }

    /* compiled from: FlowableFromIterable.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends a<T> {

        /* renamed from: d, reason: collision with root package name */
        public final iq.a<? super T> f22860d;

        public b(iq.a<? super T> aVar, Iterator<? extends T> it) {
            super(it);
            this.f22860d = aVar;
        }

        @Override // lq.m.a
        public final void a() {
            Iterator<? extends T> it = this.f22857a;
            iq.a<? super T> aVar = this.f22860d;
            while (!this.f22858b) {
                try {
                    T next = it.next();
                    if (this.f22858b) {
                        return;
                    }
                    if (next == null) {
                        aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    aVar.e(next);
                    if (this.f22858b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (!this.f22858b) {
                                aVar.a();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        aVar.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    a7.g.P(th3);
                    aVar.onError(th3);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x005b, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // lq.m.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(long j10) {
            Iterator<? extends T> it = this.f22857a;
            iq.a<? super T> aVar = this.f22860d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 != j10) {
                        if (this.f22858b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f22858b) {
                                return;
                            }
                            if (next == null) {
                                aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean e10 = aVar.e(next);
                            if (this.f22858b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (!this.f22858b) {
                                        aVar.a();
                                        return;
                                    }
                                    return;
                                } else if (e10) {
                                    j11++;
                                }
                            } catch (Throwable th2) {
                                a7.g.P(th2);
                                aVar.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            a7.g.P(th3);
                            aVar.onError(th3);
                            return;
                        }
                    } else {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    }
                }
            } while (j10 != 0);
        }
    }

    /* compiled from: FlowableFromIterable.java */
    /* loaded from: classes2.dex */
    public static final class c<T> extends a<T> {

        /* renamed from: d, reason: collision with root package name */
        public final qt.b<? super T> f22861d;

        public c(qt.b<? super T> bVar, Iterator<? extends T> it) {
            super(it);
            this.f22861d = bVar;
        }

        @Override // lq.m.a
        public final void a() {
            Iterator<? extends T> it = this.f22857a;
            qt.b<? super T> bVar = this.f22861d;
            while (!this.f22858b) {
                try {
                    T next = it.next();
                    if (this.f22858b) {
                        return;
                    }
                    if (next == null) {
                        bVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    bVar.c(next);
                    if (this.f22858b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (!this.f22858b) {
                                bVar.a();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        bVar.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    a7.g.P(th3);
                    bVar.onError(th3);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0058, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // lq.m.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(long j10) {
            Iterator<? extends T> it = this.f22857a;
            qt.b<? super T> bVar = this.f22861d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 != j10) {
                        if (this.f22858b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f22858b) {
                                return;
                            }
                            if (next == null) {
                                bVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            bVar.c(next);
                            if (this.f22858b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (!this.f22858b) {
                                        bVar.a();
                                        return;
                                    }
                                    return;
                                }
                                j11++;
                            } catch (Throwable th2) {
                                a7.g.P(th2);
                                bVar.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            a7.g.P(th3);
                            bVar.onError(th3);
                            return;
                        }
                    } else {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    }
                }
            } while (j10 != 0);
        }
    }

    public m(w.e eVar) {
        this.f22856b = eVar;
    }

    public static <T> void f(qt.b<? super T> bVar, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                sq.d.complete(bVar);
            } else if (bVar instanceof iq.a) {
                bVar.d(new b((iq.a) bVar, it));
            } else {
                bVar.d(new c(bVar, it));
            }
        } catch (Throwable th2) {
            a7.g.P(th2);
            sq.d.error(th2, bVar);
        }
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        try {
            f(bVar, this.f22856b.iterator());
        } catch (Throwable th2) {
            a7.g.P(th2);
            sq.d.error(th2, bVar);
        }
    }
}
