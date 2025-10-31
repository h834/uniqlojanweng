package wd;

/* compiled from: Present.java */
/* loaded from: classes2.dex */
public final class m<T> extends i<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f34186a;

    public m(T t7) {
        this.f34186a = t7;
    }

    @Override // wd.i
    public final T a() {
        return this.f34186a;
    }

    @Override // wd.i
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f34186a.equals(((m) obj).f34186a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34186a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f34186a + ")";
    }
}
