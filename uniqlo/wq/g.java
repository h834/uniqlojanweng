package wq;

import java.util.Objects;

/* compiled from: Maybe.java */
/* loaded from: classes2.dex */
public abstract class g<T> implements i<T> {
    @Override // wq.i
    public final void b(h<? super T> hVar) {
        Objects.requireNonNull(hVar, "observer is null");
        try {
            e(hVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            fe.b.o(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final fr.e c(o oVar) {
        Objects.requireNonNull(oVar, "scheduler is null");
        return new fr.e(this, oVar);
    }

    public final xq.b d(yq.e<? super T> eVar, yq.e<? super Throwable> eVar2, yq.a aVar) {
        Objects.requireNonNull(eVar, "onSuccess is null");
        Objects.requireNonNull(eVar2, "onError is null");
        Objects.requireNonNull(aVar, "onComplete is null");
        fr.b bVar = new fr.b(eVar, eVar2, aVar);
        b(bVar);
        return bVar;
    }

    public abstract void e(h<? super T> hVar);
}
