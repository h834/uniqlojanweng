package hr;

import java.util.Objects;

/* compiled from: ObservableMap.java */
/* loaded from: classes2.dex */
public final class f0<T, U> extends hr.a<T, U> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends U> f16247b;

    /* compiled from: ObservableMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends cr.a<T, U> {

        /* renamed from: f, reason: collision with root package name */
        public final yq.j<? super T, ? extends U> f16248f;

        public a(wq.n<? super U> nVar, yq.j<? super T, ? extends U> jVar) {
            super(nVar);
            this.f16248f = jVar;
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f11248d) {
                return;
            }
            int i10 = this.f11249e;
            wq.n<? super R> nVar = this.f11245a;
            if (i10 != 0) {
                nVar.c(null);
                return;
            }
            try {
                U apply = this.f16248f.apply(t7);
                Objects.requireNonNull(apply, "The mapper function returned a null value.");
                nVar.c(apply);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f11246b.dispose();
                onError(th2);
            }
        }

        @Override // br.f
        public final U poll() {
            T poll = this.f11247c.poll();
            if (poll != null) {
                U apply = this.f16248f.apply(poll);
                Objects.requireNonNull(apply, "The mapper function returned a null value.");
                return apply;
            }
            return null;
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            return d(i10);
        }
    }

    public f0(wq.m<T> mVar, yq.j<? super T, ? extends U> jVar) {
        super(mVar);
        this.f16247b = jVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super U> nVar) {
        this.f16145a.d(new a(nVar, this.f16247b));
    }
}
