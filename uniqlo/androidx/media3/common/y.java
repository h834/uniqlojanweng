package androidx.media3.common;

/* compiled from: VideoSize.java */
/* loaded from: classes.dex */
public final class y implements d {

    /* renamed from: e, reason: collision with root package name */
    public static final y f4321e = new y(1.0f, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f4322a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4323b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4324c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4325d;

    static {
        d2.y.G(0);
        d2.y.G(1);
        d2.y.G(2);
        d2.y.G(3);
    }

    public y(float f10, int i10, int i11, int i12) {
        this.f4322a = i10;
        this.f4323b = i11;
        this.f4324c = i12;
        this.f4325d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f4322a == yVar.f4322a && this.f4323b == yVar.f4323b && this.f4324c == yVar.f4324c && this.f4325d == yVar.f4325d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f4325d) + ((((((217 + this.f4322a) * 31) + this.f4323b) * 31) + this.f4324c) * 31);
    }
}
