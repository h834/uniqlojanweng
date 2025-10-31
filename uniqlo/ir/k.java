package ir;

import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: SingleFromCallable.java */
/* loaded from: classes2.dex */
public final class k<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Callable<? extends T> f17495a;

    public k(Callable<? extends T> callable) {
        this.f17495a = callable;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        xq.d empty = xq.b.empty();
        rVar.b(empty);
        if (empty.a()) {
            return;
        }
        try {
            T call = this.f17495a.call();
            Objects.requireNonNull(call, "The callable returned a null value");
            if (!empty.a()) {
                rVar.onSuccess(call);
            }
        } catch (Throwable th2) {
            fe.b.o(th2);
            if (!empty.a()) {
                rVar.onError(th2);
            } else {
                rr.a.a(th2);
            }
        }
    }
}
