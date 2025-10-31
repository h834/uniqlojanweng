package y;

import java.util.Arrays;
import y.b;

/* compiled from: ArrayLinkedVariables.java */
/* loaded from: classes.dex */
public final class a implements b.a {

    /* renamed from: b, reason: collision with root package name */
    public final b f36397b;

    /* renamed from: c, reason: collision with root package name */
    public final c f36398c;

    /* renamed from: a, reason: collision with root package name */
    public int f36396a = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f36399d = 8;

    /* renamed from: e, reason: collision with root package name */
    public int[] f36400e = new int[8];

    /* renamed from: f, reason: collision with root package name */
    public int[] f36401f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    public float[] f36402g = new float[8];
    public int h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f36403i = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f36404j = false;

    public a(b bVar, c cVar) {
        this.f36397b = bVar;
        this.f36398c = cVar;
    }

    @Override // y.b.a
    public final boolean a(g gVar) {
        int i10 = this.h;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f36396a; i11++) {
            if (this.f36400e[i10] == gVar.f36438b) {
                return true;
            }
            i10 = this.f36401f[i10];
        }
        return false;
    }

    @Override // y.b.a
    public final float b(g gVar, boolean z10) {
        int i10 = this.h;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f36396a) {
            if (this.f36400e[i10] == gVar.f36438b) {
                if (i10 == this.h) {
                    this.h = this.f36401f[i10];
                } else {
                    int[] iArr = this.f36401f;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    gVar.e(this.f36397b);
                }
                gVar.f36448t--;
                this.f36396a--;
                this.f36400e[i10] = -1;
                if (this.f36404j) {
                    this.f36403i = i10;
                }
                return this.f36402g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f36401f[i10];
        }
        return 0.0f;
    }

    @Override // y.b.a
    public final void c(g gVar, float f10, boolean z10) {
        if (f10 > -0.001f && f10 < 0.001f) {
            return;
        }
        int i10 = this.h;
        b bVar = this.f36397b;
        if (i10 == -1) {
            this.h = 0;
            this.f36402g[0] = f10;
            this.f36400e[0] = gVar.f36438b;
            this.f36401f[0] = -1;
            gVar.f36448t++;
            gVar.d(bVar);
            this.f36396a++;
            if (!this.f36404j) {
                int i11 = this.f36403i + 1;
                this.f36403i = i11;
                int[] iArr = this.f36400e;
                if (i11 >= iArr.length) {
                    this.f36404j = true;
                    this.f36403i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f36396a; i13++) {
            int i14 = this.f36400e[i10];
            int i15 = gVar.f36438b;
            if (i14 == i15) {
                float[] fArr = this.f36402g;
                float f11 = fArr[i10] + f10;
                if (f11 > -0.001f && f11 < 0.001f) {
                    f11 = 0.0f;
                }
                fArr[i10] = f11;
                if (f11 == 0.0f) {
                    if (i10 == this.h) {
                        this.h = this.f36401f[i10];
                    } else {
                        int[] iArr2 = this.f36401f;
                        iArr2[i12] = iArr2[i10];
                    }
                    if (z10) {
                        gVar.e(bVar);
                    }
                    if (this.f36404j) {
                        this.f36403i = i10;
                    }
                    gVar.f36448t--;
                    this.f36396a--;
                    return;
                }
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f36401f[i10];
        }
        int i16 = this.f36403i;
        int i17 = i16 + 1;
        if (this.f36404j) {
            int[] iArr3 = this.f36400e;
            if (iArr3[i16] != -1) {
                i16 = iArr3.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr4 = this.f36400e;
        if (i16 >= iArr4.length && this.f36396a < iArr4.length) {
            int i18 = 0;
            while (true) {
                int[] iArr5 = this.f36400e;
                if (i18 >= iArr5.length) {
                    break;
                }
                if (iArr5[i18] == -1) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr6 = this.f36400e;
        if (i16 >= iArr6.length) {
            i16 = iArr6.length;
            int i19 = this.f36399d * 2;
            this.f36399d = i19;
            this.f36404j = false;
            this.f36403i = i16 - 1;
            this.f36402g = Arrays.copyOf(this.f36402g, i19);
            this.f36400e = Arrays.copyOf(this.f36400e, this.f36399d);
            this.f36401f = Arrays.copyOf(this.f36401f, this.f36399d);
        }
        this.f36400e[i16] = gVar.f36438b;
        this.f36402g[i16] = f10;
        if (i12 != -1) {
            int[] iArr7 = this.f36401f;
            iArr7[i16] = iArr7[i12];
            iArr7[i12] = i16;
        } else {
            this.f36401f[i16] = this.h;
            this.h = i16;
        }
        gVar.f36448t++;
        gVar.d(bVar);
        this.f36396a++;
        if (!this.f36404j) {
            this.f36403i++;
        }
        int i20 = this.f36403i;
        int[] iArr8 = this.f36400e;
        if (i20 >= iArr8.length) {
            this.f36404j = true;
            this.f36403i = iArr8.length - 1;
        }
    }

    @Override // y.b.a
    public final void clear() {
        int i10 = this.h;
        for (int i11 = 0; i10 != -1 && i11 < this.f36396a; i11++) {
            g gVar = ((g[]) this.f36398c.f36413d)[this.f36400e[i10]];
            if (gVar != null) {
                gVar.e(this.f36397b);
            }
            i10 = this.f36401f[i10];
        }
        this.h = -1;
        this.f36403i = -1;
        this.f36404j = false;
        this.f36396a = 0;
    }

    @Override // y.b.a
    public final float d(g gVar) {
        int i10 = this.h;
        for (int i11 = 0; i10 != -1 && i11 < this.f36396a; i11++) {
            if (this.f36400e[i10] == gVar.f36438b) {
                return this.f36402g[i10];
            }
            i10 = this.f36401f[i10];
        }
        return 0.0f;
    }

    @Override // y.b.a
    public final int e() {
        return this.f36396a;
    }

    @Override // y.b.a
    public final float f(b bVar, boolean z10) {
        float d5 = d(bVar.f36405a);
        b(bVar.f36405a, z10);
        b.a aVar = bVar.f36408d;
        int e10 = aVar.e();
        for (int i10 = 0; i10 < e10; i10++) {
            g g4 = aVar.g(i10);
            c(g4, aVar.d(g4) * d5, z10);
        }
        return d5;
    }

    @Override // y.b.a
    public final g g(int i10) {
        int i11 = this.h;
        for (int i12 = 0; i11 != -1 && i12 < this.f36396a; i12++) {
            if (i12 == i10) {
                return ((g[]) this.f36398c.f36413d)[this.f36400e[i11]];
            }
            i11 = this.f36401f[i11];
        }
        return null;
    }

    @Override // y.b.a
    public final void h() {
        int i10 = this.h;
        for (int i11 = 0; i10 != -1 && i11 < this.f36396a; i11++) {
            float[] fArr = this.f36402g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f36401f[i10];
        }
    }

    @Override // y.b.a
    public final float i(int i10) {
        int i11 = this.h;
        for (int i12 = 0; i11 != -1 && i12 < this.f36396a; i12++) {
            if (i12 == i10) {
                return this.f36402g[i11];
            }
            i11 = this.f36401f[i11];
        }
        return 0.0f;
    }

    @Override // y.b.a
    public final void j(g gVar, float f10) {
        if (f10 == 0.0f) {
            b(gVar, true);
            return;
        }
        int i10 = this.h;
        b bVar = this.f36397b;
        if (i10 == -1) {
            this.h = 0;
            this.f36402g[0] = f10;
            this.f36400e[0] = gVar.f36438b;
            this.f36401f[0] = -1;
            gVar.f36448t++;
            gVar.d(bVar);
            this.f36396a++;
            if (!this.f36404j) {
                int i11 = this.f36403i + 1;
                this.f36403i = i11;
                int[] iArr = this.f36400e;
                if (i11 >= iArr.length) {
                    this.f36404j = true;
                    this.f36403i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f36396a; i13++) {
            int i14 = this.f36400e[i10];
            int i15 = gVar.f36438b;
            if (i14 == i15) {
                this.f36402g[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f36401f[i10];
        }
        int i16 = this.f36403i;
        int i17 = i16 + 1;
        if (this.f36404j) {
            int[] iArr2 = this.f36400e;
            if (iArr2[i16] != -1) {
                i16 = iArr2.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr3 = this.f36400e;
        if (i16 >= iArr3.length && this.f36396a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f36400e;
                if (i18 >= iArr4.length) {
                    break;
                }
                if (iArr4[i18] == -1) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr5 = this.f36400e;
        if (i16 >= iArr5.length) {
            i16 = iArr5.length;
            int i19 = this.f36399d * 2;
            this.f36399d = i19;
            this.f36404j = false;
            this.f36403i = i16 - 1;
            this.f36402g = Arrays.copyOf(this.f36402g, i19);
            this.f36400e = Arrays.copyOf(this.f36400e, this.f36399d);
            this.f36401f = Arrays.copyOf(this.f36401f, this.f36399d);
        }
        this.f36400e[i16] = gVar.f36438b;
        this.f36402g[i16] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f36401f;
            iArr6[i16] = iArr6[i12];
            iArr6[i12] = i16;
        } else {
            this.f36401f[i16] = this.h;
            this.h = i16;
        }
        gVar.f36448t++;
        gVar.d(bVar);
        int i20 = this.f36396a + 1;
        this.f36396a = i20;
        if (!this.f36404j) {
            this.f36403i++;
        }
        int[] iArr7 = this.f36400e;
        if (i20 >= iArr7.length) {
            this.f36404j = true;
        }
        if (this.f36403i >= iArr7.length) {
            this.f36404j = true;
            this.f36403i = iArr7.length - 1;
        }
    }

    @Override // y.b.a
    public final void k(float f10) {
        int i10 = this.h;
        for (int i11 = 0; i10 != -1 && i11 < this.f36396a; i11++) {
            float[] fArr = this.f36402g;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f36401f[i10];
        }
    }

    public final String toString() {
        int i10 = this.h;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f36396a; i11++) {
            StringBuilder o10 = a0.a.o(a0.f.h(str, " -> "));
            o10.append(this.f36402g[i10]);
            o10.append(" : ");
            StringBuilder o11 = a0.a.o(o10.toString());
            o11.append(((g[]) this.f36398c.f36413d)[this.f36400e[i10]]);
            str = o11.toString();
            i10 = this.f36401f[i10];
        }
        return str;
    }
}
