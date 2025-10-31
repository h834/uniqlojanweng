package ii;

import com.google.android.gms.common.api.a;
import hi.q;

/* compiled from: AbstractRSSReader.java */
/* loaded from: classes2.dex */
public abstract class a extends q {

    /* renamed from: b, reason: collision with root package name */
    public final int[] f17002b;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f17005e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f17006f;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f17001a = new int[4];

    /* renamed from: c, reason: collision with root package name */
    public final float[] f17003c = new float[4];

    /* renamed from: d, reason: collision with root package name */
    public final float[] f17004d = new float[4];

    public a() {
        int[] iArr = new int[8];
        this.f17002b = iArr;
        this.f17005e = new int[iArr.length / 2];
        this.f17006f = new int[iArr.length / 2];
    }

    public static void h(float[] fArr, int[] iArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 < f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] - 1;
    }

    public static void i(float[] fArr, int[] iArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 > f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] + 1;
    }

    public static boolean j(int[] iArr) {
        float f10 = (iArr[0] + iArr[1]) / ((iArr[2] + r1) + iArr[3]);
        if (f10 >= 0.7916667f && f10 <= 0.89285713f) {
            int i10 = a.e.API_PRIORITY_OTHER;
            int i11 = Integer.MIN_VALUE;
            for (int i12 : iArr) {
                if (i12 > i11) {
                    i11 = i12;
                }
                if (i12 < i10) {
                    i10 = i12;
                }
            }
            if (i11 < i10 * 10) {
                return true;
            }
        }
        return false;
    }
}
