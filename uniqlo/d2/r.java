package d2;

/* compiled from: Size.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: c, reason: collision with root package name */
    public static final r f11346c = new r(-1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f11347a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11348b;

    static {
        new r(0, 0);
    }

    public r(int i10, int i11) {
        boolean z10;
        if ((i10 != -1 && i10 < 0) || (i11 != -1 && i11 < 0)) {
            z10 = false;
        } else {
            z10 = true;
        }
        ac.g.c(z10);
        this.f11347a = i10;
        this.f11348b = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f11347a != rVar.f11347a || this.f11348b != rVar.f11348b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = this.f11347a;
        return ((i10 >>> 16) | (i10 << 16)) ^ this.f11348b;
    }

    public final String toString() {
        return this.f11347a + "x" + this.f11348b;
    }
}
