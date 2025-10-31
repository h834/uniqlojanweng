package mt;

import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SegmentedByteString.kt */
/* loaded from: classes2.dex */
public final class a0 extends k {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final transient byte[][] f23721e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final transient int[] f23722f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(@NotNull byte[][] segments, @NotNull int[] directory) {
        super(k.f23745d.f23746a);
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.f23721e = segments;
        this.f23722f = directory;
    }

    @Override // mt.k
    @NotNull
    public final String d() {
        return new k(r()).d();
    }

    @Override // mt.k
    @NotNull
    public final String e() {
        return new k(r()).e();
    }

    @Override // mt.k
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof k) {
                k kVar = (k) obj;
                if (kVar.i() != i() || !p(kVar, i())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // mt.k
    @NotNull
    public final k h(@NotNull String algorithm) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[][] bArr = this.f23721e;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f23722f;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            messageDigest.update(bArr[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] digestBytes = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(digestBytes, "digestBytes");
        return new k(digestBytes);
    }

    @Override // mt.k
    public final int hashCode() {
        int i10 = this.f23747b;
        if (i10 == 0) {
            byte[][] bArr = this.f23721e;
            int length = bArr.length;
            int i11 = 0;
            int i12 = 1;
            int i13 = 0;
            while (i11 < length) {
                int[] iArr = this.f23722f;
                int i14 = iArr[length + i11];
                int i15 = iArr[i11];
                byte[] bArr2 = bArr[i11];
                int i16 = (i15 - i13) + i14;
                while (i14 < i16) {
                    i12 = (i12 * 31) + bArr2[i14];
                    i14++;
                }
                i11++;
                i13 = i15;
            }
            this.f23747b = i12;
            return i12;
        }
        return i10;
    }

    @Override // mt.k
    public final int i() {
        return this.f23722f[this.f23721e.length - 1];
    }

    @Override // mt.k
    @NotNull
    public final String j() {
        return new k(r()).j();
    }

    @Override // mt.k
    @NotNull
    public final byte[] l() {
        return r();
    }

    @Override // mt.k
    public final byte m(int i10) {
        int i11;
        byte[][] bArr = this.f23721e;
        int length = bArr.length - 1;
        int[] iArr = this.f23722f;
        b.b(iArr[length], i10, 1L);
        int a10 = nt.c.a(this, i10);
        if (a10 == 0) {
            i11 = 0;
        } else {
            i11 = iArr[a10 - 1];
        }
        return bArr[a10][(i10 - i11) + iArr[bArr.length + a10]];
    }

    @Override // mt.k
    public final boolean o(int i10, @NotNull byte[] other, int i11, int i12) {
        int i13;
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > i() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i14 = i12 + i10;
        int a10 = nt.c.a(this, i10);
        while (i10 < i14) {
            int[] iArr = this.f23722f;
            if (a10 == 0) {
                i13 = 0;
            } else {
                i13 = iArr[a10 - 1];
            }
            int i15 = iArr[a10] - i13;
            byte[][] bArr = this.f23721e;
            int i16 = iArr[bArr.length + a10];
            int min = Math.min(i14, i15 + i13) - i10;
            if (!b.a(bArr[a10], (i10 - i13) + i16, other, i11, min)) {
                return false;
            }
            i11 += min;
            i10 += min;
            a10++;
        }
        return true;
    }

    @Override // mt.k
    public final boolean p(@NotNull k other, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(other, "other");
        if (i() - i10 < 0) {
            return false;
        }
        int i12 = i10 + 0;
        int a10 = nt.c.a(this, 0);
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int[] iArr = this.f23722f;
            if (a10 == 0) {
                i11 = 0;
            } else {
                i11 = iArr[a10 - 1];
            }
            int i15 = iArr[a10] - i11;
            byte[][] bArr = this.f23721e;
            int i16 = iArr[bArr.length + a10];
            int min = Math.min(i12, i15 + i11) - i13;
            if (!other.o(i14, bArr[a10], (i13 - i11) + i16, min)) {
                return false;
            }
            i14 += min;
            i13 += min;
            a10++;
        }
        return true;
    }

    @Override // mt.k
    @NotNull
    public final k q() {
        return new k(r()).q();
    }

    @Override // mt.k
    @NotNull
    public final byte[] r() {
        byte[] bArr = new byte[i()];
        byte[][] bArr2 = this.f23721e;
        int length = bArr2.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f23722f;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            int i15 = i14 - i11;
            zr.k.c(bArr2[i10], i12, bArr, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // mt.k
    public final void t(@NotNull g buffer, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i12 = 0 + i10;
        int a10 = nt.c.a(this, 0);
        int i13 = 0;
        while (i13 < i12) {
            int[] iArr = this.f23722f;
            if (a10 == 0) {
                i11 = 0;
            } else {
                i11 = iArr[a10 - 1];
            }
            int i14 = iArr[a10] - i11;
            byte[][] bArr = this.f23721e;
            int i15 = iArr[bArr.length + a10];
            int min = Math.min(i12, i14 + i11) - i13;
            int i16 = (i13 - i11) + i15;
            y yVar = new y(bArr[a10], i16, i16 + min, true, false);
            y yVar2 = buffer.f23740a;
            if (yVar2 == null) {
                yVar.f23782g = yVar;
                yVar.f23781f = yVar;
                buffer.f23740a = yVar;
            } else {
                y yVar3 = yVar2.f23782g;
                Intrinsics.c(yVar3);
                yVar3.b(yVar);
            }
            i13 += min;
            a10++;
        }
        buffer.f23741b += i10;
    }

    @Override // mt.k
    @NotNull
    public final String toString() {
        return new k(r()).toString();
    }
}
