package nq;

import ag.p0;
import bq.o;

/* compiled from: ObservableFilter.java */
/* loaded from: classes2.dex */
public final class e<T> extends nq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.d<? super T> f25441b;

    /* compiled from: ObservableFilter.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends jq.a<T, T> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.d<? super T> f25442f;

        public a(o<? super T> oVar, fq.d<? super T> dVar) {
            super(oVar);
            this.f25442f = dVar;
        }

        @Override // bq.o
        public final void c(T t7) {
            int i10 = this.f20510e;
            o<? super R> oVar = this.f20506a;
            if (i10 == 0) {
                try {
                    if (this.f25442f.test(t7)) {
                        oVar.c(t7);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    this.f20507b.dispose();
                    onError(th2);
                    return;
                }
            }
            oVar.c(null);
        }

        @Override // iq.j
        public final T poll() {
            T poll;
            do {
                poll = this.f20508c.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f25442f.test(poll));
            return poll;
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return d(i10);
        }
    }

    public e(j jVar, p0 p0Var) {
        super(jVar);
        this.f25441b = p0Var;
    }

    @Override // bq.m
    public final void e(o<? super T> oVar) {
        this.f25428a.d(new a(oVar, this.f25441b));
    }
}
