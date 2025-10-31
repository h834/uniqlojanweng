package bh;

/* compiled from: FirebaseRemoteConfigValueImpl.java */
/* loaded from: classes2.dex */
public final class i implements ah.f {

    /* renamed from: a, reason: collision with root package name */
    public final String f6808a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6809b;

    public i(String str, int i10) {
        this.f6808a = str;
        this.f6809b = i10;
    }

    @Override // ah.f
    public final int a() {
        return this.f6809b;
    }

    @Override // ah.f
    public final long b() {
        if (this.f6809b == 0) {
            return 0L;
        }
        String trim = d().trim();
        try {
            return Long.valueOf(trim).longValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", trim, "long"), e10);
        }
    }

    @Override // ah.f
    public final double c() {
        if (this.f6809b == 0) {
            return 0.0d;
        }
        String trim = d().trim();
        try {
            return Double.valueOf(trim).doubleValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", trim, "double"), e10);
        }
    }

    @Override // ah.f
    public final String d() {
        if (this.f6809b == 0) {
            return "";
        }
        String str = this.f6808a;
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
    }

    @Override // ah.f
    public final boolean e() {
        if (this.f6809b == 0) {
            return false;
        }
        String trim = d().trim();
        if (e.f6794e.matcher(trim).matches()) {
            return true;
        }
        if (e.f6795f.matcher(trim).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", trim, "boolean"));
    }
}
