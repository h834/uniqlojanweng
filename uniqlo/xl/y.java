package xl;

import com.fastretailing.data.product.entity.Breadcrumbs;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class y {
    public final String A;
    public final List<hm.g> B;
    public final boolean C;

    @NotNull
    public final Map<String, u> D;
    public final Float E;
    public final String F;
    public final Float G;
    public final String H;
    public final String I;
    public final o0 J;
    public final n0 K;
    public final boolean L;
    public final boolean M;

    @NotNull
    public final List<s> N;

    @NotNull
    public final List<g> O;
    public final h1 P;
    public final Breadcrumbs Q;
    public final d R;
    public final String S;

    @NotNull
    public final yr.d T;

    @NotNull
    public final yr.d U;

    @NotNull
    public final yr.d V;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f36173a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36174b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f36175c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, l0> f36176d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<l0> f36177e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f36178f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final List<l0> f36179g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f36180i;

    /* renamed from: j, reason: collision with root package name */
    public final List<String> f36181j;

    /* renamed from: k, reason: collision with root package name */
    public final String f36182k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final gk.s f36183l;

    /* renamed from: m, reason: collision with root package name */
    public final List<y0> f36184m;

    /* renamed from: n, reason: collision with root package name */
    public final String f36185n;

    /* renamed from: o, reason: collision with root package name */
    public final String f36186o;

    /* renamed from: p, reason: collision with root package name */
    public final String f36187p;

    /* renamed from: q, reason: collision with root package name */
    public final String f36188q;

    /* renamed from: r, reason: collision with root package name */
    public final String f36189r;

    /* renamed from: s, reason: collision with root package name */
    public final List<d0> f36190s;

    /* renamed from: t, reason: collision with root package name */
    public final String f36191t;
    public final List<w0> u;

    /* renamed from: v, reason: collision with root package name */
    public final String f36192v;

    /* renamed from: w, reason: collision with root package name */
    public final String f36193w;

    /* renamed from: x, reason: collision with root package name */
    public final List<s0> f36194x;

    /* renamed from: y, reason: collision with root package name */
    public final u0 f36195y;

    /* renamed from: z, reason: collision with root package name */
    public final List<g0> f36196z;

    /* compiled from: ProductBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str;
            Iterator<T> it = y.this.D.values().iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = ((u) it.next()).f36138e.iterator();
                while (it2.hasNext()) {
                    w wVar = ((v) it2.next()).f36150d;
                    if (wVar != null) {
                        str = wVar.f36157a;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        return wVar.f36157a;
                    }
                }
            }
            return null;
        }
    }

    /* compiled from: ProductBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Boolean> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            boolean z11;
            y yVar = y.this;
            Map<String, l0> map = yVar.f36176d;
            boolean z12 = true;
            if (!map.isEmpty()) {
                Iterator<Map.Entry<String, l0>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Boolean) it.next().getValue().f35974j.getValue()).booleanValue()) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (!z10) {
                List<l0> list = yVar.f36177e;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((Boolean) ((l0) it2.next()).f35974j.getValue()).booleanValue()) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
                if (!z11) {
                    z12 = false;
                }
            }
            return Boolean.valueOf(z12);
        }
    }

    /* compiled from: ProductBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Boolean> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            boolean z11;
            y yVar = y.this;
            Map<String, l0> map = yVar.f36176d;
            boolean z12 = true;
            if (!map.isEmpty()) {
                Iterator<Map.Entry<String, l0>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Boolean) it.next().getValue().f35975k.getValue()).booleanValue()) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (!z10) {
                List<l0> list = yVar.f36177e;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((Boolean) ((l0) it2.next()).f35975k.getValue()).booleanValue()) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
                if (!z11) {
                    z12 = false;
                }
            }
            return Boolean.valueOf(z12);
        }
    }

    public y(boolean z10, String str, y0 y0Var, @NotNull Map<String, l0> mainImages, @NotNull List<l0> subImages, @NotNull Map<String, String> chipImages, @NotNull List<l0> features, String str2, String str3, List<String> list, String str4, @NotNull gk.s productType, List<y0> list2, String str5, String str6, String str7, String str8, String str9, List<d0> list3, String str10, List<w0> list4, String str11, String str12, List<s0> list5, u0 u0Var, List<g0> list6, String str13, List<hm.g> list7, boolean z11, @NotNull Map<String, u> alterations, Float f10, String str14, Float f11, String str15, String str16, o0 o0Var, n0 n0Var, boolean z12, boolean z13, @NotNull List<s> nextModelProducts, @NotNull List<g> collectionModelProducts, h1 h1Var, Breadcrumbs breadcrumbs, d dVar, String str17) {
        Intrinsics.checkNotNullParameter(mainImages, "mainImages");
        Intrinsics.checkNotNullParameter(subImages, "subImages");
        Intrinsics.checkNotNullParameter(chipImages, "chipImages");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(alterations, "alterations");
        Intrinsics.checkNotNullParameter(nextModelProducts, "nextModelProducts");
        Intrinsics.checkNotNullParameter(collectionModelProducts, "collectionModelProducts");
        this.f36173a = z10;
        this.f36174b = str;
        this.f36175c = y0Var;
        this.f36176d = mainImages;
        this.f36177e = subImages;
        this.f36178f = chipImages;
        this.f36179g = features;
        this.h = str2;
        this.f36180i = str3;
        this.f36181j = list;
        this.f36182k = str4;
        this.f36183l = productType;
        this.f36184m = list2;
        this.f36185n = str5;
        this.f36186o = str6;
        this.f36187p = str7;
        this.f36188q = str8;
        this.f36189r = str9;
        this.f36190s = list3;
        this.f36191t = str10;
        this.u = list4;
        this.f36192v = str11;
        this.f36193w = str12;
        this.f36194x = list5;
        this.f36195y = u0Var;
        this.f36196z = list6;
        this.A = str13;
        this.B = list7;
        this.C = z11;
        this.D = alterations;
        this.E = f10;
        this.F = str14;
        this.G = f11;
        this.H = str15;
        this.I = str16;
        this.J = o0Var;
        this.K = n0Var;
        this.L = z12;
        this.M = z13;
        this.N = nextModelProducts;
        this.O = collectionModelProducts;
        this.P = h1Var;
        this.Q = breadcrumbs;
        this.R = dVar;
        this.S = str17;
        this.T = yr.e.a(new a());
        this.U = yr.e.a(new b());
        this.V = yr.e.a(new c());
    }

    public static y a(y yVar, List list, List list2, LinkedHashMap linkedHashMap, boolean z10, int i10, int i11) {
        boolean z11;
        String str;
        y0 y0Var;
        Map<String, l0> mainImages;
        List<l0> subImages;
        Map<String, String> chipImages;
        List<l0> features;
        String str2;
        String str3;
        List<String> list3;
        String str4;
        gk.s productType;
        List list4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        List<d0> list5;
        String str10;
        List<w0> list6;
        String str11;
        String str12;
        List<s0> list7;
        u0 u0Var;
        List<g0> list8;
        String str13;
        List list9;
        boolean z12;
        Map<String, u> alterations;
        Float f10;
        String str14;
        Float f11;
        String str15;
        String str16;
        o0 o0Var;
        n0 n0Var;
        boolean z13;
        boolean z14;
        List<s> nextModelProducts;
        List<g> collectionModelProducts;
        h1 h1Var;
        Breadcrumbs breadcrumbs;
        d dVar;
        String str17;
        if ((i10 & 1) != 0) {
            z11 = yVar.f36173a;
        } else {
            z11 = false;
        }
        if ((i10 & 2) != 0) {
            str = yVar.f36174b;
        } else {
            str = null;
        }
        if ((i10 & 4) != 0) {
            y0Var = yVar.f36175c;
        } else {
            y0Var = null;
        }
        if ((i10 & 8) != 0) {
            mainImages = yVar.f36176d;
        } else {
            mainImages = null;
        }
        if ((i10 & 16) != 0) {
            subImages = yVar.f36177e;
        } else {
            subImages = null;
        }
        if ((i10 & 32) != 0) {
            chipImages = yVar.f36178f;
        } else {
            chipImages = null;
        }
        if ((i10 & 64) != 0) {
            features = yVar.f36179g;
        } else {
            features = null;
        }
        if ((i10 & 128) != 0) {
            str2 = yVar.h;
        } else {
            str2 = null;
        }
        if ((i10 & 256) != 0) {
            str3 = yVar.f36180i;
        } else {
            str3 = null;
        }
        if ((i10 & 512) != 0) {
            list3 = yVar.f36181j;
        } else {
            list3 = null;
        }
        if ((i10 & 1024) != 0) {
            str4 = yVar.f36182k;
        } else {
            str4 = null;
        }
        if ((i10 & 2048) != 0) {
            productType = yVar.f36183l;
        } else {
            productType = null;
        }
        if ((i10 & 4096) != 0) {
            list4 = yVar.f36184m;
        } else {
            list4 = list;
        }
        if ((i10 & 8192) != 0) {
            str5 = yVar.f36185n;
        } else {
            str5 = null;
        }
        if ((i10 & 16384) != 0) {
            str6 = yVar.f36186o;
        } else {
            str6 = null;
        }
        if ((32768 & i10) != 0) {
            str7 = yVar.f36187p;
        } else {
            str7 = null;
        }
        if ((65536 & i10) != 0) {
            str8 = yVar.f36188q;
        } else {
            str8 = null;
        }
        if ((131072 & i10) != 0) {
            str9 = yVar.f36189r;
        } else {
            str9 = null;
        }
        if ((262144 & i10) != 0) {
            list5 = yVar.f36190s;
        } else {
            list5 = null;
        }
        if ((524288 & i10) != 0) {
            str10 = yVar.f36191t;
        } else {
            str10 = null;
        }
        if ((1048576 & i10) != 0) {
            list6 = yVar.u;
        } else {
            list6 = null;
        }
        if ((2097152 & i10) != 0) {
            str11 = yVar.f36192v;
        } else {
            str11 = null;
        }
        if ((4194304 & i10) != 0) {
            str12 = yVar.f36193w;
        } else {
            str12 = null;
        }
        if ((8388608 & i10) != 0) {
            list7 = yVar.f36194x;
        } else {
            list7 = null;
        }
        if ((16777216 & i10) != 0) {
            u0Var = yVar.f36195y;
        } else {
            u0Var = null;
        }
        if ((33554432 & i10) != 0) {
            list8 = yVar.f36196z;
        } else {
            list8 = null;
        }
        if ((67108864 & i10) != 0) {
            str13 = yVar.A;
        } else {
            str13 = null;
        }
        if ((134217728 & i10) != 0) {
            list9 = yVar.B;
        } else {
            list9 = list2;
        }
        if ((268435456 & i10) != 0) {
            z12 = yVar.C;
        } else {
            z12 = false;
        }
        if ((536870912 & i10) != 0) {
            alterations = yVar.D;
        } else {
            alterations = linkedHashMap;
        }
        if ((i10 & 1073741824) != 0) {
            f10 = yVar.E;
        } else {
            f10 = null;
        }
        if ((i10 & Integer.MIN_VALUE) != 0) {
            str14 = yVar.F;
        } else {
            str14 = null;
        }
        if ((i11 & 1) != 0) {
            f11 = yVar.G;
        } else {
            f11 = null;
        }
        if ((i11 & 2) != 0) {
            str15 = yVar.H;
        } else {
            str15 = null;
        }
        if ((i11 & 4) != 0) {
            str16 = yVar.I;
        } else {
            str16 = null;
        }
        if ((i11 & 8) != 0) {
            o0Var = yVar.J;
        } else {
            o0Var = null;
        }
        if ((i11 & 16) != 0) {
            n0Var = yVar.K;
        } else {
            n0Var = null;
        }
        if ((i11 & 32) != 0) {
            z13 = yVar.L;
        } else {
            z13 = false;
        }
        if ((i11 & 64) != 0) {
            z14 = yVar.M;
        } else {
            z14 = z10;
        }
        if ((i11 & 128) != 0) {
            nextModelProducts = yVar.N;
        } else {
            nextModelProducts = null;
        }
        if ((i11 & 256) != 0) {
            collectionModelProducts = yVar.O;
        } else {
            collectionModelProducts = null;
        }
        List<String> list10 = list3;
        if ((i11 & 512) != 0) {
            h1Var = yVar.P;
        } else {
            h1Var = null;
        }
        if ((i11 & 1024) != 0) {
            breadcrumbs = yVar.Q;
        } else {
            breadcrumbs = null;
        }
        if ((i11 & 2048) != 0) {
            dVar = yVar.R;
        } else {
            dVar = null;
        }
        if ((i11 & 4096) != 0) {
            str17 = yVar.S;
        } else {
            str17 = null;
        }
        yVar.getClass();
        Intrinsics.checkNotNullParameter(mainImages, "mainImages");
        Intrinsics.checkNotNullParameter(subImages, "subImages");
        Intrinsics.checkNotNullParameter(chipImages, "chipImages");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(alterations, "alterations");
        Intrinsics.checkNotNullParameter(nextModelProducts, "nextModelProducts");
        Intrinsics.checkNotNullParameter(collectionModelProducts, "collectionModelProducts");
        return new y(z11, str, y0Var, mainImages, subImages, chipImages, features, str2, str3, list10, str4, productType, (List<y0>) list4, str5, str6, str7, str8, str9, list5, str10, list6, str11, str12, list7, u0Var, list8, str13, (List<hm.g>) list9, z12, alterations, f10, str14, f11, str15, str16, o0Var, n0Var, z13, z14, nextModelProducts, collectionModelProducts, h1Var, breadcrumbs, dVar, str17);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[LOOP:0: B:4:0x000b->B:39:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y0 b() {
        String str;
        boolean z10;
        String str2;
        String str3;
        String str4;
        String str5;
        s0 s0Var;
        w0 w0Var;
        Object obj = null;
        List<y0> list = this.f36184m;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            y0 y0Var = (y0) next;
            d0 d0Var = y0Var.f36201b;
            if (d0Var != null) {
                str = d0Var.f35845b;
            } else {
                str = null;
            }
            if (Intrinsics.a(str, this.f36191t)) {
                w0 w0Var2 = y0Var.h;
                if (w0Var2 != null) {
                    str2 = w0Var2.f36161b;
                } else {
                    str2 = null;
                }
                List<w0> list2 = this.u;
                if (list2 != null && (w0Var = (w0) zr.z.v(list2)) != null) {
                    str3 = w0Var.f36161b;
                } else {
                    str3 = null;
                }
                if (Intrinsics.a(str2, str3)) {
                    s0 s0Var2 = y0Var.f36208j;
                    if (s0Var2 != null) {
                        str4 = s0Var2.f36072b;
                    } else {
                        str4 = null;
                    }
                    List<s0> list3 = this.f36194x;
                    if (list3 != null && (s0Var = (s0) zr.z.v(list3)) != null) {
                        str5 = s0Var.f36072b;
                    } else {
                        str5 = null;
                    }
                    if (Intrinsics.a(str4, str5)) {
                        z10 = true;
                        if (!z10) {
                            obj = next;
                            break;
                        }
                    }
                }
            }
            z10 = false;
            if (!z10) {
            }
        }
        return (y0) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:4:0x000b->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y0 c(String str, String str2) {
        String str3;
        boolean z10;
        String str4;
        Object obj = null;
        List<y0> list = this.f36184m;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            y0 y0Var = (y0) next;
            d0 d0Var = y0Var.f36201b;
            if (d0Var != null) {
                str3 = d0Var.f35845b;
            } else {
                str3 = null;
            }
            if (Intrinsics.a(str3, str)) {
                w0 w0Var = y0Var.h;
                if (w0Var != null) {
                    str4 = w0Var.f36161b;
                } else {
                    str4 = null;
                }
                if (Intrinsics.a(str4, str2)) {
                    z10 = true;
                    if (!z10) {
                        obj = next;
                        break;
                    }
                }
            }
            z10 = false;
            if (!z10) {
            }
        }
        return (y0) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f36173a == yVar.f36173a && Intrinsics.a(this.f36174b, yVar.f36174b) && Intrinsics.a(this.f36175c, yVar.f36175c) && Intrinsics.a(this.f36176d, yVar.f36176d) && Intrinsics.a(this.f36177e, yVar.f36177e) && Intrinsics.a(this.f36178f, yVar.f36178f) && Intrinsics.a(this.f36179g, yVar.f36179g) && Intrinsics.a(this.h, yVar.h) && Intrinsics.a(this.f36180i, yVar.f36180i) && Intrinsics.a(this.f36181j, yVar.f36181j) && Intrinsics.a(this.f36182k, yVar.f36182k) && this.f36183l == yVar.f36183l && Intrinsics.a(this.f36184m, yVar.f36184m) && Intrinsics.a(this.f36185n, yVar.f36185n) && Intrinsics.a(this.f36186o, yVar.f36186o) && Intrinsics.a(this.f36187p, yVar.f36187p) && Intrinsics.a(this.f36188q, yVar.f36188q) && Intrinsics.a(this.f36189r, yVar.f36189r) && Intrinsics.a(this.f36190s, yVar.f36190s) && Intrinsics.a(this.f36191t, yVar.f36191t) && Intrinsics.a(this.u, yVar.u) && Intrinsics.a(this.f36192v, yVar.f36192v) && Intrinsics.a(this.f36193w, yVar.f36193w) && Intrinsics.a(this.f36194x, yVar.f36194x) && Intrinsics.a(this.f36195y, yVar.f36195y) && Intrinsics.a(this.f36196z, yVar.f36196z) && Intrinsics.a(this.A, yVar.A) && Intrinsics.a(this.B, yVar.B) && this.C == yVar.C && Intrinsics.a(this.D, yVar.D) && Intrinsics.a(this.E, yVar.E) && Intrinsics.a(this.F, yVar.F) && Intrinsics.a(this.G, yVar.G) && Intrinsics.a(this.H, yVar.H) && Intrinsics.a(this.I, yVar.I) && Intrinsics.a(this.J, yVar.J) && Intrinsics.a(this.K, yVar.K) && this.L == yVar.L && this.M == yVar.M && Intrinsics.a(this.N, yVar.N) && Intrinsics.a(this.O, yVar.O) && Intrinsics.a(this.P, yVar.P) && Intrinsics.a(this.Q, yVar.Q) && Intrinsics.a(this.R, yVar.R) && Intrinsics.a(this.S, yVar.S)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int hashCode18;
        int hashCode19;
        int hashCode20;
        int hashCode21;
        int hashCode22;
        int hashCode23;
        int hashCode24;
        int hashCode25;
        int hashCode26;
        int hashCode27;
        int hashCode28;
        int hashCode29;
        int hashCode30;
        int hashCode31;
        int hashCode32;
        int hashCode33 = Boolean.hashCode(this.f36173a) * 31;
        int i10 = 0;
        String str = this.f36174b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode33 + hashCode) * 31;
        y0 y0Var = this.f36175c;
        if (y0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = y0Var.hashCode();
        }
        int c10 = a2.p.c(this.f36179g, (this.f36178f.hashCode() + a2.p.c(this.f36177e, (this.f36176d.hashCode() + ((i11 + hashCode2) * 31)) * 31, 31)) * 31, 31);
        String str2 = this.h;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i12 = (c10 + hashCode3) * 31;
        String str3 = this.f36180i;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        List<String> list = this.f36181j;
        if (list == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        String str4 = this.f36182k;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int hashCode34 = (this.f36183l.hashCode() + ((i14 + hashCode6) * 31)) * 31;
        List<y0> list2 = this.f36184m;
        if (list2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list2.hashCode();
        }
        int i15 = (hashCode34 + hashCode7) * 31;
        String str5 = this.f36185n;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        String str6 = this.f36186o;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i17 = (i16 + hashCode9) * 31;
        String str7 = this.f36187p;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i18 = (i17 + hashCode10) * 31;
        String str8 = this.f36188q;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int i19 = (i18 + hashCode11) * 31;
        String str9 = this.f36189r;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i20 = (i19 + hashCode12) * 31;
        List<d0> list3 = this.f36190s;
        if (list3 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = list3.hashCode();
        }
        int i21 = (i20 + hashCode13) * 31;
        String str10 = this.f36191t;
        if (str10 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str10.hashCode();
        }
        int i22 = (i21 + hashCode14) * 31;
        List<w0> list4 = this.u;
        if (list4 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = list4.hashCode();
        }
        int i23 = (i22 + hashCode15) * 31;
        String str11 = this.f36192v;
        if (str11 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str11.hashCode();
        }
        int i24 = (i23 + hashCode16) * 31;
        String str12 = this.f36193w;
        if (str12 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str12.hashCode();
        }
        int i25 = (i24 + hashCode17) * 31;
        List<s0> list5 = this.f36194x;
        if (list5 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = list5.hashCode();
        }
        int i26 = (i25 + hashCode18) * 31;
        u0 u0Var = this.f36195y;
        if (u0Var == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = u0Var.hashCode();
        }
        int i27 = (i26 + hashCode19) * 31;
        List<g0> list6 = this.f36196z;
        if (list6 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = list6.hashCode();
        }
        int i28 = (i27 + hashCode20) * 31;
        String str13 = this.A;
        if (str13 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str13.hashCode();
        }
        int i29 = (i28 + hashCode21) * 31;
        List<hm.g> list7 = this.B;
        if (list7 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = list7.hashCode();
        }
        int hashCode35 = (this.D.hashCode() + a0.f.d(this.C, (i29 + hashCode22) * 31, 31)) * 31;
        Float f10 = this.E;
        if (f10 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = f10.hashCode();
        }
        int i30 = (hashCode35 + hashCode23) * 31;
        String str14 = this.F;
        if (str14 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str14.hashCode();
        }
        int i31 = (i30 + hashCode24) * 31;
        Float f11 = this.G;
        if (f11 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = f11.hashCode();
        }
        int i32 = (i31 + hashCode25) * 31;
        String str15 = this.H;
        if (str15 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str15.hashCode();
        }
        int i33 = (i32 + hashCode26) * 31;
        String str16 = this.I;
        if (str16 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = str16.hashCode();
        }
        int i34 = (i33 + hashCode27) * 31;
        o0 o0Var = this.J;
        if (o0Var == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = o0Var.hashCode();
        }
        int i35 = (i34 + hashCode28) * 31;
        n0 n0Var = this.K;
        if (n0Var == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = n0Var.hashCode();
        }
        int c11 = a2.p.c(this.O, a2.p.c(this.N, a0.f.d(this.M, a0.f.d(this.L, (i35 + hashCode29) * 31, 31), 31), 31), 31);
        h1 h1Var = this.P;
        if (h1Var == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = h1Var.hashCode();
        }
        int i36 = (c11 + hashCode30) * 31;
        Breadcrumbs breadcrumbs = this.Q;
        if (breadcrumbs == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = breadcrumbs.hashCode();
        }
        int i37 = (i36 + hashCode31) * 31;
        d dVar = this.R;
        if (dVar == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = dVar.hashCode();
        }
        int i38 = (i37 + hashCode32) * 31;
        String str17 = this.S;
        if (str17 != null) {
            i10 = str17.hashCode();
        }
        return i38 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductBusinessModel(cached=");
        sb2.append(this.f36173a);
        sb2.append(", l1Id=");
        sb2.append(this.f36174b);
        sb2.append(", repSku=");
        sb2.append(this.f36175c);
        sb2.append(", mainImages=");
        sb2.append(this.f36176d);
        sb2.append(", subImages=");
        sb2.append(this.f36177e);
        sb2.append(", chipImages=");
        sb2.append(this.f36178f);
        sb2.append(", features=");
        sb2.append(this.f36179g);
        sb2.append(", name=");
        sb2.append(this.h);
        sb2.append(", genderName=");
        sb2.append(this.f36180i);
        sb2.append(", topCategories=");
        sb2.append(this.f36181j);
        sb2.append(", productId=");
        sb2.append(this.f36182k);
        sb2.append(", productType=");
        sb2.append(this.f36183l);
        sb2.append(", skus=");
        sb2.append(this.f36184m);
        sb2.append(", catchCopy=");
        sb2.append(this.f36185n);
        sb2.append(", shortDescription=");
        sb2.append(this.f36186o);
        sb2.append(", longDescription=");
        sb2.append(this.f36187p);
        sb2.append(", customerServiceInformation=");
        sb2.append(this.f36188q);
        sb2.append(", composition=");
        sb2.append(this.f36189r);
        sb2.append(", colors=");
        sb2.append(this.f36190s);
        sb2.append(", representativeColorCode=");
        sb2.append(this.f36191t);
        sb2.append(", sizes=");
        sb2.append(this.u);
        sb2.append(", sizeChartUrl=");
        sb2.append(this.f36192v);
        sb2.append(", sizeInformation=");
        sb2.append(this.f36193w);
        sb2.append(", plds=");
        sb2.append(this.f36194x);
        sb2.append(", rating=");
        sb2.append(this.f36195y);
        sb2.append(", flags=");
        sb2.append(this.f36196z);
        sb2.append(", careInstruction=");
        sb2.append(this.A);
        sb2.append(", reviewItems=");
        sb2.append(this.B);
        sb2.append(", salesAvailable=");
        sb2.append(this.C);
        sb2.append(", alterations=");
        sb2.append(this.D);
        sb2.append(", representativePrice=");
        sb2.append(this.E);
        sb2.append(", representativeCurrency=");
        sb2.append(this.F);
        sb2.append(", representativeDualPrice=");
        sb2.append(this.G);
        sb2.append(", representativeDualPriceCurrency=");
        sb2.append(this.H);
        sb2.append(", promoConditionText=");
        sb2.append(this.I);
        sb2.append(", multibuy=");
        sb2.append(this.J);
        sb2.append(", kingPromotion=");
        sb2.append(this.K);
        sb2.append(", writeReviewAvailable=");
        sb2.append(this.L);
        sb2.append(", isFetchedInventories=");
        sb2.append(this.M);
        sb2.append(", nextModelProducts=");
        sb2.append(this.N);
        sb2.append(", collectionModelProducts=");
        sb2.append(this.O);
        sb2.append(", similarProducts=");
        sb2.append(this.P);
        sb2.append(", breadcrumbs=");
        sb2.append(this.Q);
        sb2.append(", cmsPromotionalMessage=");
        sb2.append(this.R);
        sb2.append(", designDetail=");
        return a0.a.n(sb2, this.S, ")");
    }

    public y(boolean z10, String str, y0 y0Var, LinkedHashMap linkedHashMap, ArrayList arrayList, LinkedHashMap linkedHashMap2, ArrayList arrayList2, String str2, String str3, List list, String str4, gk.s sVar, ArrayList arrayList3, String str5, String str6, String str7, String str8, String str9, List list2, String str10, ArrayList arrayList4, String str11, String str12, ArrayList arrayList5, u0 u0Var, ArrayList arrayList6, String str13, zr.b0 b0Var, boolean z11, Map map, Float f10, String str14, Float f11, String str15, String str16, o0 o0Var, n0 n0Var, boolean z12, List list3, List list4, h1 h1Var, Breadcrumbs breadcrumbs, d dVar, String str17, int i10) {
        this(z10, str, y0Var, (Map<String, l0>) linkedHashMap, (List<l0>) arrayList, (Map<String, String>) linkedHashMap2, (List<l0>) arrayList2, str2, str3, (List<String>) list, str4, sVar, (List<y0>) arrayList3, str5, str6, str7, str8, str9, (List<d0>) list2, str10, (List<w0>) arrayList4, str11, str12, (List<s0>) arrayList5, u0Var, (List<g0>) arrayList6, str13, (List<hm.g>) b0Var, z11, (Map<String, u>) map, f10, str14, f11, str15, (i10 & 4) != 0 ? null : str16, (i10 & 8) != 0 ? null : o0Var, (i10 & 16) != 0 ? null : n0Var, (i10 & 32) != 0 ? false : z12, false, (List<s>) ((i10 & 128) != 0 ? zr.b0.f39229a : list3), (List<g>) ((i10 & 256) != 0 ? zr.b0.f39229a : list4), (i10 & 512) != 0 ? null : h1Var, (i10 & 1024) != 0 ? null : breadcrumbs, (i10 & 2048) != 0 ? null : dVar, (i10 & 4096) != 0 ? null : str17);
    }
}
