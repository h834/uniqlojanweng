package sh;

/* compiled from: ResultPoint.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final float f30824a;

    /* renamed from: b, reason: collision with root package name */
    public final float f30825b;

    public m(float f10, float f11) {
        this.f30824a = f10;
        this.f30825b = f11;
    }

    public static float a(m mVar, m mVar2) {
        double d5 = mVar.f30824a - mVar2.f30824a;
        double d10 = mVar.f30825b - mVar2.f30825b;
        return (float) Math.sqrt((d10 * d10) + (d5 * d5));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f30824a == mVar.f30824a && this.f30825b == mVar.f30825b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f30825b) + (Float.floatToIntBits(this.f30824a) * 31);
    }

    public final String toString() {
        return "(" + this.f30824a + ',' + this.f30825b + ')';
    }
}
