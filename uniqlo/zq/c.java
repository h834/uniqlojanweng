package zq;

import wq.h;
import wq.n;
import wq.r;

/* compiled from: EmptyDisposable.java */
/* loaded from: classes2.dex */
public enum c implements br.b<Object> {
    INSTANCE,
    NEVER;

    public static void complete(n<?> nVar) {
        nVar.b(INSTANCE);
        nVar.a();
    }

    public static void error(Throwable th2, n<?> nVar) {
        nVar.b(INSTANCE);
        nVar.onError(th2);
    }

    public boolean isDisposed() {
        if (this == INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // br.f
    public boolean isEmpty() {
        return true;
    }

    @Override // br.f
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // br.f
    public Object poll() {
        return null;
    }

    @Override // br.c
    public int requestFusion(int i10) {
        return i10 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(h<?> hVar) {
        hVar.b(INSTANCE);
        hVar.a();
    }

    public static void error(Throwable th2, wq.c cVar) {
        cVar.b(INSTANCE);
        cVar.onError(th2);
    }

    public static void complete(wq.c cVar) {
        cVar.b(INSTANCE);
        cVar.a();
    }

    public static void error(Throwable th2, r<?> rVar) {
        rVar.b(INSTANCE);
        rVar.onError(th2);
    }

    public static void error(Throwable th2, h<?> hVar) {
        hVar.b(INSTANCE);
        hVar.onError(th2);
    }

    @Override // br.f
    public void clear() {
    }

    @Override // xq.b
    public void dispose() {
    }
}
