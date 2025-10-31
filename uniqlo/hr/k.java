package hr;

import ar.b;
import java.util.Objects;

/* compiled from: ObservableDistinctUntilChanged.java */
/* loaded from: classes2.dex */
public final class k<T, K> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, K> f16335b;

    /* renamed from: c, reason: collision with root package name */
    public final yq.c<? super K, ? super K> f16336c;

    /* compiled from: ObservableDistinctUntilChanged.java */
    /* loaded from: classes2.dex */
    public static final class a<T, K> extends cr.a<T, T> {

        /* renamed from: f, reason: collision with root package name */
        public final yq.j<? super T, K> f16337f;

        /* renamed from: i, reason: collision with root package name */
        public final yq.c<? super K, ? super K> f16338i;

        /* renamed from: p, reason: collision with root package name */
        public K f16339p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f16340q;

        public a(wq.n<? super T> nVar, yq.j<? super T, K> jVar, yq.c<? super K, ? super K> cVar) {
            super(nVar);
            this.f16337f = jVar;
            this.f16338i = cVar;
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f11248d) {
                return;
            }
            int i10 = this.f11249e;
            wq.n<? super R> nVar = this.f11245a;
            if (i10 != 0) {
                nVar.c(t7);
                return;
            }
            try {
                K apply = this.f16337f.apply(t7);
                if (this.f16340q) {
                    yq.c<? super K, ? super K> cVar = this.f16338i;
                    K k10 = this.f16339p;
                    ((b.a) cVar).getClass();
                    boolean equals = Objects.equals(k10, apply);
                    this.f16339p = apply;
                    if (equals) {
                        return;
                    }
                } else {
                    this.f16340q = true;
                    this.f16339p = apply;
                }
                nVar.c(t7);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f11246b.dispose();
                onError(th2);
            }
        }

        @Override // br.f
        public final T poll() {
            while (true) {
                T poll = this.f11247c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f16337f.apply(poll);
                if (!this.f16340q) {
                    this.f16340q = true;
                    this.f16339p = apply;
                    return poll;
                }
                K k10 = this.f16339p;
                ((b.a) this.f16338i).getClass();
                if (!Objects.equals(k10, apply)) {
                    this.f16339p = apply;
                    return poll;
                }
                this.f16339p = apply;
            }
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            return d(i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(wq.m mVar, yq.j jVar) {
        super(mVar);
        b.a aVar = ar.b.f6240a;
        this.f16335b = jVar;
        this.f16336c = aVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16335b, this.f16336c));
    }
}
