package jh;

/* compiled from: TypeAdapter.java */
/* loaded from: classes2.dex */
public final class v extends w<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f18059a;

    public v(w wVar) {
        this.f18059a = wVar;
    }

    @Override // jh.w
    public final Object a(ph.a aVar) {
        if (aVar.O0() == ph.b.NULL) {
            aVar.K0();
            return null;
        }
        return this.f18059a.a(aVar);
    }

    @Override // jh.w
    public final void b(ph.c cVar, Object obj) {
        if (obj == null) {
            cVar.m0();
        } else {
            this.f18059a.b(cVar, obj);
        }
    }
}
