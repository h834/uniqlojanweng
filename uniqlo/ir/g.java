package ir;

import ar.a;

/* compiled from: SingleError.java */
/* loaded from: classes2.dex */
public final class g<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final yq.l<? extends Throwable> f17476a;

    public g(a.l lVar) {
        this.f17476a = lVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        try {
            Throwable th2 = this.f17476a.get();
            nr.e.b(th2, "Supplier returned a null Throwable.");
            th = th2;
        } catch (Throwable th3) {
            th = th3;
            fe.b.o(th);
        }
        zq.c.error(th, rVar);
    }
}
