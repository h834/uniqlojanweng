package b3;

import java.lang.reflect.Array;

/* compiled from: ParsableNalUnitBitArray.java */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public int f6425a;

    /* renamed from: b, reason: collision with root package name */
    public int f6426b;

    /* renamed from: c, reason: collision with root package name */
    public int f6427c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6428d;

    public /* synthetic */ b0(int i10, int i11) {
        d2.l[] lVarArr = new d2.l[i10];
        this.f6428d = lVarArr;
        int length = lVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            ((d2.l[]) this.f6428d)[i12] = new d2.l(((i11 + 4) * 17) + 1, 3);
        }
        this.f6427c = i11 * 17;
        this.f6426b = i10;
        this.f6425a = -1;
    }

    public final void a() {
        boolean z10;
        int i10;
        int i11 = this.f6426b;
        if (i11 >= 0 && (i11 < (i10 = this.f6425a) || (i11 == i10 && this.f6427c == 0))) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
    }

    public final boolean b(int i10) {
        int i11 = this.f6426b;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f6427c + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f6425a) {
                break;
            }
            if (j(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f6425a;
        if (i13 < i15) {
            return true;
        }
        if (i13 == i15 && i14 == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        boolean z10;
        int i10 = this.f6426b;
        int i11 = this.f6427c;
        int i12 = 0;
        while (this.f6426b < this.f6425a && !f()) {
            i12++;
        }
        if (this.f6426b == this.f6425a) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f6426b = i10;
        this.f6427c = i11;
        if (z10 || !b((i12 * 2) + 1)) {
            return false;
        }
        return true;
    }

    public final d2.l d() {
        return ((d2.l[]) this.f6428d)[this.f6425a];
    }

    public final byte[][] e(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f6426b * i11, this.f6427c * i10);
        int i12 = this.f6426b * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = (i12 - i13) - 1;
            d2.l lVar = ((d2.l[]) this.f6428d)[i13 / i11];
            int length = ((byte[]) lVar.f11328b).length * i10;
            byte[] bArr2 = new byte[length];
            for (int i15 = 0; i15 < length; i15++) {
                bArr2[i15] = ((byte[]) lVar.f11328b)[i15 / i10];
            }
            bArr[i14] = bArr2;
        }
        return bArr;
    }

    public final boolean f() {
        boolean z10;
        if ((((byte[]) this.f6428d)[this.f6426b] & (128 >> this.f6427c)) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        k();
        return z10;
    }

    public final int g(int i10) {
        int i11;
        int i12;
        this.f6427c += i10;
        int i13 = 0;
        while (true) {
            i11 = this.f6427c;
            i12 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.f6427c = i14;
            byte[] bArr = (byte[]) this.f6428d;
            int i15 = this.f6426b;
            i13 |= (bArr[i15] & 255) << i14;
            if (!j(i15 + 1)) {
                i12 = 1;
            }
            this.f6426b = i15 + i12;
        }
        byte[] bArr2 = (byte[]) this.f6428d;
        int i16 = this.f6426b;
        int i17 = ((-1) >>> (32 - i10)) & (i13 | ((bArr2[i16] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f6427c = 0;
            if (!j(i16 + 1)) {
                i12 = 1;
            }
            this.f6426b = i16 + i12;
        }
        a();
        return i17;
    }

    public final int h() {
        int i10 = 0;
        int i11 = 0;
        while (!f()) {
            i11++;
        }
        int i12 = (1 << i11) - 1;
        if (i11 > 0) {
            i10 = g(i11);
        }
        return i12 + i10;
    }

    public final int i() {
        int i10;
        int h = h();
        if (h % 2 == 0) {
            i10 = -1;
        } else {
            i10 = 1;
        }
        return ((h + 1) / 2) * i10;
    }

    public final boolean j(int i10) {
        if (2 <= i10 && i10 < this.f6425a) {
            Object obj = this.f6428d;
            if (((byte[]) obj)[i10] == 3 && ((byte[]) obj)[i10 - 2] == 0 && ((byte[]) obj)[i10 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        int i10 = 1;
        int i11 = this.f6427c + 1;
        this.f6427c = i11;
        if (i11 == 8) {
            this.f6427c = 0;
            int i12 = this.f6426b;
            if (j(i12 + 1)) {
                i10 = 2;
            }
            this.f6426b = i12 + i10;
        }
        a();
    }

    public final void l(int i10) {
        int i11 = this.f6426b;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f6426b = i13;
        int i14 = (i10 - (i12 * 8)) + this.f6427c;
        this.f6427c = i14;
        if (i14 > 7) {
            this.f6426b = i13 + 1;
            this.f6427c = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 <= this.f6426b) {
                if (j(i11)) {
                    this.f6426b++;
                    i11 += 2;
                }
            } else {
                a();
                return;
            }
        }
    }

    public b0(byte[] bArr, int i10, int i11) {
        this.f6428d = bArr;
        this.f6426b = i10;
        this.f6425a = i11;
        this.f6427c = 0;
        a();
    }
}
