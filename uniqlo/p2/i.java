package p2;

/* compiled from: IntArrayQueue.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f27012a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f27013b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f27014c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int[] f27015d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    public int f27016e;

    public i() {
        this.f27016e = r0.length - 1;
    }

    public final void a(int i10) {
        int i11 = this.f27014c;
        int[] iArr = this.f27015d;
        if (i11 == iArr.length) {
            int length = iArr.length << 1;
            if (length >= 0) {
                int[] iArr2 = new int[length];
                int length2 = iArr.length;
                int i12 = this.f27012a;
                int i13 = length2 - i12;
                System.arraycopy(iArr, i12, iArr2, 0, i13);
                System.arraycopy(this.f27015d, 0, iArr2, i13, i12);
                this.f27012a = 0;
                this.f27013b = this.f27014c - 1;
                this.f27015d = iArr2;
                this.f27016e = length - 1;
            } else {
                throw new IllegalStateException();
            }
        }
        int i14 = (this.f27013b + 1) & this.f27016e;
        this.f27013b = i14;
        this.f27015d[i14] = i10;
        this.f27014c++;
    }
}
