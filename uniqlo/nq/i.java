package nq;

import aj.t;
import bq.o;
import java.util.Iterator;

/* compiled from: ObservableFromIterable.java */
/* loaded from: classes2.dex */
public final class i<T> extends bq.m<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Iterable<? extends T> f25490a;

    /* compiled from: ObservableFromIterable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends jq.c<T> {

        /* renamed from: a, reason: collision with root package name */
        public final o<? super T> f25491a;

        /* renamed from: b, reason: collision with root package name */
        public final Iterator<? extends T> f25492b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f25493c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f25494d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f25495e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f25496f;

        public a(o<? super T> oVar, Iterator<? extends T> it) {
            this.f25491a = oVar;
            this.f25492b = it;
        }

        @Override // iq.j
        public final void clear() {
            this.f25495e = true;
        }

        @Override // dq.b
        public final void dispose() {
            this.f25493c = true;
        }

        @Override // iq.j
        public final boolean isEmpty() {
            return this.f25495e;
        }

        @Override // iq.j
        public final T poll() {
            if (this.f25495e) {
                return null;
            }
            boolean z10 = this.f25496f;
            Iterator<? extends T> it = this.f25492b;
            if (z10) {
                if (!it.hasNext()) {
                    this.f25495e = true;
                    return null;
                }
            } else {
                this.f25496f = true;
            }
            T next = it.next();
            t.Z(next, "The iterator returned a null value");
            return next;
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            if ((i10 & 1) != 0) {
                this.f25494d = true;
                return 1;
            }
            return 0;
        }
    }

    public i(Iterable<? extends T> iterable) {
        this.f25490a = iterable;
    }

    @Override // bq.m
    public final void e(o<? super T> oVar) {
        try {
            Iterator<? extends T> it = this.f25490a.iterator();
            try {
                if (!it.hasNext()) {
                    gq.c.complete(oVar);
                    return;
                }
                a aVar = new a(oVar, it);
                oVar.b(aVar);
                if (aVar.f25494d) {
                    return;
                }
                while (!aVar.f25493c) {
                    try {
                        T next = aVar.f25492b.next();
                        t.Z(next, "The iterator returned a null value");
                        aVar.f25491a.c(next);
                        if (!aVar.f25493c) {
                            try {
                                if (!aVar.f25492b.hasNext()) {
                                    if (!aVar.f25493c) {
                                        aVar.f25491a.a();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th2) {
                                a7.g.P(th2);
                                aVar.f25491a.onError(th2);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th3) {
                        a7.g.P(th3);
                        aVar.f25491a.onError(th3);
                        return;
                    }
                }
            } catch (Throwable th4) {
                a7.g.P(th4);
                gq.c.error(th4, oVar);
            }
        } catch (Throwable th5) {
            a7.g.P(th5);
            gq.c.error(th5, oVar);
        }
    }
}
