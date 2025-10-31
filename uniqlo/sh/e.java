package sh;

/* compiled from: InvertedLuminanceSource.java */
/* loaded from: classes2.dex */
public final class e extends f {

    /* renamed from: c, reason: collision with root package name */
    public final f f30809c;

    public e(f fVar) {
        super(fVar.f30810a, fVar.f30811b);
        this.f30809c = fVar;
    }

    @Override // sh.f
    public final byte[] a() {
        byte[] a10 = this.f30809c.a();
        int i10 = this.f30810a * this.f30811b;
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) (255 - (a10[i11] & 255));
        }
        return bArr;
    }

    @Override // sh.f
    public final byte[] b(byte[] bArr, int i10) {
        byte[] b9 = this.f30809c.b(bArr, i10);
        for (int i11 = 0; i11 < this.f30810a; i11++) {
            b9[i11] = (byte) (255 - (b9[i11] & 255));
        }
        return b9;
    }

    @Override // sh.f
    public final boolean c() {
        return this.f30809c.c();
    }

    @Override // sh.f
    public final f d() {
        return new e(this.f30809c.d());
    }
}
