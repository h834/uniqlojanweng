package e6;

import android.graphics.Color;
import android.graphics.PointF;
import f6.c;
import java.util.ArrayList;

/* compiled from: GradientColorParser.java */
/* loaded from: classes.dex */
public final class j implements d0<b6.c> {

    /* renamed from: a, reason: collision with root package name */
    public int f12526a;

    public j(int i10) {
        this.f12526a = i10;
    }

    @Override // e6.d0
    public final b6.c e(f6.c cVar, float f10) {
        boolean z10;
        int i10;
        double d5;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (cVar.s0() == c.b.BEGIN_ARRAY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.a();
        }
        while (cVar.e0()) {
            arrayList.add(Float.valueOf((float) cVar.i0()));
        }
        if (z10) {
            cVar.C();
        }
        if (this.f12526a == -1) {
            this.f12526a = arrayList.size() / 4;
        }
        int i12 = this.f12526a;
        float[] fArr = new float[i12];
        int[] iArr = new int[i12];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = this.f12526a * 4;
            if (i13 >= i10) {
                break;
            }
            int i16 = i13 / 4;
            double floatValue = ((Float) arrayList.get(i13)).floatValue();
            int i17 = i13 % 4;
            if (i17 != 0) {
                if (i17 != 1) {
                    if (i17 != 2) {
                        if (i17 == 3) {
                            iArr[i16] = Color.argb(255, i14, i15, (int) (floatValue * 255.0d));
                        }
                    } else {
                        i15 = (int) (floatValue * 255.0d);
                    }
                } else {
                    i14 = (int) (floatValue * 255.0d);
                }
            } else {
                fArr[i16] = (float) floatValue;
            }
            i13++;
        }
        b6.c cVar2 = new b6.c(fArr, iArr);
        if (arrayList.size() > i10) {
            int size = (arrayList.size() - i10) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i18 = 0;
            while (i10 < arrayList.size()) {
                if (i10 % 2 == 0) {
                    dArr[i18] = ((Float) arrayList.get(i10)).floatValue();
                } else {
                    dArr2[i18] = ((Float) arrayList.get(i10)).floatValue();
                    i18++;
                }
                i10++;
            }
            while (true) {
                int[] iArr2 = cVar2.f6585b;
                if (i11 >= iArr2.length) {
                    break;
                }
                int i19 = iArr2[i11];
                double d10 = cVar2.f6584a[i11];
                int i20 = 1;
                while (true) {
                    if (i20 < size) {
                        int i21 = i20 - 1;
                        double d11 = dArr[i21];
                        double d12 = dArr[i20];
                        if (d12 >= d10) {
                            double d13 = dArr2[i21];
                            double d14 = dArr2[i20];
                            PointF pointF = g6.f.f14641a;
                            d5 = (((d14 - d13) * ((d10 - d11) / (d12 - d11))) + d13) * 255.0d;
                            break;
                        }
                        i20++;
                    } else {
                        d5 = dArr2[size - 1] * 255.0d;
                        break;
                    }
                }
                iArr2[i11] = Color.argb((int) d5, Color.red(i19), Color.green(i19), Color.blue(i19));
                i11++;
            }
        }
        return cVar2;
    }
}
