package h2;

/* compiled from: RendererConfiguration.java */
/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: b, reason: collision with root package name */
    public static final g1 f15262b = new g1(false);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15263a;

    public g1(boolean z10) {
        this.f15263a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g1.class == obj.getClass() && this.f15263a == ((g1) obj).f15263a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return !this.f15263a ? 1 : 0;
    }
}
