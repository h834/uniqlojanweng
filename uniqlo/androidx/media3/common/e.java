package androidx.media3.common;

import java.util.Arrays;

/* compiled from: ColorInfo.java */
/* loaded from: classes.dex */
public final class e implements d {

    /* renamed from: f, reason: collision with root package name */
    public static final String f3915f = d2.y.G(0);

    /* renamed from: i, reason: collision with root package name */
    public static final String f3916i = d2.y.G(1);

    /* renamed from: p, reason: collision with root package name */
    public static final String f3917p = d2.y.G(2);

    /* renamed from: q, reason: collision with root package name */
    public static final String f3918q = d2.y.G(3);

    /* renamed from: r, reason: collision with root package name */
    public static final a2.b f3919r = new a2.b(1);

    /* renamed from: a, reason: collision with root package name */
    public final int f3920a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3921b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3922c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f3923d;

    /* renamed from: e, reason: collision with root package name */
    public int f3924e;

    public e(int i10, byte[] bArr, int i11, int i12) {
        this.f3920a = i10;
        this.f3921b = i11;
        this.f3922c = i12;
        this.f3923d = bArr;
    }

    public static int a(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 9) {
            return 6;
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            return -1;
        }
        return 2;
    }

    public static int b(int i10) {
        if (i10 != 1) {
            if (i10 == 16) {
                return 6;
            }
            if (i10 == 18) {
                return 7;
            }
            if (i10 != 6 && i10 != 7) {
                return -1;
            }
            return 3;
        }
        return 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f3920a == eVar.f3920a && this.f3921b == eVar.f3921b && this.f3922c == eVar.f3922c && Arrays.equals(this.f3923d, eVar.f3923d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f3924e == 0) {
            this.f3924e = Arrays.hashCode(this.f3923d) + ((((((527 + this.f3920a) * 31) + this.f3921b) * 31) + this.f3922c) * 31);
        }
        return this.f3924e;
    }

    public final String toString() {
        boolean z10;
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(this.f3920a);
        sb2.append(", ");
        sb2.append(this.f3921b);
        sb2.append(", ");
        sb2.append(this.f3922c);
        sb2.append(", ");
        if (this.f3923d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return a0.f.m(sb2, z10, ")");
    }
}
