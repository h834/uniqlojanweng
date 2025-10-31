package sq;

/* compiled from: EmptySubscription.java */
/* loaded from: classes2.dex */
public enum d implements iq.g<Object> {
    INSTANCE;

    public static void complete(qt.b<?> bVar) {
        bVar.d(INSTANCE);
        bVar.a();
    }

    public static void error(Throwable th2, qt.b<?> bVar) {
        bVar.d(INSTANCE);
        bVar.onError(th2);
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

    @Override // qt.c
    public void request(long j10) {
        g.validate(j10);
    }

    @Override // iq.f
    public int requestFusion(int i10) {
        return i10 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // qt.c
    public void cancel() {
    }

    @Override // iq.j
    public void clear() {
    }
}
