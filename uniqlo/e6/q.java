package e6;

import android.graphics.Rect;
import c6.e;
import f6.c;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: LottieCompositionMoshiParser.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final c.a f12541a = c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: b, reason: collision with root package name */
    public static final c.a f12542b = c.a.a("id", "layers", "w", "h", "p", "u");

    /* renamed from: c, reason: collision with root package name */
    public static final c.a f12543c = c.a.a("list");

    /* renamed from: d, reason: collision with root package name */
    public static final c.a f12544d = c.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0046. Please report as an issue. */
    public static u5.c a(f6.d dVar) {
        float f10;
        HashMap hashMap;
        ArrayList arrayList;
        w.i<z5.d> iVar;
        int i10;
        w.e<c6.e> eVar;
        float f11;
        float f12;
        boolean z10;
        int i11;
        float f13;
        w.e<c6.e> eVar2;
        float f14;
        float f15;
        float f16;
        HashMap hashMap2;
        ArrayList arrayList2;
        w.i<z5.d> iVar2;
        float f17;
        float f18;
        w.e<c6.e> eVar3;
        float c10 = g6.g.c();
        w.e<c6.e> eVar4 = new w.e<>();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        w.i<z5.d> iVar3 = new w.i<>();
        u5.c cVar = new u5.c();
        dVar.h();
        int i12 = 0;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        int i13 = 0;
        while (dVar.e0()) {
            float f22 = f19;
            switch (dVar.u0(f12541a)) {
                case 0:
                    f16 = c10;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    iVar2 = iVar3;
                    f17 = f20;
                    f18 = f21;
                    eVar3 = eVar4;
                    i13 = dVar.m0();
                    eVar4 = eVar3;
                    f19 = f22;
                    c10 = f16;
                    f20 = f17;
                    arrayList4 = arrayList2;
                    f21 = f18;
                    hashMap5 = hashMap2;
                    iVar3 = iVar2;
                    break;
                case 1:
                    f16 = c10;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    iVar2 = iVar3;
                    f17 = f20;
                    f18 = f21;
                    eVar3 = eVar4;
                    i12 = dVar.m0();
                    eVar4 = eVar3;
                    f19 = f22;
                    c10 = f16;
                    f20 = f17;
                    arrayList4 = arrayList2;
                    f21 = f18;
                    hashMap5 = hashMap2;
                    iVar3 = iVar2;
                    break;
                case 2:
                    f10 = c10;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    eVar = eVar4;
                    f20 = (float) dVar.i0();
                    f19 = f22;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 3:
                    f10 = c10;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    eVar = eVar4;
                    f21 = ((float) dVar.i0()) - 0.01f;
                    f19 = f22;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 4:
                    f10 = c10;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    eVar = eVar4;
                    f19 = (float) dVar.i0();
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 5:
                    f10 = c10;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    f11 = f20;
                    f12 = f21;
                    eVar = eVar4;
                    String[] split = dVar.n0().split("\\.");
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    int parseInt3 = Integer.parseInt(split[2]);
                    if (parseInt >= 4 && (parseInt > 4 || (parseInt2 >= 4 && (parseInt2 > 4 || parseInt3 >= 0)))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        cVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    f19 = f22;
                    f20 = f11;
                    f21 = f12;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 6:
                    f10 = c10;
                    w.e<c6.e> eVar5 = eVar4;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    f11 = f20;
                    f12 = f21;
                    dVar.a();
                    int i14 = 0;
                    while (dVar.e0()) {
                        c6.e a10 = p.a(dVar, cVar);
                        if (a10.f7180e == e.a.IMAGE) {
                            i14++;
                        }
                        arrayList3.add(a10);
                        w.e<c6.e> eVar6 = eVar5;
                        eVar6.g(a10.f7179d, a10);
                        if (i14 > 4) {
                            g6.c.b("You have " + i14 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        eVar5 = eVar6;
                    }
                    eVar = eVar5;
                    dVar.C();
                    f19 = f22;
                    f20 = f11;
                    f21 = f12;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 7:
                    arrayList = arrayList4;
                    f11 = f20;
                    f12 = f21;
                    dVar.a();
                    while (dVar.e0()) {
                        ArrayList arrayList5 = new ArrayList();
                        w.e eVar7 = new w.e();
                        dVar.h();
                        HashMap hashMap6 = hashMap5;
                        String str = null;
                        String str2 = null;
                        int i15 = 0;
                        int i16 = 0;
                        while (dVar.e0()) {
                            w.i<z5.d> iVar4 = iVar3;
                            int u02 = dVar.u0(f12542b);
                            if (u02 != 0) {
                                i11 = i12;
                                if (u02 != 1) {
                                    if (u02 != 2) {
                                        if (u02 != 3) {
                                            if (u02 != 4) {
                                                if (u02 != 5) {
                                                    dVar.y0();
                                                    dVar.B0();
                                                    f13 = c10;
                                                    eVar2 = eVar4;
                                                } else {
                                                    dVar.n0();
                                                }
                                            } else {
                                                str2 = dVar.n0();
                                            }
                                        } else {
                                            i16 = dVar.m0();
                                        }
                                    } else {
                                        i15 = dVar.m0();
                                    }
                                } else {
                                    dVar.a();
                                    while (dVar.e0()) {
                                        c6.e a11 = p.a(dVar, cVar);
                                        eVar7.g(a11.f7179d, a11);
                                        arrayList5.add(a11);
                                        c10 = c10;
                                        eVar4 = eVar4;
                                    }
                                    f13 = c10;
                                    eVar2 = eVar4;
                                    dVar.C();
                                }
                                c10 = f13;
                                iVar3 = iVar4;
                                i12 = i11;
                                eVar4 = eVar2;
                            } else {
                                i11 = i12;
                                str = dVar.n0();
                            }
                            iVar3 = iVar4;
                            i12 = i11;
                        }
                        float f23 = c10;
                        w.e<c6.e> eVar8 = eVar4;
                        w.i<z5.d> iVar5 = iVar3;
                        int i17 = i12;
                        dVar.M();
                        if (str2 != null) {
                            hashMap4.put(str, new u5.k(str, i15, i16, str2));
                        } else {
                            hashMap3.put(str, arrayList5);
                        }
                        c10 = f23;
                        hashMap5 = hashMap6;
                        iVar3 = iVar5;
                        i12 = i17;
                        eVar4 = eVar8;
                    }
                    f10 = c10;
                    hashMap = hashMap5;
                    iVar = iVar3;
                    i10 = i12;
                    dVar.C();
                    eVar = eVar4;
                    f19 = f22;
                    f20 = f11;
                    f21 = f12;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 8:
                    f11 = f20;
                    f12 = f21;
                    dVar.h();
                    while (dVar.e0()) {
                        if (dVar.u0(f12543c) != 0) {
                            dVar.y0();
                            dVar.B0();
                        } else {
                            dVar.a();
                            while (dVar.e0()) {
                                c.a aVar = i.f12525a;
                                dVar.h();
                                String str3 = null;
                                String str4 = null;
                                String str5 = null;
                                while (dVar.e0()) {
                                    int u03 = dVar.u0(i.f12525a);
                                    if (u03 != 0) {
                                        ArrayList arrayList6 = arrayList4;
                                        if (u03 != 1) {
                                            if (u03 != 2) {
                                                if (u03 != 3) {
                                                    dVar.y0();
                                                    dVar.B0();
                                                } else {
                                                    dVar.i0();
                                                }
                                            } else {
                                                str5 = dVar.n0();
                                            }
                                        } else {
                                            str4 = dVar.n0();
                                        }
                                        arrayList4 = arrayList6;
                                    } else {
                                        str3 = dVar.n0();
                                    }
                                }
                                dVar.M();
                                hashMap5.put(str4, new z5.c(str3, str4, str5));
                                arrayList4 = arrayList4;
                            }
                            dVar.C();
                        }
                    }
                    arrayList = arrayList4;
                    dVar.M();
                    f10 = c10;
                    hashMap = hashMap5;
                    iVar = iVar3;
                    i10 = i12;
                    eVar = eVar4;
                    f19 = f22;
                    f20 = f11;
                    f21 = f12;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 9:
                    f11 = f20;
                    f12 = f21;
                    dVar.a();
                    while (dVar.e0()) {
                        c.a aVar2 = h.f12523a;
                        ArrayList arrayList7 = new ArrayList();
                        dVar.h();
                        double d5 = 0.0d;
                        String str6 = null;
                        String str7 = null;
                        char c11 = 0;
                        while (dVar.e0()) {
                            int u04 = dVar.u0(h.f12523a);
                            if (u04 != 0) {
                                if (u04 != 1) {
                                    if (u04 != 2) {
                                        if (u04 != 3) {
                                            if (u04 != 4) {
                                                if (u04 != 5) {
                                                    dVar.y0();
                                                    dVar.B0();
                                                } else {
                                                    dVar.h();
                                                    while (dVar.e0()) {
                                                        if (dVar.u0(h.f12524b) != 0) {
                                                            dVar.y0();
                                                            dVar.B0();
                                                        } else {
                                                            dVar.a();
                                                            while (dVar.e0()) {
                                                                arrayList7.add((b6.n) f.a(dVar, cVar));
                                                            }
                                                            dVar.C();
                                                        }
                                                    }
                                                    dVar.M();
                                                }
                                            } else {
                                                str7 = dVar.n0();
                                            }
                                        } else {
                                            str6 = dVar.n0();
                                        }
                                    } else {
                                        d5 = dVar.i0();
                                    }
                                } else {
                                    dVar.i0();
                                }
                            } else {
                                c11 = dVar.n0().charAt(0);
                            }
                        }
                        dVar.M();
                        z5.d dVar2 = new z5.d(arrayList7, c11, d5, str6, str7);
                        iVar3.e(dVar2.hashCode(), dVar2);
                    }
                    dVar.C();
                    f10 = c10;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    eVar = eVar4;
                    f19 = f22;
                    f20 = f11;
                    f21 = f12;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                case 10:
                    dVar.a();
                    while (dVar.e0()) {
                        dVar.h();
                        String str8 = null;
                        float f24 = 0.0f;
                        float f25 = 0.0f;
                        while (dVar.e0()) {
                            int u05 = dVar.u0(f12544d);
                            if (u05 != 0) {
                                f14 = f21;
                                if (u05 != 1) {
                                    if (u05 != 2) {
                                        dVar.y0();
                                        dVar.B0();
                                    } else {
                                        f15 = f20;
                                        f25 = (float) dVar.i0();
                                    }
                                } else {
                                    f15 = f20;
                                    f24 = (float) dVar.i0();
                                }
                                f20 = f15;
                            } else {
                                f14 = f21;
                                str8 = dVar.n0();
                            }
                            f21 = f14;
                        }
                        dVar.M();
                        arrayList4.add(new z5.h(str8, f24, f25));
                        f20 = f20;
                        f21 = f21;
                    }
                    f11 = f20;
                    f12 = f21;
                    dVar.C();
                    f10 = c10;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    eVar = eVar4;
                    f19 = f22;
                    f20 = f11;
                    f21 = f12;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
                default:
                    f10 = c10;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    iVar = iVar3;
                    i10 = i12;
                    f11 = f20;
                    f12 = f21;
                    eVar = eVar4;
                    dVar.y0();
                    dVar.B0();
                    f19 = f22;
                    f20 = f11;
                    f21 = f12;
                    eVar4 = eVar;
                    c10 = f10;
                    arrayList4 = arrayList;
                    hashMap5 = hashMap;
                    iVar3 = iVar;
                    i12 = i10;
                    break;
            }
        }
        float f26 = c10;
        cVar.f32058j = new Rect(0, 0, (int) (i13 * f26), (int) (i12 * f26));
        cVar.f32059k = f20;
        cVar.f32060l = f21;
        cVar.f32061m = f19;
        cVar.f32057i = arrayList3;
        cVar.h = eVar4;
        cVar.f32052c = hashMap3;
        cVar.f32053d = hashMap4;
        cVar.f32056g = iVar3;
        cVar.f32054e = hashMap5;
        cVar.f32055f = arrayList4;
        return cVar;
    }
}
