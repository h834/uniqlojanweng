package ea;

import mf.d;

/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* loaded from: classes.dex */
public final class d implements jf.c<ha.d> {

    /* renamed from: a, reason: collision with root package name */
    public static final d f12634a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final jf.b f12635b = new jf.b("logSource", androidx.activity.b.k(a2.p.o(mf.d.class, new mf.a(1, d.a.DEFAULT))));

    /* renamed from: c, reason: collision with root package name */
    public static final jf.b f12636c = new jf.b("logEventDropped", androidx.activity.b.k(a2.p.o(mf.d.class, new mf.a(2, d.a.DEFAULT))));

    @Override // jf.a
    public final void a(Object obj, jf.d dVar) {
        ha.d dVar2 = (ha.d) obj;
        jf.d dVar3 = dVar;
        dVar3.e(f12635b, dVar2.f15757a);
        dVar3.e(f12636c, dVar2.f15758b);
    }
}
