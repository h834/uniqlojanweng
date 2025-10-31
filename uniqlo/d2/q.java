package d2;

import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: ParsableByteArray.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f11340d = {'\r', '\n'};

    /* renamed from: e, reason: collision with root package name */
    public static final char[] f11341e = {'\n'};

    /* renamed from: f, reason: collision with root package name */
    public static final xd.x<Charset> f11342f = xd.x.q(5, wd.d.f34168a, wd.d.f34170c, wd.d.f34173f, wd.d.f34171d, wd.d.f34172e);

    /* renamed from: a, reason: collision with root package name */
    public byte[] f11343a;

    /* renamed from: b, reason: collision with root package name */
    public int f11344b;

    /* renamed from: c, reason: collision with root package name */
    public int f11345c;

    public q() {
        this.f11343a = y.f11366f;
    }

    public final int A() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        int i11 = i10 + 1;
        int i12 = (bArr[i10] & 255) << 8;
        this.f11344b = i11 + 1;
        return (bArr[i11] & 255) | i12;
    }

    public final long B() {
        int i10;
        int i11;
        long j10 = this.f11343a[this.f11344b];
        int i12 = 7;
        while (true) {
            if (i12 < 0) {
                break;
            }
            if (((1 << i12) & j10) != 0) {
                i12--;
            } else if (i12 < 6) {
                j10 &= r6 - 1;
                i11 = 7 - i12;
            } else if (i12 == 7) {
                i11 = 1;
            }
        }
        i11 = 0;
        if (i11 != 0) {
            for (i10 = 1; i10 < i11; i10++) {
                if ((this.f11343a[this.f11344b + i10] & 192) == 128) {
                    j10 = (j10 << 6) | (r3 & 63);
                } else {
                    throw new NumberFormatException(a0.f.g("Invalid UTF-8 sequence continuation byte: ", j10));
                }
            }
            this.f11344b += i11;
            return j10;
        }
        throw new NumberFormatException(a0.f.g("Invalid UTF-8 sequence first byte: ", j10));
    }

    public final Charset C() {
        int i10 = this.f11345c;
        int i11 = this.f11344b;
        if (i10 - i11 >= 3) {
            byte[] bArr = this.f11343a;
            if (bArr[i11] == -17 && bArr[i11 + 1] == -69 && bArr[i11 + 2] == -65) {
                this.f11344b = i11 + 3;
                return wd.d.f34170c;
            }
        }
        if (i10 - i11 >= 2) {
            byte[] bArr2 = this.f11343a;
            byte b9 = bArr2[i11];
            if (b9 == -2 && bArr2[i11 + 1] == -1) {
                this.f11344b = i11 + 2;
                return wd.d.f34171d;
            }
            if (b9 == -1 && bArr2[i11 + 1] == -2) {
                this.f11344b = i11 + 2;
                return wd.d.f34172e;
            }
            return null;
        }
        return null;
    }

    public final void D(int i10) {
        byte[] bArr = this.f11343a;
        if (bArr.length < i10) {
            bArr = new byte[i10];
        }
        E(bArr, i10);
    }

    public final void E(byte[] bArr, int i10) {
        this.f11343a = bArr;
        this.f11345c = i10;
        this.f11344b = 0;
    }

    public final void F(int i10) {
        boolean z10;
        if (i10 >= 0 && i10 <= this.f11343a.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        this.f11345c = i10;
    }

    public final void G(int i10) {
        boolean z10;
        if (i10 >= 0 && i10 <= this.f11345c) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        this.f11344b = i10;
    }

    public final void H(int i10) {
        G(this.f11344b + i10);
    }

    public final void a(int i10) {
        byte[] bArr = this.f11343a;
        if (i10 > bArr.length) {
            this.f11343a = Arrays.copyOf(bArr, i10);
        }
    }

    public final char b(Charset charset) {
        ac.g.b("Unsupported charset: " + charset, f11342f.contains(charset));
        return (char) (c(charset) >> 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(Charset charset) {
        boolean z10;
        byte b9;
        int i10;
        long j10;
        char c10;
        byte b10;
        int i11;
        boolean z11 = false;
        if (charset.equals(wd.d.f34170c) || charset.equals(wd.d.f34168a)) {
            int i12 = this.f11345c;
            int i13 = this.f11344b;
            if (i12 - i13 >= 1) {
                long j11 = this.f11343a[i13] & 255;
                char c11 = (char) j11;
                if (c11 == j11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aj.t.m("Out of range: %s", j11, z10);
                b9 = (byte) c11;
                i10 = 1;
                j10 = b9;
                c10 = (char) j10;
                if (c10 == j10) {
                    z11 = true;
                }
                aj.t.m("Out of range: %s", j10, z11);
                return (c10 << 16) + i10;
            }
        }
        i10 = 2;
        if (charset.equals(wd.d.f34173f) || charset.equals(wd.d.f34171d)) {
            int i14 = this.f11345c;
            int i15 = this.f11344b;
            if (i14 - i15 >= 2) {
                byte[] bArr = this.f11343a;
                byte b11 = bArr[i15];
                b10 = bArr[i15 + 1];
                i11 = b11 << 8;
                b9 = (byte) ((char) ((b10 & 255) | i11));
                j10 = b9;
                c10 = (char) j10;
                if (c10 == j10) {
                }
                aj.t.m("Out of range: %s", j10, z11);
                return (c10 << 16) + i10;
            }
        }
        if (charset.equals(wd.d.f34172e)) {
            int i16 = this.f11345c;
            int i17 = this.f11344b;
            if (i16 - i17 >= 2) {
                byte[] bArr2 = this.f11343a;
                byte b12 = bArr2[i17 + 1];
                b10 = bArr2[i17];
                i11 = b12 << 8;
                b9 = (byte) ((char) ((b10 & 255) | i11));
                j10 = b9;
                c10 = (char) j10;
                if (c10 == j10) {
                }
                aj.t.m("Out of range: %s", j10, z11);
                return (c10 << 16) + i10;
            }
        }
        return 0;
    }

    public final void d(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f11343a, this.f11344b, bArr, i10, i11);
        this.f11344b += i11;
    }

    public final char e(Charset charset, char[] cArr) {
        boolean z10;
        int c10 = c(charset);
        if (c10 != 0) {
            char c11 = (char) (c10 >> 16);
            int length = cArr.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    if (cArr[i10] == c11) {
                        z10 = true;
                        break;
                    }
                    i10++;
                } else {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                this.f11344b += c10 & 65535;
                return c11;
            }
        }
        return (char) 0;
    }

    public final int f() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = ((bArr[i10] & 255) << 24) | ((bArr[i11] & 255) << 16);
        int i14 = i12 + 1;
        int i15 = i13 | ((bArr[i12] & 255) << 8);
        this.f11344b = i14 + 1;
        return (bArr[i14] & 255) | i15;
    }

    public final String g() {
        return h(wd.d.f34170c);
    }

    public final String h(Charset charset) {
        int i10;
        ac.g.b("Unsupported charset: " + charset, f11342f.contains(charset));
        if (this.f11345c - this.f11344b == 0) {
            return null;
        }
        Charset charset2 = wd.d.f34168a;
        if (!charset.equals(charset2)) {
            C();
        }
        if (!charset.equals(wd.d.f34170c) && !charset.equals(charset2)) {
            if (!charset.equals(wd.d.f34173f) && !charset.equals(wd.d.f34172e) && !charset.equals(wd.d.f34171d)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        } else {
            i10 = 1;
        }
        int i11 = this.f11344b;
        while (true) {
            int i12 = this.f11345c;
            if (i11 < i12 - (i10 - 1)) {
                if ((charset.equals(wd.d.f34170c) || charset.equals(wd.d.f34168a)) && y.I(this.f11343a[i11])) {
                    break;
                }
                if (charset.equals(wd.d.f34173f) || charset.equals(wd.d.f34171d)) {
                    byte[] bArr = this.f11343a;
                    if (bArr[i11] == 0 && y.I(bArr[i11 + 1])) {
                        break;
                    }
                }
                if (charset.equals(wd.d.f34172e)) {
                    byte[] bArr2 = this.f11343a;
                    if (bArr2[i11 + 1] == 0 && y.I(bArr2[i11])) {
                        break;
                    }
                }
                i11 += i10;
            } else {
                i11 = i12;
                break;
            }
        }
        String t7 = t(i11 - this.f11344b, charset);
        if (this.f11344b == this.f11345c) {
            return t7;
        }
        if (e(charset, f11340d) == '\r') {
            e(charset, f11341e);
        }
        return t7;
    }

    public final int i() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i10] & 255) | ((bArr[i11] & 255) << 8);
        int i14 = i12 + 1;
        int i15 = i13 | ((bArr[i12] & 255) << 16);
        this.f11344b = i14 + 1;
        return ((bArr[i14] & 255) << 24) | i15;
    }

    public final long j() {
        byte[] bArr = this.f11343a;
        long j10 = bArr[r1] & 255;
        int i10 = this.f11344b + 1 + 1 + 1;
        long j11 = j10 | ((bArr[r2] & 255) << 8) | ((bArr[r1] & 255) << 16);
        long j12 = j11 | ((bArr[i10] & 255) << 24);
        long j13 = j12 | ((bArr[r3] & 255) << 32);
        long j14 = j13 | ((bArr[r4] & 255) << 40);
        long j15 = j14 | ((bArr[r3] & 255) << 48);
        this.f11344b = i10 + 1 + 1 + 1 + 1 + 1;
        return j15 | ((bArr[r4] & 255) << 56);
    }

    public final short k() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        this.f11344b = i11 + 1;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public final long l() {
        byte[] bArr = this.f11343a;
        long j10 = bArr[r1] & 255;
        int i10 = this.f11344b + 1 + 1 + 1;
        long j11 = j10 | ((bArr[r2] & 255) << 8) | ((bArr[r1] & 255) << 16);
        this.f11344b = i10 + 1;
        return j11 | ((bArr[i10] & 255) << 24);
    }

    public final int m() {
        int i10 = i();
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalStateException(ag.x.f("Top bit not zero: ", i10));
    }

    public final int n() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        this.f11344b = i11 + 1;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public final long o() {
        byte[] bArr = this.f11343a;
        long j10 = (bArr[r1] & 255) << 56;
        int i10 = this.f11344b + 1 + 1 + 1;
        long j11 = j10 | ((bArr[r2] & 255) << 48) | ((bArr[r1] & 255) << 40);
        long j12 = j11 | ((bArr[i10] & 255) << 32);
        long j13 = j12 | ((bArr[r3] & 255) << 24);
        long j14 = j13 | ((bArr[r4] & 255) << 16);
        long j15 = j14 | ((bArr[r3] & 255) << 8);
        this.f11344b = i10 + 1 + 1 + 1 + 1 + 1;
        return j15 | (bArr[r4] & 255);
    }

    public final String p() {
        int i10 = this.f11345c;
        int i11 = this.f11344b;
        if (i10 - i11 == 0) {
            return null;
        }
        while (i11 < this.f11345c && this.f11343a[i11] != 0) {
            i11++;
        }
        byte[] bArr = this.f11343a;
        int i12 = this.f11344b;
        int i13 = y.f11361a;
        String str = new String(bArr, i12, i11 - i12, wd.d.f34170c);
        this.f11344b = i11;
        if (i11 < this.f11345c) {
            this.f11344b = i11 + 1;
        }
        return str;
    }

    public final String q(int i10) {
        int i11;
        if (i10 == 0) {
            return "";
        }
        int i12 = this.f11344b;
        int i13 = (i12 + i10) - 1;
        if (i13 < this.f11345c && this.f11343a[i13] == 0) {
            i11 = i10 - 1;
        } else {
            i11 = i10;
        }
        byte[] bArr = this.f11343a;
        int i14 = y.f11361a;
        String str = new String(bArr, i12, i11, wd.d.f34170c);
        this.f11344b += i10;
        return str;
    }

    public final short r() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        int i11 = i10 + 1;
        int i12 = (bArr[i10] & 255) << 8;
        this.f11344b = i11 + 1;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public final String s(int i10) {
        return t(i10, wd.d.f34170c);
    }

    public final String t(int i10, Charset charset) {
        String str = new String(this.f11343a, this.f11344b, i10, charset);
        this.f11344b += i10;
        return str;
    }

    public final int u() {
        return (v() << 21) | (v() << 14) | (v() << 7) | v();
    }

    public final int v() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        this.f11344b = i10 + 1;
        return bArr[i10] & 255;
    }

    public final long w() {
        byte[] bArr = this.f11343a;
        long j10 = (bArr[r1] & 255) << 24;
        int i10 = this.f11344b + 1 + 1 + 1;
        long j11 = j10 | ((bArr[r2] & 255) << 16) | ((bArr[r1] & 255) << 8);
        this.f11344b = i10 + 1;
        return j11 | (bArr[i10] & 255);
    }

    public final int x() {
        byte[] bArr = this.f11343a;
        int i10 = this.f11344b;
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = ((bArr[i10] & 255) << 16) | ((bArr[i11] & 255) << 8);
        this.f11344b = i12 + 1;
        return (bArr[i12] & 255) | i13;
    }

    public final int y() {
        int f10 = f();
        if (f10 >= 0) {
            return f10;
        }
        throw new IllegalStateException(ag.x.f("Top bit not zero: ", f10));
    }

    public final long z() {
        long o10 = o();
        if (o10 >= 0) {
            return o10;
        }
        throw new IllegalStateException(a0.f.g("Top bit not zero: ", o10));
    }

    public q(int i10) {
        this.f11343a = new byte[i10];
        this.f11345c = i10;
    }

    public q(byte[] bArr) {
        this.f11343a = bArr;
        this.f11345c = bArr.length;
    }

    public q(byte[] bArr, int i10) {
        this.f11343a = bArr;
        this.f11345c = i10;
    }
}
