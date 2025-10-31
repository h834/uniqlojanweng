package a2;

/* compiled from: AuxEffectInfo.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f145a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final float f146b = 0.0f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f145a == fVar.f145a && Float.compare(fVar.f146b, this.f146b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f146b) + ((527 + this.f145a) * 31);
    }
}
