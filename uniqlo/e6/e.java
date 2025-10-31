package e6;

import android.graphics.Color;
import f6.c;

/* compiled from: ColorParser.java */
/* loaded from: classes.dex */
public final class e implements d0<Integer> {

    /* renamed from: a, reason: collision with root package name */
    public static final e f12519a = new e();

    @Override // e6.d0
    public final Integer e(f6.c cVar, float f10) {
        boolean z10;
        if (cVar.s0() == c.b.BEGIN_ARRAY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.a();
        }
        double i02 = cVar.i0();
        double i03 = cVar.i0();
        double i04 = cVar.i0();
        double i05 = cVar.i0();
        if (z10) {
            cVar.C();
        }
        if (i02 <= 1.0d && i03 <= 1.0d && i04 <= 1.0d) {
            i02 *= 255.0d;
            i03 *= 255.0d;
            i04 *= 255.0d;
            if (i05 <= 1.0d) {
                i05 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) i05, (int) i02, (int) i03, (int) i04));
    }
}
