package androidx.media3.common;

/* compiled from: DeviceInfo.java */
/* loaded from: classes.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f3925a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3926b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3927c;

    static {
        d2.y.G(0);
        d2.y.G(1);
        d2.y.G(2);
    }

    public f(int i10, int i11, int i12) {
        this.f3925a = i10;
        this.f3926b = i11;
        this.f3927c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f3925a == fVar.f3925a && this.f3926b == fVar.f3926b && this.f3927c == fVar.f3927c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((527 + this.f3925a) * 31) + this.f3926b) * 31) + this.f3927c;
    }
}
