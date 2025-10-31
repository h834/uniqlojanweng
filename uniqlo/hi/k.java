package hi;

/* compiled from: EAN8Reader.java */
/* loaded from: classes2.dex */
public final class k extends v {

    /* renamed from: i, reason: collision with root package name */
    public final int[] f15867i = new int[4];

    @Override // hi.v
    public final int l(zh.a aVar, int[] iArr, StringBuilder sb2) {
        int[][] iArr2;
        int[] iArr3 = this.f15867i;
        iArr3[0] = 0;
        iArr3[1] = 0;
        iArr3[2] = 0;
        iArr3[3] = 0;
        int i10 = aVar.f38383b;
        int i11 = iArr[1];
        int i12 = 0;
        while (true) {
            iArr2 = v.f15892g;
            if (i12 >= 4 || i11 >= i10) {
                break;
            }
            sb2.append((char) (v.j(aVar, iArr3, i11, iArr2) + 48));
            for (int i13 : iArr3) {
                i11 += i13;
            }
            i12++;
        }
        int i14 = v.n(aVar, i11, true, v.f15890e, new int[5])[1];
        for (int i15 = 0; i15 < 4 && i14 < i10; i15++) {
            sb2.append((char) (v.j(aVar, iArr3, i14, iArr2) + 48));
            for (int i16 : iArr3) {
                i14 += i16;
            }
        }
        return i14;
    }

    @Override // hi.v
    public final sh.a p() {
        return sh.a.EAN_8;
    }
}
