package b3;

import androidx.media3.common.i;
import androidx.media3.common.m;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: FlacStreamMetadata.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f6528a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6529b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6530c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6531d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6532e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6533f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6534g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6535i;

    /* renamed from: j, reason: collision with root package name */
    public final long f6536j;

    /* renamed from: k, reason: collision with root package name */
    public final a f6537k;

    /* renamed from: l, reason: collision with root package name */
    public final androidx.media3.common.m f6538l;

    /* compiled from: FlacStreamMetadata.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final long[] f6539a;

        /* renamed from: b, reason: collision with root package name */
        public final long[] f6540b;

        public a(long[] jArr, long[] jArr2) {
            this.f6539a = jArr;
            this.f6540b = jArr2;
        }
    }

    public u(byte[] bArr, int i10) {
        d2.p pVar = new d2.p(bArr, bArr.length);
        pVar.k(i10 * 8);
        this.f6528a = pVar.g(16);
        this.f6529b = pVar.g(16);
        this.f6530c = pVar.g(24);
        this.f6531d = pVar.g(24);
        int g4 = pVar.g(20);
        this.f6532e = g4;
        this.f6533f = d(g4);
        this.f6534g = pVar.g(3) + 1;
        int g10 = pVar.g(5) + 1;
        this.h = g10;
        this.f6535i = a(g10);
        int g11 = pVar.g(4);
        int g12 = pVar.g(32);
        int i11 = d2.y.f11361a;
        this.f6536j = ((g11 & 4294967295L) << 32) | (g12 & 4294967295L);
        this.f6537k = null;
        this.f6538l = null;
    }

    public static int a(int i10) {
        if (i10 != 8) {
            if (i10 != 12) {
                if (i10 != 16) {
                    if (i10 != 20) {
                        if (i10 != 24) {
                            return -1;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 4;
            }
            return 2;
        }
        return 1;
    }

    public static int d(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j10 = this.f6536j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / this.f6532e;
    }

    public final androidx.media3.common.i c(byte[] bArr, androidx.media3.common.m mVar) {
        bArr[4] = Byte.MIN_VALUE;
        int i10 = this.f6531d;
        if (i10 <= 0) {
            i10 = -1;
        }
        androidx.media3.common.m mVar2 = this.f6538l;
        if (mVar2 != null) {
            if (mVar != null) {
                m.b[] bVarArr = mVar.f4174a;
                if (bVarArr.length != 0) {
                    int i11 = d2.y.f11361a;
                    m.b[] bVarArr2 = mVar2.f4174a;
                    Object[] copyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, copyOf, bVarArr2.length, bVarArr.length);
                    mVar = new androidx.media3.common.m(mVar2.f4175b, (m.b[]) copyOf);
                }
            }
            mVar = mVar2;
        }
        i.a aVar = new i.a();
        aVar.f3988k = "audio/flac";
        aVar.f3989l = i10;
        aVar.f4000x = this.f6534g;
        aVar.f4001y = this.f6532e;
        aVar.f3990m = Collections.singletonList(bArr);
        aVar.f3986i = mVar;
        return new androidx.media3.common.i(aVar);
    }

    public u(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, androidx.media3.common.m mVar) {
        this.f6528a = i10;
        this.f6529b = i11;
        this.f6530c = i12;
        this.f6531d = i13;
        this.f6532e = i14;
        this.f6533f = d(i14);
        this.f6534g = i15;
        this.h = i16;
        this.f6535i = a(i16);
        this.f6536j = j10;
        this.f6537k = aVar;
        this.f6538l = mVar;
    }
}
