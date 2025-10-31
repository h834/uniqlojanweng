package wf;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b implements wr.a<uf.a> {

    /* renamed from: a, reason: collision with root package name */
    public final g f34212a;

    public b(g gVar) {
        this.f34212a = gVar;
    }

    @Override // wr.a
    public final uf.a get() {
        uf.a d5 = this.f34212a.d();
        if (d5 != null) {
            return d5;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable component method");
    }
}
