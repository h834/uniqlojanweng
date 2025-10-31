package sh;

/* compiled from: PlanarYUVLuminanceSource.java */
/* loaded from: classes2.dex */
public final class i extends f {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f30816c;

    /* renamed from: d, reason: collision with root package name */
    public final int f30817d;

    /* renamed from: e, reason: collision with root package name */
    public final int f30818e;

    public i(byte[] bArr, int i10, int i11, int i12, int i13) {
        super(i12, i13);
        if (i12 + 0 <= i10 && 0 + i13 <= i11) {
            this.f30816c = bArr;
            this.f30817d = i10;
            this.f30818e = i11;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }

    @Override // sh.f
    public final byte[] a() {
        int i10 = this.f30817d;
        byte[] bArr = this.f30816c;
        int i11 = this.f30810a;
        int i12 = this.f30811b;
        if (i11 == i10 && i12 == this.f30818e) {
            return bArr;
        }
        int i13 = i11 * i12;
        byte[] bArr2 = new byte[i13];
        int i14 = (0 * i10) + 0;
        if (i11 == i10) {
            System.arraycopy(bArr, i14, bArr2, 0, i13);
            return bArr2;
        }
        for (int i15 = 0; i15 < i12; i15++) {
            System.arraycopy(bArr, i14, bArr2, i15 * i11, i11);
            i14 += i10;
        }
        return bArr2;
    }

    @Override // sh.f
    public final byte[] b(byte[] bArr, int i10) {
        if (i10 >= 0 && i10 < this.f30811b) {
            int i11 = this.f30810a;
            if (bArr == null || bArr.length < i11) {
                bArr = new byte[i11];
            }
            System.arraycopy(this.f30816c, ((i10 + 0) * this.f30817d) + 0, bArr, 0, i11);
            return bArr;
        }
        throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i10)));
    }
}
