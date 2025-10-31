package d4;

/* compiled from: PsDurationReader.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: c, reason: collision with root package name */
    public boolean f11716c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11717d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11718e;

    /* renamed from: a, reason: collision with root package name */
    public final d2.v f11714a = new d2.v(0);

    /* renamed from: f, reason: collision with root package name */
    public long f11719f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f11720g = -9223372036854775807L;
    public long h = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11715b = new d2.q();

    public static int b(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static long c(d2.q qVar) {
        int i10 = qVar.f11344b;
        if (qVar.f11345c - i10 < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        boolean z10 = false;
        qVar.d(bArr, 0, 9);
        qVar.G(i10);
        byte b9 = bArr[0];
        if ((b9 & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
            z10 = true;
        }
        if (!z10) {
            return -9223372036854775807L;
        }
        long j10 = b9;
        long j11 = ((j10 & 3) << 28) | (((56 & j10) >> 3) << 30) | ((bArr[1] & 255) << 20);
        long j12 = bArr[2];
        return j11 | (((j12 & 248) >> 3) << 15) | ((j12 & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    public final void a(b3.o oVar) {
        byte[] bArr = d2.y.f11366f;
        d2.q qVar = this.f11715b;
        qVar.getClass();
        qVar.E(bArr, bArr.length);
        this.f11716c = true;
        oVar.i();
    }
}
