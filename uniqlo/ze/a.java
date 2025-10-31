package ze;

/* compiled from: AutoRolloutAssignmentEncoder.java */
/* loaded from: classes2.dex */
public final class a implements jf.c<j> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f38315a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final jf.b f38316b = jf.b.a("rolloutId");

    /* renamed from: c, reason: collision with root package name */
    public static final jf.b f38317c = jf.b.a("parameterKey");

    /* renamed from: d, reason: collision with root package name */
    public static final jf.b f38318d = jf.b.a("parameterValue");

    /* renamed from: e, reason: collision with root package name */
    public static final jf.b f38319e = jf.b.a("variantId");

    /* renamed from: f, reason: collision with root package name */
    public static final jf.b f38320f = jf.b.a("templateVersion");

    @Override // jf.a
    public final void a(Object obj, jf.d dVar) {
        j jVar = (j) obj;
        jf.d dVar2 = dVar;
        dVar2.e(f38316b, jVar.c());
        dVar2.e(f38317c, jVar.a());
        dVar2.e(f38318d, jVar.b());
        dVar2.e(f38319e, jVar.e());
        dVar2.b(f38320f, jVar.d());
    }
}
