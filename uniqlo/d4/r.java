package d4;

import java.util.Arrays;

/* compiled from: NalUnitTargetBuffer.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f11693a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11694b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11695c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f11696d;

    /* renamed from: e, reason: collision with root package name */
    public int f11697e;

    public r(int i10) {
        this.f11693a = i10;
        byte[] bArr = new byte[131];
        this.f11696d = bArr;
        bArr[2] = 1;
    }

    public final void a(byte[] bArr, int i10, int i11) {
        if (!this.f11694b) {
            return;
        }
        int i12 = i11 - i10;
        byte[] bArr2 = this.f11696d;
        int length = bArr2.length;
        int i13 = this.f11697e;
        if (length < i13 + i12) {
            this.f11696d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
        }
        System.arraycopy(bArr, i10, this.f11696d, this.f11697e, i12);
        this.f11697e += i12;
    }

    public final boolean b(int i10) {
        if (!this.f11694b) {
            return false;
        }
        this.f11697e -= i10;
        this.f11694b = false;
        this.f11695c = true;
        return true;
    }

    public final void c() {
        this.f11694b = false;
        this.f11695c = false;
    }

    public final void d(int i10) {
        boolean z10 = true;
        ac.g.i(!this.f11694b);
        if (i10 != this.f11693a) {
            z10 = false;
        }
        this.f11694b = z10;
        if (z10) {
            this.f11697e = 3;
            this.f11695c = false;
        }
    }
}
