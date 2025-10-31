package si;

import java.util.ArrayList;
import java.util.Iterator;
import sh.n;

/* compiled from: AlignmentPatternFinder.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final zh.b f30827a;

    /* renamed from: c, reason: collision with root package name */
    public final int f30829c;

    /* renamed from: d, reason: collision with root package name */
    public final int f30830d;

    /* renamed from: e, reason: collision with root package name */
    public final int f30831e;

    /* renamed from: f, reason: collision with root package name */
    public final int f30832f;

    /* renamed from: g, reason: collision with root package name */
    public final float f30833g;

    /* renamed from: i, reason: collision with root package name */
    public final n f30834i;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f30828b = new ArrayList(5);
    public final int[] h = new int[3];

    public b(zh.b bVar, int i10, int i11, int i12, int i13, float f10, n nVar) {
        this.f30827a = bVar;
        this.f30829c = i10;
        this.f30830d = i11;
        this.f30831e = i12;
        this.f30832f = i13;
        this.f30833g = f10;
        this.f30834i = nVar;
    }

    public final boolean a(int[] iArr) {
        float f10 = this.f30833g;
        float f11 = f10 / 2.0f;
        for (int i10 = 0; i10 < 3; i10++) {
            if (Math.abs(f10 - iArr[i10]) >= f11) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[LOOP:4: B:49:0x00c2->B:66:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a b(int i10, int i11, int[] iArr) {
        float f10;
        boolean z10;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = i12 + i13 + iArr[2];
        float f11 = (i11 - r5) - (i13 / 2.0f);
        int i15 = (int) f11;
        int i16 = i13 * 2;
        zh.b bVar = this.f30827a;
        int i17 = bVar.f38385b;
        int[] iArr2 = this.h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        int i18 = i10;
        while (i18 >= 0 && bVar.c(i15, i18)) {
            int i19 = iArr2[1];
            if (i19 > i16) {
                break;
            }
            iArr2[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && iArr2[1] <= i16) {
            while (i18 >= 0 && !bVar.c(i15, i18)) {
                int i20 = iArr2[0];
                if (i20 > i16) {
                    break;
                }
                iArr2[0] = i20 + 1;
                i18--;
            }
            if (iArr2[0] <= i16) {
                int i21 = i10 + 1;
                while (i21 < i17 && bVar.c(i15, i21)) {
                    int i22 = iArr2[1];
                    if (i22 > i16) {
                        break;
                    }
                    iArr2[1] = i22 + 1;
                    i21++;
                }
                if (i21 != i17 && iArr2[1] <= i16) {
                    while (i21 < i17 && !bVar.c(i15, i21)) {
                        int i23 = iArr2[2];
                        if (i23 > i16) {
                            break;
                        }
                        iArr2[2] = i23 + 1;
                        i21++;
                    }
                    int i24 = iArr2[2];
                    if (i24 <= i16 && Math.abs(((iArr2[0] + iArr2[1]) + i24) - i14) * 5 < i14 * 2 && a(iArr2)) {
                        f10 = (i21 - iArr2[2]) - (iArr2[1] / 2.0f);
                        if (Float.isNaN(f10)) {
                            float f12 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
                            ArrayList arrayList = this.f30828b;
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                a aVar = (a) it.next();
                                float abs = Math.abs(f10 - aVar.f30825b);
                                float f13 = aVar.f30826c;
                                float f14 = aVar.f30824a;
                                if (abs <= f12 && Math.abs(f11 - f14) <= f12) {
                                    float abs2 = Math.abs(f12 - f13);
                                    if (abs2 <= 1.0f || abs2 <= f13) {
                                        z10 = true;
                                        if (!z10) {
                                            return new a((f14 + f11) / 2.0f, (aVar.f30825b + f10) / 2.0f, (f13 + f12) / 2.0f);
                                        }
                                    }
                                }
                                z10 = false;
                                if (!z10) {
                                }
                            }
                            a aVar2 = new a(f11, f10, f12);
                            arrayList.add(aVar2);
                            n nVar = this.f30834i;
                            if (nVar != null) {
                                nVar.a(aVar2);
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                }
            }
        }
        f10 = Float.NaN;
        if (Float.isNaN(f10)) {
        }
    }
}
