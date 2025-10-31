package wf;

import uf.j;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class a implements wr.a<j> {

    /* renamed from: a, reason: collision with root package name */
    public final g f34211a;

    public a(g gVar) {
        this.f34211a = gVar;
    }

    @Override // wr.a
    public final j get() {
        j a10 = this.f34211a.a();
        if (a10 != null) {
            return a10;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable component method");
    }
}
