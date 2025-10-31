package androidx.media3.common;

/* compiled from: PlaybackParameters.java */
/* loaded from: classes.dex */
public final class o implements d {

    /* renamed from: d, reason: collision with root package name */
    public static final o f4179d = new o(1.0f, 1.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f4180a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4181b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4182c;

    static {
        d2.y.G(0);
        d2.y.G(1);
    }

    public o(float f10, float f11) {
        boolean z10;
        if (f10 > 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        ac.g.c(f11 > 0.0f);
        this.f4180a = f10;
        this.f4181b = f11;
        this.f4182c = Math.round(f10 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f4180a == oVar.f4180a && this.f4181b == oVar.f4181b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f4181b) + ((Float.floatToRawIntBits(this.f4180a) + 527) * 31);
    }

    public final String toString() {
        return d2.y.l("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f4180a), Float.valueOf(this.f4181b));
    }
}
