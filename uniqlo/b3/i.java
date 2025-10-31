package b3;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* compiled from: DefaultExtractorInput.java */
/* loaded from: classes.dex */
public final class i implements o {

    /* renamed from: b, reason: collision with root package name */
    public final a2.h f6498b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6499c;

    /* renamed from: d, reason: collision with root package name */
    public long f6500d;

    /* renamed from: f, reason: collision with root package name */
    public int f6502f;

    /* renamed from: g, reason: collision with root package name */
    public int f6503g;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f6501e = new byte[65536];

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6497a = new byte[4096];

    static {
        a2.l.a("media3.extractor");
    }

    public i(a2.h hVar, long j10, long j11) {
        this.f6498b = hVar;
        this.f6500d = j10;
        this.f6499c = j11;
    }

    @Override // b3.o
    public final boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        int min;
        int i12 = this.f6503g;
        if (i12 == 0) {
            min = 0;
        } else {
            min = Math.min(i12, i11);
            System.arraycopy(this.f6501e, 0, bArr, i10, min);
            p(min);
        }
        int i13 = min;
        while (i13 < i11 && i13 != -1) {
            i13 = o(bArr, i10, i11, i13, z10);
        }
        if (i13 != -1) {
            this.f6500d += i13;
        }
        if (i13 == -1) {
            return false;
        }
        return true;
    }

    @Override // b3.o
    public final boolean d(byte[] bArr, int i10, int i11, boolean z10) {
        if (!k(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f6501e, this.f6502f - i11, bArr, i10, i11);
        return true;
    }

    @Override // b3.o
    public final long e() {
        return this.f6500d + this.f6502f;
    }

    @Override // b3.o
    public final void f(int i10) {
        k(i10, false);
    }

    @Override // b3.o
    public final int g(int i10) {
        int min = Math.min(this.f6503g, i10);
        p(min);
        if (min == 0) {
            byte[] bArr = this.f6497a;
            min = o(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        if (min != -1) {
            this.f6500d += min;
        }
        return min;
    }

    @Override // b3.o
    public final long getLength() {
        return this.f6499c;
    }

    @Override // b3.o
    public final long getPosition() {
        return this.f6500d;
    }

    @Override // b3.o
    public final int h(byte[] bArr, int i10, int i11) {
        int min;
        n(i11);
        int i12 = this.f6503g;
        int i13 = this.f6502f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            min = o(this.f6501e, i13, i11, 0, true);
            if (min == -1) {
                return -1;
            }
            this.f6503g += min;
        } else {
            min = Math.min(i11, i14);
        }
        System.arraycopy(this.f6501e, this.f6502f, bArr, i10, min);
        this.f6502f += min;
        return min;
    }

    @Override // b3.o
    public final void i() {
        this.f6502f = 0;
    }

    @Override // b3.o
    public final void j(int i10) {
        int min = Math.min(this.f6503g, i10);
        p(min);
        int i11 = min;
        while (i11 < i10 && i11 != -1) {
            i11 = o(this.f6497a, -i11, Math.min(i10, this.f6497a.length + i11), i11, false);
        }
        if (i11 != -1) {
            this.f6500d += i11;
        }
    }

    @Override // b3.o
    public final boolean k(int i10, boolean z10) {
        n(i10);
        int i11 = this.f6503g - this.f6502f;
        while (i11 < i10) {
            i11 = o(this.f6501e, this.f6502f, i10, i11, z10);
            if (i11 == -1) {
                return false;
            }
            this.f6503g = this.f6502f + i11;
        }
        this.f6502f += i10;
        return true;
    }

    @Override // b3.o
    public final void l(byte[] bArr, int i10, int i11) {
        d(bArr, i10, i11, false);
    }

    public final void n(int i10) {
        int i11 = this.f6502f + i10;
        byte[] bArr = this.f6501e;
        if (i11 > bArr.length) {
            this.f6501e = Arrays.copyOf(this.f6501e, d2.y.h(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    public final int o(byte[] bArr, int i10, int i11, int i12, boolean z10) {
        if (!Thread.interrupted()) {
            int read = this.f6498b.read(bArr, i10 + i12, i11 - i12);
            if (read == -1) {
                if (i12 == 0 && z10) {
                    return -1;
                }
                throw new EOFException();
            }
            return i12 + read;
        }
        throw new InterruptedIOException();
    }

    public final void p(int i10) {
        byte[] bArr;
        int i11 = this.f6503g - i10;
        this.f6503g = i11;
        this.f6502f = 0;
        byte[] bArr2 = this.f6501e;
        if (i11 < bArr2.length - 524288) {
            bArr = new byte[65536 + i11];
        } else {
            bArr = bArr2;
        }
        System.arraycopy(bArr2, i10, bArr, 0, i11);
        this.f6501e = bArr;
    }

    @Override // b3.o, a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f6503g;
        int i13 = 0;
        if (i12 != 0) {
            int min = Math.min(i12, i11);
            System.arraycopy(this.f6501e, 0, bArr, i10, min);
            p(min);
            i13 = min;
        }
        if (i13 == 0) {
            i13 = o(bArr, i10, i11, 0, true);
        }
        if (i13 != -1) {
            this.f6500d += i13;
        }
        return i13;
    }

    @Override // b3.o
    public final void readFully(byte[] bArr, int i10, int i11) {
        c(bArr, i10, i11, false);
    }
}
