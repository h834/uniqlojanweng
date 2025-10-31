package e6;

import android.graphics.PointF;
import f6.c;
import java.util.List;

/* compiled from: AnimatableTransformParser.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c.a f12515a = c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* renamed from: b, reason: collision with root package name */
    public static final c.a f12516b = c.a.a("k");

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01bb, code lost:
    
        if (r0 != false) goto L88;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0030. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a6.g a(f6.d dVar, u5.c cVar) {
        boolean z10;
        boolean z11;
        t2.c cVar2;
        a6.h hVar;
        boolean z12;
        a6.h hVar2;
        boolean z13;
        boolean z14;
        a6.a aVar;
        boolean z15;
        a6.b bVar;
        boolean z16;
        a6.b bVar2;
        boolean z17;
        a6.h hVar3;
        List list;
        a6.b bVar3;
        a6.a aVar2;
        if (dVar.s0() == c.b.BEGIN_OBJECT) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.h();
        }
        a6.b bVar4 = null;
        a6.a aVar3 = null;
        a6.h hVar4 = null;
        a6.b bVar5 = null;
        a6.b bVar6 = null;
        t2.c cVar3 = null;
        a6.d dVar2 = null;
        a6.b bVar7 = null;
        a6.b bVar8 = null;
        while (dVar.e0()) {
            switch (dVar.u0(f12515a)) {
                case 0:
                    a6.a aVar4 = aVar3;
                    hVar3 = hVar4;
                    dVar.h();
                    while (dVar.e0()) {
                        if (dVar.u0(f12516b) != 0) {
                            dVar.y0();
                            dVar.B0();
                        } else {
                            cVar3 = a.a(dVar, cVar);
                        }
                    }
                    dVar.M();
                    aVar3 = aVar4;
                    hVar4 = hVar3;
                    break;
                case 1:
                    hVar4 = a.b(dVar, cVar);
                    break;
                case 2:
                    hVar3 = hVar4;
                    aVar3 = new a6.a(1, o.a(1.0f, cVar, w.f12550a, dVar));
                    hVar4 = hVar3;
                    break;
                case 3:
                    cVar.a("Lottie doesn't support 3D layers.");
                    a6.b k10 = nd.d.k(dVar, cVar, false);
                    list = (List) k10.f6727b;
                    if (!list.isEmpty()) {
                        bVar3 = k10;
                        aVar2 = aVar3;
                        hVar3 = hVar4;
                        list.add(new h6.a(cVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(cVar.f32060l)));
                    } else {
                        bVar3 = k10;
                        aVar2 = aVar3;
                        hVar3 = hVar4;
                        if (((h6.a) list.get(0)).f15573b == 0) {
                            list.set(0, new h6.a(cVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(cVar.f32060l)));
                        }
                    }
                    bVar4 = bVar3;
                    aVar3 = aVar2;
                    hVar4 = hVar3;
                    break;
                case 4:
                    a6.b k102 = nd.d.k(dVar, cVar, false);
                    list = (List) k102.f6727b;
                    if (!list.isEmpty()) {
                    }
                    bVar4 = bVar3;
                    aVar3 = aVar2;
                    hVar4 = hVar3;
                    break;
                case 5:
                    dVar2 = nd.d.l(dVar, cVar);
                    break;
                case 6:
                    bVar7 = nd.d.k(dVar, cVar, false);
                    break;
                case 7:
                    bVar8 = nd.d.k(dVar, cVar, false);
                    break;
                case 8:
                    bVar6 = nd.d.k(dVar, cVar, false);
                    break;
                case 9:
                    bVar5 = nd.d.k(dVar, cVar, false);
                    break;
                default:
                    dVar.y0();
                    dVar.B0();
                    break;
            }
        }
        a6.a aVar5 = aVar3;
        a6.h hVar5 = hVar4;
        if (z10) {
            dVar.M();
        }
        if (cVar3 != null && (!cVar3.k() || !((PointF) ((h6.a) ((List) cVar3.f31409a).get(0)).f15573b).equals(0.0f, 0.0f))) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            hVar = hVar5;
            cVar2 = null;
        } else {
            cVar2 = cVar3;
            hVar = hVar5;
        }
        if (hVar != null && ((hVar instanceof a6.f) || !hVar.k() || !((PointF) ((h6.a) hVar.i().get(0)).f15573b).equals(0.0f, 0.0f))) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            hVar2 = null;
        } else {
            hVar2 = hVar;
        }
        if (bVar4 != null && (!bVar4.k() || ((Float) ((h6.a) ((List) bVar4.f6727b).get(0)).f15573b).floatValue() != 0.0f)) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            bVar4 = null;
        }
        if (aVar5 != null) {
            if (aVar5.k()) {
                h6.d dVar3 = (h6.d) ((h6.a) ((List) aVar5.f6727b).get(0)).f15573b;
                if (dVar3.f15590a == 1.0f && dVar3.f15591b == 1.0f) {
                    z17 = true;
                } else {
                    z17 = false;
                }
            }
            z14 = false;
            if (!z14) {
                aVar = null;
            } else {
                aVar = aVar5;
            }
            if (bVar6 == null && (!bVar6.k() || ((Float) ((h6.a) ((List) bVar6.f6727b).get(0)).f15573b).floatValue() != 0.0f)) {
                z15 = false;
            } else {
                z15 = true;
            }
            if (!z15) {
                bVar = null;
            } else {
                bVar = bVar6;
            }
            if (bVar5 == null && (!bVar5.k() || ((Float) ((h6.a) ((List) bVar5.f6727b).get(0)).f15573b).floatValue() != 0.0f)) {
                z16 = false;
            } else {
                z16 = true;
            }
            if (!z16) {
                bVar2 = null;
            } else {
                bVar2 = bVar5;
            }
            return new a6.g(cVar2, hVar2, aVar, bVar4, dVar2, bVar7, bVar8, bVar, bVar2);
        }
        z14 = true;
        if (!z14) {
        }
        if (bVar6 == null) {
        }
        z15 = true;
        if (!z15) {
        }
        if (bVar5 == null) {
        }
        z16 = true;
        if (!z16) {
        }
        return new a6.g(cVar2, hVar2, aVar, bVar4, dVar2, bVar7, bVar8, bVar, bVar2);
    }
}
