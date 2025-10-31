package fh;

/* compiled from: AutoSessionEventEncoder.java */
/* loaded from: classes2.dex */
public final class d implements jf.c<b> {

    /* renamed from: a, reason: collision with root package name */
    public static final d f13871a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final jf.b f13872b = jf.b.a("appId");

    /* renamed from: c, reason: collision with root package name */
    public static final jf.b f13873c = jf.b.a("deviceModel");

    /* renamed from: d, reason: collision with root package name */
    public static final jf.b f13874d = jf.b.a("sessionSdkVersion");

    /* renamed from: e, reason: collision with root package name */
    public static final jf.b f13875e = jf.b.a("osVersion");

    /* renamed from: f, reason: collision with root package name */
    public static final jf.b f13876f = jf.b.a("logEnvironment");

    /* renamed from: g, reason: collision with root package name */
    public static final jf.b f13877g = jf.b.a("androidAppInfo");

    @Override // jf.a
    public final void a(Object obj, jf.d dVar) {
        b bVar = (b) obj;
        jf.d dVar2 = dVar;
        dVar2.e(f13872b, bVar.f13853a);
        dVar2.e(f13873c, bVar.f13854b);
        dVar2.e(f13874d, bVar.f13855c);
        dVar2.e(f13875e, bVar.f13856d);
        dVar2.e(f13876f, bVar.f13857e);
        dVar2.e(f13877g, bVar.f13858f);
    }
}
