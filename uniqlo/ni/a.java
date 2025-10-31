package ni;

import eb.a0;

/* compiled from: ModulusGF.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f24435e = new a();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f24436a = new int[929];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f24437b = new int[929];

    /* renamed from: c, reason: collision with root package name */
    public final a0 f24438c;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f24439d;

    public a() {
        int i10 = 1;
        for (int i11 = 0; i11 < 929; i11++) {
            this.f24436a[i11] = i10;
            i10 = (i10 * 3) % 929;
        }
        for (int i12 = 0; i12 < 928; i12++) {
            this.f24437b[this.f24436a[i12]] = i12;
        }
        this.f24438c = new a0(this, new int[]{0});
        this.f24439d = new a0(this, new int[]{1});
    }

    public final int a(int i10) {
        if (i10 != 0) {
            return this.f24436a[(929 - this.f24437b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    public final int b(int i10, int i11) {
        if (i10 != 0 && i11 != 0) {
            int[] iArr = this.f24437b;
            return this.f24436a[(iArr[i10] + iArr[i11]) % 928];
        }
        return 0;
    }
}
