package fh;

/* compiled from: AutoSessionEventEncoder.java */
/* loaded from: classes2.dex */
public final class h implements jf.c<e0> {

    /* renamed from: a, reason: collision with root package name */
    public static final h f13911a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final jf.b f13912b = jf.b.a("sessionId");

    /* renamed from: c, reason: collision with root package name */
    public static final jf.b f13913c = jf.b.a("firstSessionId");

    /* renamed from: d, reason: collision with root package name */
    public static final jf.b f13914d = jf.b.a("sessionIndex");

    /* renamed from: e, reason: collision with root package name */
    public static final jf.b f13915e = jf.b.a("eventTimestampUs");

    /* renamed from: f, reason: collision with root package name */
    public static final jf.b f13916f = jf.b.a("dataCollectionStatus");

    /* renamed from: g, reason: collision with root package name */
    public static final jf.b f13917g = jf.b.a("firebaseInstallationId");
    public static final jf.b h = jf.b.a("firebaseAuthenticationToken");

    @Override // jf.a
    public final void a(Object obj, jf.d dVar) {
        e0 e0Var = (e0) obj;
        jf.d dVar2 = dVar;
        dVar2.e(f13912b, e0Var.f13887a);
        dVar2.e(f13913c, e0Var.f13888b);
        dVar2.d(f13914d, e0Var.f13889c);
        dVar2.b(f13915e, e0Var.f13890d);
        dVar2.e(f13916f, e0Var.f13891e);
        dVar2.e(f13917g, e0Var.f13892f);
        dVar2.e(h, e0Var.f13893g);
    }
}
