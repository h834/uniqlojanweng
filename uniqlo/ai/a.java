package ai;

import ac.g;
import com.google.zxing.NotFoundException;
import sh.m;
import zh.b;

/* compiled from: WhiteRectangleDetector.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f1016a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1017b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1018c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1019d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1020e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1021f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1022g;

    public a(b bVar, int i10, int i11, int i12) {
        this.f1016a = bVar;
        int i13 = bVar.f38385b;
        this.f1017b = i13;
        int i14 = bVar.f38384a;
        this.f1018c = i14;
        int i15 = i10 / 2;
        int i16 = i11 - i15;
        this.f1019d = i16;
        int i17 = i11 + i15;
        this.f1020e = i17;
        int i18 = i12 - i15;
        this.f1022g = i18;
        int i19 = i12 + i15;
        this.f1021f = i19;
        if (i18 < 0 || i16 < 0 || i19 >= i13 || i17 >= i14) {
            throw NotFoundException.f10502c;
        }
    }

    public final boolean a(int i10, int i11, int i12, boolean z10) {
        b bVar = this.f1016a;
        if (z10) {
            while (i10 <= i11) {
                if (bVar.c(i10, i12)) {
                    return true;
                }
                i10++;
            }
            return false;
        }
        while (i10 <= i11) {
            if (bVar.c(i12, i10)) {
                return true;
            }
            i10++;
        }
        return false;
    }

    public final m[] b() {
        int i10;
        boolean z10;
        int i11;
        int i12 = this.f1019d;
        int i13 = this.f1020e;
        int i14 = this.f1022g;
        int i15 = this.f1021f;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = true;
        do {
            i10 = this.f1018c;
            if (z15) {
                boolean z16 = false;
                boolean z17 = true;
                while (true) {
                    if ((z17 || !z11) && i13 < i10) {
                        z17 = a(i14, i15, i13, false);
                        if (z17) {
                            i13++;
                            z11 = true;
                            z16 = true;
                        } else if (!z11) {
                            i13++;
                        }
                    }
                }
                if (i13 >= i10) {
                    break;
                }
                boolean z18 = true;
                while (true) {
                    i11 = this.f1017b;
                    if ((z18 || !z12) && i15 < i11) {
                        z18 = a(i12, i13, i15, true);
                        if (z18) {
                            i15++;
                            z12 = true;
                            z16 = true;
                        } else if (!z12) {
                            i15++;
                        }
                    }
                }
                if (i15 >= i11) {
                    break;
                }
                boolean z19 = true;
                while (true) {
                    if ((z19 || !z13) && i12 >= 0) {
                        z19 = a(i14, i15, i12, false);
                        if (z19) {
                            i12--;
                            z13 = true;
                            z16 = true;
                        } else if (!z13) {
                            i12--;
                        }
                    }
                }
                if (i12 < 0) {
                    break;
                }
                z15 = z16;
                boolean z20 = true;
                while (true) {
                    if ((z20 || !z14) && i14 >= 0) {
                        z20 = a(i12, i13, i14, true);
                        if (z20) {
                            i14--;
                            z15 = true;
                            z14 = true;
                        } else if (!z14) {
                            i14--;
                        }
                    }
                }
            } else {
                z10 = false;
                break;
            }
        } while (i14 >= 0);
        z10 = true;
        if (!z10) {
            int i16 = i13 - i12;
            m mVar = null;
            m mVar2 = null;
            for (int i17 = 1; mVar2 == null && i17 < i16; i17++) {
                mVar2 = c(i12, i15 - i17, i12 + i17, i15);
            }
            if (mVar2 != null) {
                m mVar3 = null;
                for (int i18 = 1; mVar3 == null && i18 < i16; i18++) {
                    mVar3 = c(i12, i14 + i18, i12 + i18, i14);
                }
                if (mVar3 != null) {
                    m mVar4 = null;
                    for (int i19 = 1; mVar4 == null && i19 < i16; i19++) {
                        mVar4 = c(i13, i14 + i19, i13 - i19, i14);
                    }
                    if (mVar4 != null) {
                        for (int i20 = 1; mVar == null && i20 < i16; i20++) {
                            mVar = c(i13, i15 - i20, i13 - i20, i15);
                        }
                        if (mVar != null) {
                            float f10 = i10 / 2.0f;
                            float f11 = mVar.f30824a;
                            float f12 = mVar2.f30824a;
                            float f13 = mVar4.f30824a;
                            float f14 = mVar3.f30824a;
                            float f15 = mVar.f30825b;
                            float f16 = mVar2.f30825b;
                            float f17 = mVar4.f30825b;
                            float f18 = mVar3.f30825b;
                            if (f11 < f10) {
                                return new m[]{new m(f14 - 1.0f, f18 + 1.0f), new m(f12 + 1.0f, f16 + 1.0f), new m(f13 - 1.0f, f17 - 1.0f), new m(f11 + 1.0f, f15 - 1.0f)};
                            }
                            return new m[]{new m(f14 + 1.0f, f18 + 1.0f), new m(f12 + 1.0f, f16 - 1.0f), new m(f13 - 1.0f, f17 + 1.0f), new m(f11 - 1.0f, f15 - 1.0f)};
                        }
                        throw NotFoundException.f10502c;
                    }
                    throw NotFoundException.f10502c;
                }
                throw NotFoundException.f10502c;
            }
            throw NotFoundException.f10502c;
        }
        throw NotFoundException.f10502c;
    }

    public final m c(float f10, float f11, float f12, float f13) {
        double d5 = f10 - f12;
        double d10 = f11 - f13;
        int A = g.A((float) Math.sqrt((d10 * d10) + (d5 * d5)));
        float f14 = A;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i10 = 0; i10 < A; i10++) {
            float f17 = i10;
            int A2 = g.A((f17 * f15) + f10);
            int A3 = g.A((f17 * f16) + f11);
            if (this.f1016a.c(A2, A3)) {
                return new m(A2, A3);
            }
        }
        return null;
    }

    public a(b bVar) {
        this(bVar, 10, bVar.f38384a / 2, bVar.f38385b / 2);
    }
}
