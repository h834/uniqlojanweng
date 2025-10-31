package oq;

import a7.g;
import aj.t;
import bq.q;
import bq.r;
import bq.s;
import hq.a;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import jq.f;

/* compiled from: SingleResumeNext.java */
/* loaded from: classes2.dex */
public final class d<T> extends q<T> {

    /* renamed from: a, reason: collision with root package name */
    public final s<? extends T> f26902a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super Throwable, ? extends s<? extends T>> f26903b;

    /* compiled from: SingleResumeNext.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<dq.b> implements r<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final r<? super T> f26904a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super Throwable, ? extends s<? extends T>> f26905b;

        public a(r<? super T> rVar, fq.c<? super Throwable, ? extends s<? extends T>> cVar) {
            this.f26904a = rVar;
            this.f26905b = cVar;
        }

        @Override // bq.r
        public final void b(dq.b bVar) {
            if (gq.b.setOnce(this, bVar)) {
                this.f26904a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
        }

        @Override // bq.r
        public final void onError(Throwable th2) {
            r<? super T> rVar = this.f26904a;
            try {
                s<? extends T> apply = this.f26905b.apply(th2);
                t.Z(apply, "The nextFunction returned a null SingleSource.");
                apply.c(new f(this, rVar));
            } catch (Throwable th3) {
                g.P(th3);
                rVar.onError(new CompositeException(th2, th3));
            }
        }

        @Override // bq.r
        public final void onSuccess(T t7) {
            this.f26904a.onSuccess(t7);
        }
    }

    public d(s sVar, a.g gVar) {
        this.f26902a = sVar;
        this.f26903b = gVar;
    }

    @Override // bq.q
    public final void e(r<? super T> rVar) {
        this.f26902a.c(new a(rVar, this.f26903b));
    }
}
