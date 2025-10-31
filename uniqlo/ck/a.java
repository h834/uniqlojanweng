package ck;

import a2.p;
import com.fastretailing.data.cms.entity.CmsLayoutType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import ms.j;
import org.jetbrains.annotations.NotNull;
import sk.b1;
import sk.c1;
import sk.i2;
import sk.j2;
import sk.k0;
import sk.k1;
import sk.m;
import sk.n;
import sk.o;
import sk.o0;
import sk.p0;
import sk.q0;
import sk.r0;
import sk.s0;
import sk.t;
import sk.v;
import sk.w;
import sk.x0;
import sk.z0;
import u7.f;
import u7.g;
import w7.x;
import zr.b0;
import zr.o;
import zr.q;
import zr.z;

/* compiled from: CmsErMapperNormal.kt */
/* loaded from: classes2.dex */
public final class a implements x<w, u7.a> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k7.b f7443a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f7444b;

    /* renamed from: c, reason: collision with root package name */
    public int f7445c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f7446d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f7447e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f7448f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final yr.d f7449g;

    /* compiled from: CmsErMapperNormal.kt */
    /* renamed from: ck.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0089a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7450a;

        static {
            int[] iArr = new int[CmsLayoutType.values().length];
            try {
                iArr[CmsLayoutType.VIDEO_INLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsLayoutType.IMAGE_ER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7450a = iArr;
        }
    }

    /* compiled from: CmsErMapperNormal.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a.this.f7443a.f();
            return "https://";
        }
    }

    /* compiled from: CmsErMapperNormal.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f7444b.getLocale();
        }
    }

    /* compiled from: CmsErMapperNormal.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f7443a.d();
        }
    }

    /* compiled from: CmsErMapperNormal.kt */
    /* loaded from: classes2.dex */
    public static final class e extends j implements Function0<String> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f7443a.f20611b;
        }
    }

    public a(@NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f7443a = endpoint;
        this.f7444b = apiParameter;
        this.f7446d = yr.e.a(new b());
        this.f7447e = yr.e.a(new d());
        this.f7448f = yr.e.a(new e());
        this.f7449g = yr.e.a(new c());
    }

    @Override // w7.x
    @NotNull
    public final List<w> b(@NotNull List<? extends u7.a> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends u7.a> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((u7.a) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        u7.a entity = (u7.a) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(a(entity));
    }

    public final String d(String str) {
        StringBuilder m4;
        if (n.p(str, "/")) {
            m4 = a0.a.o(e());
        } else {
            m4 = p.m(e(), "/");
        }
        m4.append(str);
        return m4.toString();
    }

    public final String e() {
        return ((String) this.f7447e.getValue()) + "/" + ((String) this.f7448f.getValue()) + "/" + ((String) this.f7449g.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ce  */
    @Override // w7.x
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w a(@NotNull u7.a entity) {
        List<u7.e> list;
        ArrayList arrayList;
        ArrayList arrayList2;
        u7.e eVar;
        u7.d dVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it;
        List<u7.d> list2;
        Iterator it2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Iterator it3;
        List<u7.d> list3;
        f fVar;
        m k1Var;
        String str6;
        String str7;
        b1 b1Var;
        List<g> l10;
        ArrayList arrayList7;
        String w10;
        p0 p0Var;
        int colorRes;
        String s10;
        String h;
        sk.o oVar;
        int colorRes2;
        String n10;
        String str8;
        String o10;
        c1 c1Var;
        int colorRes3;
        String c10;
        String str9;
        String d5;
        o0 o0Var;
        int colorRes4;
        int length;
        int i10;
        q0 q0Var;
        String t7;
        String str10;
        String g4;
        sk.n nVar;
        sk.n nVar2;
        int i11;
        String str11;
        f fVar2;
        int i12;
        String str12;
        String str13;
        String str14;
        boolean z10;
        String str15;
        int i13;
        boolean a10;
        boolean a11;
        String str16;
        Intrinsics.checkNotNullParameter(entity, "entity");
        HashMap hashMap = new HashMap();
        u7.b a12 = entity.a();
        if (a12 != null) {
            list = a12.a();
        } else {
            list = null;
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        if (list != null && (eVar = (u7.e) z.v(list)) != null) {
            List<u7.d> c11 = eVar.c();
            List<f> a13 = eVar.a();
            if (a13 != null) {
                Iterator it4 = a13.iterator();
                int i14 = -1;
                while (it4.hasNext()) {
                    f fVar3 = (f) it4.next();
                    int i15 = 1;
                    i14++;
                    if (c11 != null) {
                        dVar = (u7.d) z.w(i14, c11);
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        str = dVar.c();
                    } else {
                        str = null;
                    }
                    if (dVar != null) {
                        str2 = dVar.e();
                    } else {
                        str2 = null;
                    }
                    if (dVar != null) {
                        str3 = dVar.d();
                    } else {
                        str3 = null;
                    }
                    if (dVar != null) {
                        str4 = dVar.a();
                    } else {
                        str4 = null;
                    }
                    if (dVar != null) {
                        str5 = dVar.b();
                    } else {
                        str5 = null;
                    }
                    arrayList9.add(new t(str, str2, str3, str4, str5));
                    if (fVar3.y() == CmsLayoutType.VERTICAL_SCROLL_ER) {
                        ArrayList arrayList10 = new ArrayList();
                        List<f> b9 = fVar3.b();
                        if (b9 != null) {
                            Iterator it5 = b9.iterator();
                            while (it5.hasNext()) {
                                f fVar4 = (f) it5.next();
                                List<f> b10 = fVar4.b();
                                if (b10 != null && (fVar = (f) z.v(b10)) != null && fVar.y() == CmsLayoutType.MEDIA_BANNER_ER) {
                                    this.f7445c += i15;
                                    if (lj.o0.f(fVar4.z())) {
                                        String z11 = fVar4.z();
                                        if (z11 == null) {
                                            str15 = "";
                                        } else {
                                            str15 = z11;
                                        }
                                        if (str15.length() == 0) {
                                            i13 = i15;
                                        } else {
                                            i13 = 0;
                                        }
                                        if (i13 != 0) {
                                            it2 = it5;
                                            it3 = it4;
                                            z11 = "";
                                        } else {
                                            String str17 = str15;
                                            if (Intrinsics.a(str17, "/")) {
                                                it2 = it5;
                                                a10 = true;
                                            } else {
                                                it2 = it5;
                                                a10 = Intrinsics.a(str17, e());
                                            }
                                            if (a10) {
                                                it3 = it4;
                                                a11 = true;
                                            } else {
                                                it3 = it4;
                                                a11 = Intrinsics.a(str17, e() + "/");
                                            }
                                            if (a11) {
                                                z11 = d("/app/home");
                                            } else if (!n.p(str17, (String) this.f7446d.getValue())) {
                                                z11 = d(str17);
                                            }
                                        }
                                        if (z11 == null) {
                                            str16 = "";
                                        } else {
                                            str16 = z11;
                                        }
                                        k1Var = new sk.d(new m.a(null, fVar4.v(), null, str16, fVar4.i(), fVar4.j(), 87));
                                    } else {
                                        it2 = it5;
                                        it3 = it4;
                                        k1Var = new k1();
                                    }
                                    m mVar = k1Var;
                                    String x10 = fVar.x();
                                    if (x10 != null) {
                                        str6 = n.n(x10, "\\n", "");
                                    } else {
                                        str6 = null;
                                    }
                                    String e10 = fVar.e();
                                    if (e10 != null) {
                                        str7 = n.n(e10, "\\n", "");
                                    } else {
                                        str7 = null;
                                    }
                                    List<f> b11 = fVar.b();
                                    if (b11 != null && (fVar2 = (f) z.v(b11)) != null) {
                                        CmsLayoutType y10 = fVar2.y();
                                        if (y10 == null) {
                                            i12 = -1;
                                        } else {
                                            i12 = C0089a.f7450a[y10.ordinal()];
                                        }
                                        if (i12 != 1) {
                                            if (i12 == 2) {
                                                String a14 = lj.o0.a(fVar2.u());
                                                if (a14 == null) {
                                                    a14 = "";
                                                }
                                                String a15 = fVar2.a();
                                                if (a15 == null) {
                                                    a15 = "";
                                                }
                                                b1Var = new sk.z(a14, a15, fVar2.C(), fVar2.k());
                                            }
                                        } else {
                                            String a16 = lj.o0.a(fVar2.p());
                                            if (a16 == null) {
                                                str12 = "";
                                            } else {
                                                str12 = a16;
                                            }
                                            String a17 = lj.o0.a(fVar2.B());
                                            if (a17 == null) {
                                                str13 = "";
                                            } else {
                                                str13 = a17;
                                            }
                                            String a18 = fVar2.a();
                                            if (a18 == null) {
                                                str14 = "";
                                            } else {
                                                str14 = a18;
                                            }
                                            Boolean m4 = fVar2.m();
                                            if (m4 != null) {
                                                z10 = m4.booleanValue();
                                            } else {
                                                z10 = false;
                                            }
                                            b1Var = new j2(str12, str13, str14, z10, fVar2.C(), fVar2.k(), 192);
                                        }
                                        i2 i2Var = new i2(b1Var);
                                        l10 = fVar.l();
                                        if (l10 == null) {
                                            List<g> list4 = l10;
                                            ArrayList arrayList11 = new ArrayList(q.i(list4));
                                            for (g gVar : list4) {
                                                String a19 = lj.o0.a(gVar.b());
                                                List<u7.d> list5 = c11;
                                                if (a19 == null) {
                                                    str11 = "";
                                                } else {
                                                    str11 = a19;
                                                }
                                                arrayList11.add(new k0(str11, gVar.a()));
                                                c11 = list5;
                                            }
                                            list3 = c11;
                                            arrayList7 = arrayList11;
                                        } else {
                                            list3 = c11;
                                            arrayList7 = null;
                                        }
                                        p0.a aVar = p0.Companion;
                                        w10 = fVar.w();
                                        aVar.getClass();
                                        p0Var = p0.BLACK;
                                        if (!Intrinsics.a(w10, p0Var.getColor())) {
                                            colorRes = p0Var.getColorRes();
                                        } else {
                                            colorRes = p0.WHITE.getColorRes();
                                        }
                                        String r10 = fVar.r();
                                        String q10 = fVar.q();
                                        x0.a aVar2 = x0.Companion;
                                        s10 = fVar.s();
                                        if (s10 == null) {
                                            s10 = "";
                                        }
                                        aVar2.getClass();
                                        int a20 = x0.a.a(s10);
                                        String f10 = fVar.f();
                                        o.a aVar3 = sk.o.Companion;
                                        h = fVar.h();
                                        if (h == null) {
                                            h = "";
                                        }
                                        aVar3.getClass();
                                        oVar = sk.o.BLACK;
                                        if (!Intrinsics.a(h, oVar.getColor())) {
                                            colorRes2 = oVar.getColorRes();
                                        } else {
                                            colorRes2 = sk.o.WHITE.getColorRes();
                                        }
                                        n10 = fVar.n();
                                        if (n10 != null) {
                                            str8 = "";
                                        } else {
                                            str8 = n10;
                                        }
                                        c1.a aVar4 = c1.Companion;
                                        o10 = fVar.o();
                                        if (o10 == null) {
                                            o10 = "";
                                        }
                                        aVar4.getClass();
                                        c1Var = c1.BLACK;
                                        arrayList6 = arrayList9;
                                        if (!Intrinsics.a(o10, c1Var.getColor())) {
                                            colorRes3 = c1Var.getColorRes();
                                        } else {
                                            colorRes3 = c1.WHITE.getColorRes();
                                        }
                                        c10 = fVar.c();
                                        if (c10 == null) {
                                            str9 = n.n(c10, "\\n", "");
                                        } else {
                                            str9 = null;
                                        }
                                        o0.a aVar5 = o0.Companion;
                                        d5 = fVar.d();
                                        aVar5.getClass();
                                        o0Var = o0.BLACK;
                                        if (!Intrinsics.a(d5, o0Var.getColor())) {
                                            colorRes4 = o0Var.getColorRes();
                                        } else {
                                            colorRes4 = o0.WHITE.getColorRes();
                                        }
                                        q0.a aVar6 = q0.Companion;
                                        String A = fVar.A();
                                        aVar6.getClass();
                                        q0[] values = q0.values();
                                        length = values.length;
                                        arrayList5 = arrayList8;
                                        i10 = 0;
                                        while (true) {
                                            if (i10 >= length) {
                                                q0 q0Var2 = values[i10];
                                                i11 = length;
                                                if (Intrinsics.a(q0Var2.getType(), A)) {
                                                    q0Var = q0Var2;
                                                    break;
                                                }
                                                i10++;
                                                length = i11;
                                            } else {
                                                q0Var = null;
                                                break;
                                            }
                                        }
                                        t7 = fVar.t();
                                        if (t7 != null) {
                                            str10 = "";
                                        } else {
                                            str10 = t7;
                                        }
                                        n.a aVar7 = sk.n.Companion;
                                        g4 = fVar.g();
                                        aVar7.getClass();
                                        nVar = sk.n.LEFT;
                                        if (!Intrinsics.a(g4, nVar.getDualPriceOriginalAlignment())) {
                                            sk.n nVar3 = sk.n.RIGHT;
                                            if (Intrinsics.a(g4, nVar3.getDualPriceOriginalAlignment())) {
                                                nVar2 = nVar3;
                                                arrayList10.add(new r0(i2Var, str6, str7, r10, q10, Integer.valueOf(a20), f10, Integer.valueOf(colorRes2), Integer.valueOf(colorRes), str8, Integer.valueOf(colorRes3), str9, Integer.valueOf(colorRes4), arrayList7, q0Var, mVar, str10, nVar2));
                                            }
                                        }
                                        nVar2 = nVar;
                                        arrayList10.add(new r0(i2Var, str6, str7, r10, q10, Integer.valueOf(a20), f10, Integer.valueOf(colorRes2), Integer.valueOf(colorRes), str8, Integer.valueOf(colorRes3), str9, Integer.valueOf(colorRes4), arrayList7, q0Var, mVar, str10, nVar2));
                                    }
                                    b1Var = null;
                                    i2 i2Var2 = new i2(b1Var);
                                    l10 = fVar.l();
                                    if (l10 == null) {
                                    }
                                    p0.a aVar8 = p0.Companion;
                                    w10 = fVar.w();
                                    aVar8.getClass();
                                    p0Var = p0.BLACK;
                                    if (!Intrinsics.a(w10, p0Var.getColor())) {
                                    }
                                    String r102 = fVar.r();
                                    String q102 = fVar.q();
                                    x0.a aVar22 = x0.Companion;
                                    s10 = fVar.s();
                                    if (s10 == null) {
                                    }
                                    aVar22.getClass();
                                    int a202 = x0.a.a(s10);
                                    String f102 = fVar.f();
                                    o.a aVar32 = sk.o.Companion;
                                    h = fVar.h();
                                    if (h == null) {
                                    }
                                    aVar32.getClass();
                                    oVar = sk.o.BLACK;
                                    if (!Intrinsics.a(h, oVar.getColor())) {
                                    }
                                    n10 = fVar.n();
                                    if (n10 != null) {
                                    }
                                    c1.a aVar42 = c1.Companion;
                                    o10 = fVar.o();
                                    if (o10 == null) {
                                    }
                                    aVar42.getClass();
                                    c1Var = c1.BLACK;
                                    arrayList6 = arrayList9;
                                    if (!Intrinsics.a(o10, c1Var.getColor())) {
                                    }
                                    c10 = fVar.c();
                                    if (c10 == null) {
                                    }
                                    o0.a aVar52 = o0.Companion;
                                    d5 = fVar.d();
                                    aVar52.getClass();
                                    o0Var = o0.BLACK;
                                    if (!Intrinsics.a(d5, o0Var.getColor())) {
                                    }
                                    q0.a aVar62 = q0.Companion;
                                    String A2 = fVar.A();
                                    aVar62.getClass();
                                    q0[] values2 = q0.values();
                                    length = values2.length;
                                    arrayList5 = arrayList8;
                                    i10 = 0;
                                    while (true) {
                                        if (i10 >= length) {
                                        }
                                        i10++;
                                        length = i11;
                                    }
                                    t7 = fVar.t();
                                    if (t7 != null) {
                                    }
                                    n.a aVar72 = sk.n.Companion;
                                    g4 = fVar.g();
                                    aVar72.getClass();
                                    nVar = sk.n.LEFT;
                                    if (!Intrinsics.a(g4, nVar.getDualPriceOriginalAlignment())) {
                                    }
                                    nVar2 = nVar;
                                    arrayList10.add(new r0(i2Var2, str6, str7, r102, q102, Integer.valueOf(a202), f102, Integer.valueOf(colorRes2), Integer.valueOf(colorRes), str8, Integer.valueOf(colorRes3), str9, Integer.valueOf(colorRes4), arrayList7, q0Var, mVar, str10, nVar2));
                                } else {
                                    it2 = it5;
                                    arrayList5 = arrayList8;
                                    arrayList6 = arrayList9;
                                    it3 = it4;
                                    list3 = c11;
                                }
                                it5 = it2;
                                it4 = it3;
                                c11 = list3;
                                arrayList9 = arrayList6;
                                arrayList8 = arrayList5;
                                i15 = 1;
                            }
                        }
                        arrayList3 = arrayList8;
                        arrayList4 = arrayList9;
                        it = it4;
                        list2 = c11;
                        z0 z0Var = new z0(arrayList10, i14, null, null, null, false);
                        Integer valueOf = Integer.valueOf(i14);
                        b0 b0Var = b0.f39229a;
                        int i16 = this.f7445c;
                        hashMap.put(valueOf, new v(zr.o.b(new sk.x(z0Var, b0Var, i16, i16))));
                    } else {
                        arrayList3 = arrayList8;
                        arrayList4 = arrayList9;
                        it = it4;
                        list2 = c11;
                    }
                    it4 = it;
                    c11 = list2;
                    arrayList9 = arrayList4;
                    arrayList8 = arrayList3;
                }
            }
            ArrayList arrayList12 = arrayList8;
            arrayList2 = arrayList9;
            List<u7.c> b12 = ((u7.e) z.t(list)).b();
            if (b12 != null) {
                for (u7.c cVar : b12) {
                    arrayList12.add(new s0(cVar.a(), cVar.e(), cVar.d(), cVar.b(), cVar.c()));
                }
            }
            arrayList = arrayList12;
        } else {
            arrayList = arrayList8;
            arrayList2 = arrayList9;
        }
        return new w(arrayList, arrayList2, hashMap);
    }
}
