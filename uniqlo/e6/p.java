package e6;

import android.graphics.Color;
import b6.g;
import c6.e;
import f6.c;
import java.util.ArrayList;

/* compiled from: LayerParser.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final c.a f12538a = c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* renamed from: b, reason: collision with root package name */
    public static final c.a f12539b = c.a.a("d", "a");

    /* renamed from: c, reason: collision with root package name */
    public static final c.a f12540c = c.a.a("nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x028f, code lost:
    
        switch(r39) {
            case 0: goto L133;
            case 1: goto L132;
            case 2: goto L131;
            case 3: goto L130;
            default: goto L129;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0292, code lost:
    
        g6.c.b("Unknown mask mode " + r11 + ". Defaulting to Add.");
        r4 = b6.g.a.MASK_MODE_ADD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02ab, code lost:
    
        r4 = b6.g.a.MASK_MODE_SUBTRACT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02ae, code lost:
    
        r4 = b6.g.a.MASK_MODE_NONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02b1, code lost:
    
        r7.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
        r4 = b6.g.a.MASK_MODE_INTERSECT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02b9, code lost:
    
        r4 = b6.g.a.MASK_MODE_ADD;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0059. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c6.e a(f6.d dVar, u5.c cVar) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        String str2;
        String str3;
        char c10;
        u5.c cVar2 = cVar;
        e.b bVar = e.b.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        dVar.h();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        boolean z10 = false;
        e.b bVar2 = bVar;
        float f10 = 1.0f;
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z11 = false;
        float f11 = 0.0f;
        float f12 = 0.0f;
        long j11 = -1;
        String str4 = null;
        e.a aVar = null;
        String str5 = null;
        a6.g gVar = null;
        a6.d dVar2 = null;
        y.c cVar3 = null;
        a6.b bVar3 = null;
        String str6 = "UNSET";
        float f13 = 0.0f;
        while (dVar.e0()) {
            int i15 = 2;
            boolean z12 = true;
            switch (dVar.u0(f12538a)) {
                case 0:
                    str6 = dVar.n0();
                    z10 = false;
                    break;
                case 1:
                    str2 = str4;
                    j10 = dVar.m0();
                    str4 = str2;
                    z10 = false;
                    break;
                case 2:
                    str5 = dVar.n0();
                    z10 = false;
                    break;
                case 3:
                    str2 = str4;
                    int m02 = dVar.m0();
                    aVar = e.a.UNKNOWN;
                    if (m02 < aVar.ordinal()) {
                        aVar = e.a.values()[m02];
                    }
                    str4 = str2;
                    z10 = false;
                    break;
                case 4:
                    str2 = str4;
                    j11 = dVar.m0();
                    str4 = str2;
                    z10 = false;
                    break;
                case 5:
                    i10 = (int) (g6.g.c() * dVar.m0());
                    z10 = false;
                    break;
                case 6:
                    i11 = (int) (g6.g.c() * dVar.m0());
                    z10 = false;
                    break;
                case 7:
                    i12 = Color.parseColor(dVar.n0());
                    z10 = false;
                    break;
                case 8:
                    gVar = c.a(dVar, cVar);
                    z10 = false;
                    break;
                case 9:
                    str2 = str4;
                    bVar2 = e.b.values()[dVar.m0()];
                    cVar2.f32063o++;
                    str4 = str2;
                    z10 = false;
                    break;
                case 10:
                    g.a aVar2 = null;
                    dVar.a();
                    while (dVar.e0()) {
                        dVar.h();
                        g.a aVar3 = aVar2;
                        g.a aVar4 = aVar3;
                        a6.d dVar3 = aVar4;
                        boolean z13 = false;
                        a6.c cVar4 = aVar4;
                        while (dVar.e0()) {
                            String L0 = dVar.L0();
                            L0.getClass();
                            char c11 = 65535;
                            switch (L0.hashCode()) {
                                case 111:
                                    str3 = str4;
                                    if (L0.equals("o")) {
                                        c10 = 0;
                                        break;
                                    }
                                    break;
                                case 3588:
                                    str3 = str4;
                                    if (L0.equals("pt")) {
                                        c10 = 1;
                                        break;
                                    }
                                    break;
                                case 104433:
                                    str3 = str4;
                                    if (L0.equals("inv")) {
                                        c10 = 2;
                                        break;
                                    }
                                    break;
                                case 3357091:
                                    str3 = str4;
                                    if (L0.equals("mode")) {
                                        c10 = 3;
                                        break;
                                    }
                                    break;
                                default:
                                    str3 = str4;
                                    break;
                            }
                            c10 = 65535;
                            switch (c10) {
                                case 0:
                                    dVar3 = nd.d.l(dVar, cVar);
                                    break;
                                case 1:
                                    cVar4 = new a6.c(1, o.a(g6.g.c(), cVar2, x.f12551a, dVar));
                                    break;
                                case 2:
                                    z13 = dVar.h0();
                                    break;
                                case 3:
                                    String n02 = dVar.n0();
                                    n02.getClass();
                                    switch (n02.hashCode()) {
                                        case 97:
                                            if (n02.equals("a")) {
                                                c11 = 0;
                                                break;
                                            }
                                            break;
                                        case 105:
                                            if (n02.equals("i")) {
                                                c11 = 1;
                                                break;
                                            }
                                            break;
                                        case 110:
                                            if (n02.equals("n")) {
                                                c11 = 2;
                                                break;
                                            }
                                            break;
                                        case 115:
                                            if (n02.equals("s")) {
                                                c11 = 3;
                                                break;
                                            }
                                            break;
                                    }
                                default:
                                    dVar.B0();
                                    break;
                            }
                            str4 = str3;
                            cVar4 = cVar4;
                        }
                        dVar.M();
                        arrayList3.add(new b6.g(aVar3, cVar4, dVar3, z13));
                        str4 = str4;
                        aVar2 = null;
                    }
                    str2 = str4;
                    cVar2.f32063o += arrayList3.size();
                    dVar.C();
                    str4 = str2;
                    z10 = false;
                    break;
                case 11:
                    dVar.a();
                    while (dVar.e0()) {
                        b6.b a10 = f.a(dVar, cVar);
                        if (a10 != null) {
                            arrayList4.add(a10);
                        }
                    }
                    dVar.C();
                    str2 = str4;
                    str4 = str2;
                    z10 = false;
                    break;
                case 12:
                    dVar.h();
                    while (dVar.e0()) {
                        int u02 = dVar.u0(f12539b);
                        if (u02 != 0) {
                            if (u02 != z12) {
                                dVar.y0();
                                dVar.B0();
                            } else {
                                dVar.a();
                                if (dVar.e0()) {
                                    c.a aVar5 = b.f12511a;
                                    dVar.h();
                                    y.c cVar5 = null;
                                    while (dVar.e0()) {
                                        if (dVar.u0(b.f12511a) != 0) {
                                            dVar.y0();
                                            dVar.B0();
                                        } else {
                                            dVar.h();
                                            a6.b bVar4 = null;
                                            a6.b bVar5 = null;
                                            a6.a aVar6 = null;
                                            a6.a aVar7 = null;
                                            while (dVar.e0()) {
                                                int u03 = dVar.u0(b.f12512b);
                                                if (u03 != 0) {
                                                    if (u03 != z12) {
                                                        if (u03 != i15) {
                                                            if (u03 != 3) {
                                                                dVar.y0();
                                                                dVar.B0();
                                                            } else {
                                                                bVar5 = nd.d.k(dVar, cVar2, z12);
                                                            }
                                                        } else {
                                                            bVar4 = nd.d.k(dVar, cVar2, z12);
                                                        }
                                                    } else {
                                                        aVar7 = nd.d.j(dVar, cVar);
                                                    }
                                                } else {
                                                    aVar6 = nd.d.j(dVar, cVar);
                                                }
                                                i15 = 2;
                                            }
                                            dVar.M();
                                            cVar5 = new y.c(aVar6, aVar7, bVar4, bVar5);
                                            i15 = 2;
                                            z12 = true;
                                        }
                                    }
                                    dVar.M();
                                    if (cVar5 == null) {
                                        cVar5 = new y.c(null, null, null, null);
                                    }
                                    cVar3 = cVar5;
                                }
                                while (dVar.e0()) {
                                    dVar.B0();
                                }
                                dVar.C();
                                i15 = 2;
                                z12 = true;
                            }
                        } else {
                            z12 = true;
                            dVar2 = new a6.d(1, o.a(1.0f, cVar2, g.f12521a, dVar));
                            i15 = 2;
                        }
                    }
                    dVar.M();
                    z10 = false;
                    break;
                case 13:
                    dVar.a();
                    ArrayList arrayList5 = new ArrayList();
                    while (dVar.e0()) {
                        dVar.h();
                        while (dVar.e0()) {
                            if (dVar.u0(f12540c) != 0) {
                                dVar.y0();
                                dVar.B0();
                            } else {
                                arrayList5.add(dVar.n0());
                            }
                        }
                        dVar.M();
                    }
                    dVar.C();
                    cVar2 = cVar;
                    cVar2.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    str2 = str4;
                    str4 = str2;
                    z10 = false;
                    break;
                case 14:
                    cVar2 = cVar;
                    f10 = (float) dVar.i0();
                    z10 = false;
                    break;
                case 15:
                    cVar2 = cVar;
                    f12 = (float) dVar.i0();
                    z10 = false;
                    break;
                case 16:
                    i13 = (int) (g6.g.c() * dVar.m0());
                    break;
                case 17:
                    i14 = (int) (g6.g.c() * dVar.m0());
                    break;
                case 18:
                    f11 = (float) dVar.i0();
                    break;
                case 19:
                    f13 = (float) dVar.i0();
                    break;
                case 20:
                    bVar3 = nd.d.k(dVar, cVar2, z10);
                    break;
                case 21:
                    str4 = dVar.n0();
                    break;
                case 22:
                    z11 = dVar.h0();
                    break;
                default:
                    str2 = str4;
                    dVar.y0();
                    dVar.B0();
                    str4 = str2;
                    z10 = false;
                    break;
            }
        }
        String str7 = str4;
        dVar.M();
        float f14 = f11 / f10;
        float f15 = f13 / f10;
        ArrayList arrayList6 = new ArrayList();
        if (f14 > 0.0f) {
            str = str7;
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new h6.a(cVar, valueOf2, valueOf2, null, 0.0f, Float.valueOf(f14)));
        } else {
            arrayList = arrayList3;
            str = str7;
            arrayList2 = arrayList6;
        }
        if (f15 <= 0.0f) {
            f15 = cVar2.f32060l;
        }
        arrayList2.add(new h6.a(cVar, valueOf, valueOf, null, f14, Float.valueOf(f15)));
        arrayList2.add(new h6.a(cVar, valueOf2, valueOf2, null, f15, Float.valueOf(Float.MAX_VALUE)));
        if (str6.endsWith(".ai") || "ai".equals(str)) {
            cVar2.a("Convert your Illustrator layers to shape layers.");
        }
        return new c6.e(arrayList4, cVar, str6, j10, aVar, j11, str5, arrayList, gVar, i10, i11, i12, f10, f12, i13, i14, dVar2, cVar3, arrayList2, bVar2, bVar3, z11);
    }
}
