package q3;

import b3.o;

/* compiled from: VarintReader.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final long[] f28085d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f28086a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public int f28087b;

    /* renamed from: c, reason: collision with root package name */
    public int f28088c;

    public static long a(byte[] bArr, int i10, boolean z10) {
        long j10 = bArr[0] & 255;
        if (z10) {
            j10 &= ~f28085d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (bArr[i11] & 255);
        }
        return j10;
    }

    public final long b(o oVar, boolean z10, boolean z11, int i10) {
        int i11;
        int i12 = this.f28087b;
        byte[] bArr = this.f28086a;
        if (i12 == 0) {
            if (!oVar.c(bArr, 0, 1, z10)) {
                return -1L;
            }
            int i13 = bArr[0] & 255;
            int i14 = 0;
            while (true) {
                if (i14 < 8) {
                    if ((f28085d[i14] & i13) != 0) {
                        i11 = i14 + 1;
                        break;
                    }
                    i14++;
                } else {
                    i11 = -1;
                    break;
                }
            }
            this.f28088c = i11;
            if (i11 != -1) {
                this.f28087b = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i15 = this.f28088c;
        if (i15 > i10) {
            this.f28087b = 0;
            return -2L;
        }
        if (i15 != 1) {
            oVar.readFully(bArr, 1, i15 - 1);
        }
        this.f28087b = 0;
        return a(bArr, this.f28088c, z11);
    }
}
