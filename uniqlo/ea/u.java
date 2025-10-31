package ea;

import ea.h;
import java.util.HashMap;

/* compiled from: TransportImpl.java */
/* loaded from: classes.dex */
public final class u<T> implements ba.h<T> {

    /* renamed from: a, reason: collision with root package name */
    public final s f12690a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12691b;

    /* renamed from: c, reason: collision with root package name */
    public final ba.c f12692c;

    /* renamed from: d, reason: collision with root package name */
    public final ba.g<T, byte[]> f12693d;

    /* renamed from: e, reason: collision with root package name */
    public final v f12694e;

    public u(s sVar, String str, ba.c cVar, ba.g<T, byte[]> gVar, v vVar) {
        this.f12690a = sVar;
        this.f12691b = str;
        this.f12692c = cVar;
        this.f12693d = gVar;
        this.f12694e = vVar;
    }

    public final void a(ba.a aVar, ba.j jVar) {
        s sVar = this.f12690a;
        if (sVar != null) {
            String str = this.f12691b;
            if (str != null) {
                ba.g<T, byte[]> gVar = this.f12693d;
                if (gVar != null) {
                    ba.c cVar = this.f12692c;
                    if (cVar != null) {
                        i iVar = new i(sVar, str, aVar, gVar, cVar);
                        w wVar = (w) this.f12694e;
                        wVar.getClass();
                        ba.d<?> dVar = iVar.f12665c;
                        j e10 = iVar.f12663a.e(dVar.d());
                        h.a aVar2 = new h.a();
                        aVar2.f12659f = new HashMap();
                        aVar2.f12657d = Long.valueOf(wVar.f12696a.a());
                        aVar2.f12658e = Long.valueOf(wVar.f12697b.a());
                        aVar2.d(iVar.f12664b);
                        aVar2.c(new m(iVar.f12667e, iVar.f12666d.apply(dVar.c())));
                        aVar2.f12655b = dVar.a();
                        if (dVar.e() != null && dVar.e().a() != null) {
                            aVar2.f12660g = dVar.e().a();
                        }
                        dVar.b();
                        wVar.f12698c.a(jVar, aVar2.b(), e10);
                        return;
                    }
                    throw new NullPointerException("Null encoding");
                }
                throw new NullPointerException("Null transformer");
            }
            throw new NullPointerException("Null transportName");
        }
        throw new NullPointerException("Null transportContext");
    }
}
