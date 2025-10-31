package e6;

import android.graphics.Color;
import android.graphics.PointF;
import f6.c;
import java.util.ArrayList;

/* compiled from: JsonUtils.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final c.a f12532a = c.a.a("x", "y");

    /* compiled from: JsonUtils.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12533a;

        static {
            int[] iArr = new int[c.b.values().length];
            f12533a = iArr;
            try {
                iArr[c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12533a[c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12533a[c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static int a(f6.c cVar) {
        cVar.a();
        int i02 = (int) (cVar.i0() * 255.0d);
        int i03 = (int) (cVar.i0() * 255.0d);
        int i04 = (int) (cVar.i0() * 255.0d);
        while (cVar.e0()) {
            cVar.B0();
        }
        cVar.C();
        return Color.argb(255, i02, i03, i04);
    }

    public static PointF b(f6.c cVar, float f10) {
        int i10 = a.f12533a[cVar.s0().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    cVar.h();
                    float f11 = 0.0f;
                    float f12 = 0.0f;
                    while (cVar.e0()) {
                        int u02 = cVar.u0(f12532a);
                        if (u02 != 0) {
                            if (u02 != 1) {
                                cVar.y0();
                                cVar.B0();
                            } else {
                                f12 = d(cVar);
                            }
                        } else {
                            f11 = d(cVar);
                        }
                    }
                    cVar.M();
                    return new PointF(f11 * f10, f12 * f10);
                }
                throw new IllegalArgumentException("Unknown point starts with " + cVar.s0());
            }
            cVar.a();
            float i02 = (float) cVar.i0();
            float i03 = (float) cVar.i0();
            while (cVar.s0() != c.b.END_ARRAY) {
                cVar.B0();
            }
            cVar.C();
            return new PointF(i02 * f10, i03 * f10);
        }
        float i04 = (float) cVar.i0();
        float i05 = (float) cVar.i0();
        while (cVar.e0()) {
            cVar.B0();
        }
        return new PointF(i04 * f10, i05 * f10);
    }

    public static ArrayList c(f6.c cVar, float f10) {
        ArrayList arrayList = new ArrayList();
        cVar.a();
        while (cVar.s0() == c.b.BEGIN_ARRAY) {
            cVar.a();
            arrayList.add(b(cVar, f10));
            cVar.C();
        }
        cVar.C();
        return arrayList;
    }

    public static float d(f6.c cVar) {
        c.b s02 = cVar.s0();
        int i10 = a.f12533a[s02.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                cVar.a();
                float i02 = (float) cVar.i0();
                while (cVar.e0()) {
                    cVar.B0();
                }
                cVar.C();
                return i02;
            }
            throw new IllegalArgumentException("Unknown value for token of type " + s02);
        }
        return (float) cVar.i0();
    }
}
