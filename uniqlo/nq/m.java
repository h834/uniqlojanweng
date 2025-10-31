package nq;

import aj.t;
import bq.o;
import java.util.concurrent.Callable;

/* compiled from: ObservableScalarXMap.java */
/* loaded from: classes2.dex */
public final class m<T, R> extends bq.m<R> {

    /* renamed from: a, reason: collision with root package name */
    public final T f25502a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends bq.n<? extends R>> f25503b;

    /* JADX WARN: Multi-variable type inference failed */
    public m(a2.d dVar, Object obj) {
        this.f25502a = obj;
        this.f25503b = dVar;
    }

    @Override // bq.m
    public final void e(o<? super R> oVar) {
        try {
            bq.n<? extends R> apply = this.f25503b.apply(this.f25502a);
            t.Z(apply, "The mapper returned a null ObservableSource");
            bq.n<? extends R> nVar = apply;
            if (nVar instanceof Callable) {
                try {
                    Object call = ((Callable) nVar).call();
                    if (call == null) {
                        gq.c.complete(oVar);
                        return;
                    }
                    l lVar = new l(call, oVar);
                    oVar.b(lVar);
                    lVar.run();
                    return;
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    gq.c.error(th2, oVar);
                    return;
                }
            }
            nVar.d(oVar);
        } catch (Throwable th3) {
            gq.c.error(th3, oVar);
        }
    }
}
