package rc;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import bd.b;

/* compiled from: MaterialColors.java */
/* loaded from: classes2.dex */
public final class a {
    public static int a(@NonNull Context context, int i10, int i11) {
        Integer num;
        int i12;
        TypedValue a10 = b.a(context, i10);
        if (a10 != null) {
            int i13 = a10.resourceId;
            if (i13 != 0) {
                i12 = j0.a.getColor(context, i13);
            } else {
                i12 = a10.data;
            }
            num = Integer.valueOf(i12);
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return i11;
    }

    public static int b(@NonNull View view, int i10) {
        Context context = view.getContext();
        TypedValue c10 = b.c(i10, view.getContext(), view.getClass().getCanonicalName());
        int i11 = c10.resourceId;
        if (i11 != 0) {
            return j0.a.getColor(context, i11);
        }
        return c10.data;
    }

    public static boolean c(int i10) {
        boolean z10;
        double pow;
        double pow2;
        double pow3;
        if (i10 != 0) {
            ThreadLocal<double[]> threadLocal = m0.a.f23012a;
            double[] dArr = threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i10);
            int green = Color.green(i10);
            int blue = Color.blue(i10);
            if (dArr.length == 3) {
                double d5 = red / 255.0d;
                if (d5 < 0.04045d) {
                    pow = d5 / 12.92d;
                } else {
                    pow = Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
                }
                double d10 = green / 255.0d;
                if (d10 < 0.04045d) {
                    pow2 = d10 / 12.92d;
                } else {
                    pow2 = Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
                }
                double d11 = blue / 255.0d;
                if (d11 < 0.04045d) {
                    pow3 = d11 / 12.92d;
                } else {
                    pow3 = Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
                }
                z10 = false;
                dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
                double d12 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
                dArr[1] = d12;
                dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
                if (d12 / 100.0d > 0.5d) {
                    return true;
                }
            } else {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
        } else {
            z10 = false;
        }
        return z10;
    }

    public static int d(float f10, int i10, int i11) {
        return m0.a.b(m0.a.c(i11, Math.round(Color.alpha(i11) * f10)), i10);
    }
}
