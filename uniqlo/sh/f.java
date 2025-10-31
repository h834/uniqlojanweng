package sh;

/* compiled from: LuminanceSource.java */
/* loaded from: classes2.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f30810a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30811b;

    public f(int i10, int i11) {
        this.f30810a = i10;
        this.f30811b = i11;
    }

    public abstract byte[] a();

    public abstract byte[] b(byte[] bArr, int i10);

    public boolean c() {
        return false;
    }

    public f d() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c10;
        int i10 = this.f30810a;
        byte[] bArr = new byte[i10];
        int i11 = this.f30811b;
        StringBuilder sb2 = new StringBuilder((i10 + 1) * i11);
        for (int i12 = 0; i12 < i11; i12++) {
            bArr = b(bArr, i12);
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = bArr[i13] & 255;
                if (i14 < 64) {
                    c10 = '#';
                } else if (i14 < 128) {
                    c10 = '+';
                } else if (i14 < 192) {
                    c10 = '.';
                } else {
                    c10 = ' ';
                }
                sb2.append(c10);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
