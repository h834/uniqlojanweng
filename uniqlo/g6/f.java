package g6;

import android.graphics.PointF;
import java.util.ArrayList;
import w5.j;

/* compiled from: MiscUtils.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final PointF f14641a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static int c(float f10, float f11) {
        boolean z10;
        int i10 = (int) f10;
        int i11 = (int) f11;
        int i12 = i10 / i11;
        if ((i10 ^ i11) >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i13 = i10 % i11;
        if (!z10 && i13 != 0) {
            i12--;
        }
        return i10 - (i11 * i12);
    }

    public static void d(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2, j jVar) {
        if (eVar.a(i10, jVar.getName())) {
            String name = jVar.getName();
            eVar2.getClass();
            z5.e eVar3 = new z5.e(eVar2);
            eVar3.f38066a.add(name);
            z5.e eVar4 = new z5.e(eVar3);
            eVar4.f38067b = jVar;
            arrayList.add(eVar4);
        }
    }
}
