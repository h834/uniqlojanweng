package c6;

import java.util.List;
import java.util.Locale;

/* compiled from: Layer.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final List<b6.b> f7176a;

    /* renamed from: b, reason: collision with root package name */
    public final u5.c f7177b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7178c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7179d;

    /* renamed from: e, reason: collision with root package name */
    public final a f7180e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7181f;

    /* renamed from: g, reason: collision with root package name */
    public final String f7182g;
    public final List<b6.g> h;

    /* renamed from: i, reason: collision with root package name */
    public final a6.g f7183i;

    /* renamed from: j, reason: collision with root package name */
    public final int f7184j;

    /* renamed from: k, reason: collision with root package name */
    public final int f7185k;

    /* renamed from: l, reason: collision with root package name */
    public final int f7186l;

    /* renamed from: m, reason: collision with root package name */
    public final float f7187m;

    /* renamed from: n, reason: collision with root package name */
    public final float f7188n;

    /* renamed from: o, reason: collision with root package name */
    public final int f7189o;

    /* renamed from: p, reason: collision with root package name */
    public final int f7190p;

    /* renamed from: q, reason: collision with root package name */
    public final a6.d f7191q;

    /* renamed from: r, reason: collision with root package name */
    public final y.c f7192r;

    /* renamed from: s, reason: collision with root package name */
    public final a6.b f7193s;

    /* renamed from: t, reason: collision with root package name */
    public final List<h6.a<Float>> f7194t;
    public final b u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f7195v;

    /* compiled from: Layer.java */
    /* loaded from: classes.dex */
    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* compiled from: Layer.java */
    /* loaded from: classes.dex */
    public enum b {
        NONE,
        ADD,
        INVERT,
        UNKNOWN
    }

    public e(List<b6.b> list, u5.c cVar, String str, long j10, a aVar, long j11, String str2, List<b6.g> list2, a6.g gVar, int i10, int i11, int i12, float f10, float f11, int i13, int i14, a6.d dVar, y.c cVar2, List<h6.a<Float>> list3, b bVar, a6.b bVar2, boolean z10) {
        this.f7176a = list;
        this.f7177b = cVar;
        this.f7178c = str;
        this.f7179d = j10;
        this.f7180e = aVar;
        this.f7181f = j11;
        this.f7182g = str2;
        this.h = list2;
        this.f7183i = gVar;
        this.f7184j = i10;
        this.f7185k = i11;
        this.f7186l = i12;
        this.f7187m = f10;
        this.f7188n = f11;
        this.f7189o = i13;
        this.f7190p = i14;
        this.f7191q = dVar;
        this.f7192r = cVar2;
        this.f7194t = list3;
        this.u = bVar;
        this.f7193s = bVar2;
        this.f7195v = z10;
    }

    public final String a(String str) {
        int i10;
        StringBuilder o10 = a0.a.o(str);
        o10.append(this.f7178c);
        o10.append("\n");
        u5.c cVar = this.f7177b;
        e eVar = (e) cVar.h.e(this.f7181f, null);
        if (eVar != null) {
            o10.append("\t\tParents: ");
            o10.append(eVar.f7178c);
            for (e eVar2 = (e) cVar.h.e(eVar.f7181f, null); eVar2 != null; eVar2 = (e) cVar.h.e(eVar2.f7181f, null)) {
                o10.append("->");
                o10.append(eVar2.f7178c);
            }
            o10.append(str);
            o10.append("\n");
        }
        List<b6.g> list = this.h;
        if (!list.isEmpty()) {
            o10.append(str);
            o10.append("\tMasks: ");
            o10.append(list.size());
            o10.append("\n");
        }
        int i11 = this.f7184j;
        if (i11 != 0 && (i10 = this.f7185k) != 0) {
            o10.append(str);
            o10.append("\tBackground: ");
            o10.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(this.f7186l)));
        }
        List<b6.b> list2 = this.f7176a;
        if (!list2.isEmpty()) {
            o10.append(str);
            o10.append("\tShapes:\n");
            for (b6.b bVar : list2) {
                o10.append(str);
                o10.append("\t\t");
                o10.append(bVar);
                o10.append("\n");
            }
        }
        return o10.toString();
    }

    public final String toString() {
        return a("");
    }
}
