package fh;

/* compiled from: AutoSessionEventEncoder.java */
/* loaded from: classes2.dex */
public final class g implements jf.c<x> {

    /* renamed from: a, reason: collision with root package name */
    public static final g f13901a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final jf.b f13902b = jf.b.a("eventType");

    /* renamed from: c, reason: collision with root package name */
    public static final jf.b f13903c = jf.b.a("sessionData");

    /* renamed from: d, reason: collision with root package name */
    public static final jf.b f13904d = jf.b.a("applicationInfo");

    @Override // jf.a
    public final void a(Object obj, jf.d dVar) {
        x xVar = (x) obj;
        jf.d dVar2 = dVar;
        dVar2.e(f13902b, xVar.f13981a);
        dVar2.e(f13903c, xVar.f13982b);
        dVar2.e(f13904d, xVar.f13983c);
    }
}
