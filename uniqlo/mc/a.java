package mc;

import androidx.annotation.NonNull;

/* compiled from: Arrangement.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f23160a;

    /* renamed from: b, reason: collision with root package name */
    public float f23161b;

    /* renamed from: c, reason: collision with root package name */
    public int f23162c;

    /* renamed from: d, reason: collision with root package name */
    public int f23163d;

    /* renamed from: e, reason: collision with root package name */
    public float f23164e;

    /* renamed from: f, reason: collision with root package name */
    public float f23165f;

    /* renamed from: g, reason: collision with root package name */
    public final int f23166g;
    public final float h;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r6 > r3.f23161b) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ca, code lost:
    
        if (r3.f23165f <= r3.f23161b) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        float f16;
        float f17;
        boolean z10;
        float abs;
        this.f23160a = i10;
        if (f10 < f11) {
            f10 = f11;
        } else if (f10 > f12) {
            f10 = f12;
        }
        this.f23161b = f10;
        this.f23162c = i11;
        this.f23164e = f13;
        this.f23163d = i12;
        this.f23165f = f14;
        this.f23166g = i13;
        float f18 = i13;
        float f19 = (f13 * i12) + (f14 * f18);
        float f20 = i11;
        float f21 = f15 - ((f20 * f10) + f19);
        if (i11 > 0 && f21 > 0.0f) {
            this.f23161b = Math.min(f21 / f20, f12 - f10) + f10;
        } else if (i11 > 0 && f21 < 0.0f) {
            this.f23161b = Math.max(f21 / f20, f11 - f10) + f10;
        }
        int i14 = this.f23162c;
        if (i14 > 0) {
            f16 = this.f23161b;
        } else {
            f16 = 0.0f;
        }
        this.f23161b = f16;
        int i15 = this.f23163d;
        if (i14 > 0) {
            f17 = f16;
        } else {
            f17 = 0.0f;
        }
        float f22 = i15;
        float f23 = f22 / 2.0f;
        float f24 = (f15 - ((i14 + f23) * f17)) / (f23 + f18);
        this.f23165f = f24;
        float f25 = (f16 + f24) / 2.0f;
        this.f23164e = f25;
        if (i15 > 0 && f24 != f14) {
            float f26 = (f14 - f24) * f18;
            float min = Math.min(Math.abs(f26), f25 * 0.1f * f22);
            if (f26 > 0.0f) {
                this.f23164e -= min / this.f23163d;
                this.f23165f = (min / f18) + this.f23165f;
            } else {
                this.f23164e = (min / this.f23163d) + this.f23164e;
                this.f23165f -= min / f18;
            }
        }
        if (i13 > 0 && this.f23162c > 0 && this.f23163d > 0) {
            float f27 = this.f23165f;
            float f28 = this.f23164e;
            if (f27 > f28) {
            }
            z10 = false;
        } else {
            if (i13 > 0) {
                if (this.f23162c > 0) {
                }
            }
            z10 = true;
        }
        if (!z10) {
            abs = Float.MAX_VALUE;
        } else {
            abs = i10 * Math.abs(f14 - this.f23165f);
        }
        this.h = abs;
    }

    public static a a(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = i14;
                    int i16 = length2;
                    int i17 = i12;
                    int i18 = length;
                    a aVar2 = new a(i10, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    float f16 = aVar2.h;
                    if (aVar == null || f16 < aVar.h) {
                        if (f16 == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    i10++;
                    i14 = i15 + 1;
                    length2 = i16;
                    i12 = i17;
                    length = i18;
                }
                i12++;
            }
        }
        return aVar;
    }

    @NonNull
    public final String toString() {
        return "Arrangement [priority=" + this.f23160a + ", smallCount=" + this.f23162c + ", smallSize=" + this.f23161b + ", mediumCount=" + this.f23163d + ", mediumSize=" + this.f23164e + ", largeCount=" + this.f23166g + ", largeSize=" + this.f23165f + ", cost=" + this.h + "]";
    }
}
