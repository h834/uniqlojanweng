package st;

import io.reactivex.rxjava3.exceptions.CompositeException;
import rt.r;
import rt.z;
import wq.j;
import wq.n;

/* compiled from: CallEnqueueObservable.java */
/* loaded from: classes2.dex */
public final class b<T> extends j<z<T>> {

    /* renamed from: a, reason: collision with root package name */
    public final rt.b<T> f31358a;

    /* compiled from: CallEnqueueObservable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements xq.b, rt.d<T> {

        /* renamed from: a, reason: collision with root package name */
        public final rt.b<?> f31359a;

        /* renamed from: b, reason: collision with root package name */
        public final n<? super z<T>> f31360b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f31361c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f31362d = false;

        public a(rt.b<?> bVar, n<? super z<T>> nVar) {
            this.f31359a = bVar;
            this.f31360b = nVar;
        }

        @Override // rt.d
        public final void a(rt.b<T> bVar, z<T> zVar) {
            if (this.f31361c) {
                return;
            }
            try {
                this.f31360b.c(zVar);
                if (!this.f31361c) {
                    this.f31362d = true;
                    this.f31360b.a();
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                if (this.f31362d) {
                    rr.a.a(th2);
                    return;
                }
                if (!this.f31361c) {
                    try {
                        this.f31360b.onError(th2);
                    } catch (Throwable th3) {
                        fe.b.o(th3);
                        rr.a.a(new CompositeException(th2, th3));
                    }
                }
            }
        }

        @Override // rt.d
        public final void b(rt.b<T> bVar, Throwable th2) {
            if (bVar.h()) {
                return;
            }
            try {
                this.f31360b.onError(th2);
            } catch (Throwable th3) {
                fe.b.o(th3);
                rr.a.a(new CompositeException(th2, th3));
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f31361c = true;
            this.f31359a.cancel();
        }
    }

    public b(r rVar) {
        this.f31358a = rVar;
    }

    @Override // wq.j
    public final void w(n<? super z<T>> nVar) {
        rt.b<T> clone = this.f31358a.clone();
        a aVar = new a(clone, nVar);
        nVar.b(aVar);
        if (!aVar.f31361c) {
            clone.C(aVar);
        }
    }
}
