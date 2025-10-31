package nq;

import aj.t;
import bq.o;

/* compiled from: ObservableMap.java */
/* loaded from: classes2.dex */
public final class k<T, U> extends nq.a<T, U> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends U> f25498b;

    /* compiled from: ObservableMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends jq.a<T, U> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.c<? super T, ? extends U> f25499f;

        public a(o<? super U> oVar, fq.c<? super T, ? extends U> cVar) {
            super(oVar);
            this.f25499f = cVar;
        }

        @Override // bq.o
        public final void c(T t7) {
            if (this.f20509d) {
                return;
            }
            int i10 = this.f20510e;
            o<? super R> oVar = this.f20506a;
            if (i10 != 0) {
                oVar.c(null);
                return;
            }
            try {
                U apply = this.f25499f.apply(t7);
                t.Z(apply, "The mapper function returned a null value.");
                oVar.c(apply);
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f20507b.dispose();
                onError(th2);
            }
        }

        @Override // iq.j
        public final U poll() {
            T poll = this.f20508c.poll();
            if (poll != null) {
                U apply = this.f25499f.apply(poll);
                t.Z(apply, "The mapper function returned a null value.");
                return apply;
            }
            return null;
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return d(i10);
        }
    }

    public k(bq.n<T> nVar, fq.c<? super T, ? extends U> cVar) {
        super(nVar);
        this.f25498b = cVar;
    }

    @Override // bq.m
    public final void e(o<? super U> oVar) {
        this.f25428a.d(new a(oVar, this.f25498b));
    }
}
