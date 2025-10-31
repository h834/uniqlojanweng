package c6;

import x5.a;

/* compiled from: BaseLayer.java */
/* loaded from: classes.dex */
public final class a implements a.InterfaceC0510a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7144a;

    public a(b bVar) {
        this.f7144a = bVar;
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        boolean z10;
        b bVar = this.f7144a;
        if (bVar.f7159p.k() == 1.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 != bVar.f7164v) {
            bVar.f7164v = z10;
            bVar.f7156m.invalidateSelf();
        }
    }
}
