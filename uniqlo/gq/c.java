package gq;

import bq.k;
import bq.o;
import bq.r;

/* compiled from: EmptyDisposable.java */
/* loaded from: classes2.dex */
public enum c implements iq.e<Object> {
    INSTANCE,
    NEVER;

    public static void complete(o<?> oVar) {
        oVar.b(INSTANCE);
        oVar.a();
    }

    public static void error(Throwable th2, o<?> oVar) {
        oVar.b(INSTANCE);
        oVar.onError(th2);
    }

    public boolean isDisposed() {
        if (this == INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // iq.j
    public boolean isEmpty() {
        return true;
    }

    @Override // iq.j
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // iq.j
    public Object poll() {
        return null;
    }

    @Override // iq.f
    public int requestFusion(int i10) {
        return i10 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(k<?> kVar) {
        kVar.b(INSTANCE);
        kVar.a();
    }

    public static void error(Throwable th2, bq.c cVar) {
        cVar.b(INSTANCE);
        cVar.onError(th2);
    }

    public static void complete(bq.c cVar) {
        cVar.b(INSTANCE);
        cVar.a();
    }

    public static void error(Throwable th2, r<?> rVar) {
        rVar.b(INSTANCE);
        rVar.onError(th2);
    }

    public static void error(Throwable th2, k<?> kVar) {
        kVar.b(INSTANCE);
        kVar.onError(th2);
    }

    @Override // iq.j
    public void clear() {
    }

    @Override // dq.b
    public void dispose() {
    }
}
