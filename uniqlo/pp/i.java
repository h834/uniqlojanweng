package pp;

/* compiled from: Settings.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f27947a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f27948b = new int[10];

    public final boolean a(int i10) {
        if (((1 << i10) & this.f27947a) != 0) {
            return true;
        }
        return false;
    }

    public final void b(int i10, int i11) {
        int[] iArr = this.f27948b;
        if (i10 >= iArr.length) {
            return;
        }
        this.f27947a = (1 << i10) | this.f27947a;
        iArr[i10] = i11;
    }
}
