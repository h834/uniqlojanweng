package e6;

import android.graphics.PointF;
import f6.c;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: ShapeDataParser.java */
/* loaded from: classes.dex */
public final class x implements d0<b6.l> {

    /* renamed from: a, reason: collision with root package name */
    public static final x f12551a = new x();

    /* renamed from: b, reason: collision with root package name */
    public static final c.a f12552b = c.a.a("c", "v", "i", "o");

    @Override // e6.d0
    public final b6.l e(f6.c cVar, float f10) {
        if (cVar.s0() == c.b.BEGIN_ARRAY) {
            cVar.a();
        }
        cVar.h();
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        boolean z10 = false;
        while (cVar.e0()) {
            int u02 = cVar.u0(f12552b);
            if (u02 != 0) {
                if (u02 != 1) {
                    if (u02 != 2) {
                        if (u02 != 3) {
                            cVar.y0();
                            cVar.B0();
                        } else {
                            arrayList3 = m.c(cVar, f10);
                        }
                    } else {
                        arrayList2 = m.c(cVar, f10);
                    }
                } else {
                    arrayList = m.c(cVar, f10);
                }
            } else {
                z10 = cVar.h0();
            }
        }
        cVar.M();
        if (cVar.s0() == c.b.END_ARRAY) {
            cVar.C();
        }
        if (arrayList != null && arrayList2 != null && arrayList3 != null) {
            if (arrayList.isEmpty()) {
                return new b6.l(new PointF(), false, Collections.emptyList());
            }
            int size = arrayList.size();
            PointF pointF = (PointF) arrayList.get(0);
            ArrayList arrayList4 = new ArrayList(size);
            for (int i10 = 1; i10 < size; i10++) {
                PointF pointF2 = (PointF) arrayList.get(i10);
                int i11 = i10 - 1;
                arrayList4.add(new z5.a(g6.f.a((PointF) arrayList.get(i11), (PointF) arrayList3.get(i11)), g6.f.a(pointF2, (PointF) arrayList2.get(i10)), pointF2));
            }
            if (z10) {
                PointF pointF3 = (PointF) arrayList.get(0);
                int i12 = size - 1;
                arrayList4.add(new z5.a(g6.f.a((PointF) arrayList.get(i12), (PointF) arrayList3.get(i12)), g6.f.a(pointF3, (PointF) arrayList2.get(0)), pointF3));
            }
            return new b6.l(pointF, z10, arrayList4);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
