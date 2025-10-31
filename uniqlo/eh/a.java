package eh;

/* compiled from: AutoRolloutAssignmentEncoder.java */
/* loaded from: classes2.dex */
public final class a implements jf.c<d> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f12950a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final jf.b f12951b = jf.b.a("rolloutId");

    /* renamed from: c, reason: collision with root package name */
    public static final jf.b f12952c = jf.b.a("variantId");

    /* renamed from: d, reason: collision with root package name */
    public static final jf.b f12953d = jf.b.a("parameterKey");

    /* renamed from: e, reason: collision with root package name */
    public static final jf.b f12954e = jf.b.a("parameterValue");

    /* renamed from: f, reason: collision with root package name */
    public static final jf.b f12955f = jf.b.a("templateVersion");

    @Override // jf.a
    public final void a(Object obj, jf.d dVar) {
        d dVar2 = (d) obj;
        jf.d dVar3 = dVar;
        dVar3.e(f12951b, dVar2.c());
        dVar3.e(f12952c, dVar2.e());
        dVar3.e(f12953d, dVar2.a());
        dVar3.e(f12954e, dVar2.b());
        dVar3.b(f12955f, dVar2.d());
    }
}
