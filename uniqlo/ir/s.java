package ir;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleResumeNext.java */
/* loaded from: classes2.dex */
public final class s<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T> f17518a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super Throwable, ? extends wq.t<? extends T>> f17519b;

    /* compiled from: SingleResumeNext.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.r<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17520a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super Throwable, ? extends wq.t<? extends T>> f17521b;

        public a(wq.r<? super T> rVar, yq.j<? super Throwable, ? extends wq.t<? extends T>> jVar) {
            this.f17520a = rVar;
            this.f17521b = jVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f17520a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            wq.r<? super T> rVar = this.f17520a;
            try {
                wq.t<? extends T> apply = this.f17521b.apply(th2);
                Objects.requireNonNull(apply, "The nextFunction returned a null SingleSource.");
                apply.c(new cr.m(this, rVar));
            } catch (Throwable th3) {
                fe.b.o(th3);
                rVar.onError(new CompositeException(th2, th3));
            }
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f17520a.onSuccess(t7);
        }
    }

    public s(wq.t<? extends T> tVar, yq.j<? super Throwable, ? extends wq.t<? extends T>> jVar) {
        this.f17518a = tVar;
        this.f17519b = jVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17518a.c(new a(rVar, this.f17519b));
    }
}
