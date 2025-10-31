package dr;

/* compiled from: CompletableError.java */
/* loaded from: classes2.dex */
public final class g extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f12277a;

    public g(Throwable th2) {
        this.f12277a = th2;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        zq.c.error(this.f12277a, cVar);
    }
}
