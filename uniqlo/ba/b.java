package ba;

/* compiled from: AutoValue_ProductData.java */
/* loaded from: classes.dex */
public final class b extends f {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f6675a;

    public b(Integer num) {
        this.f6675a = num;
    }

    @Override // ba.f
    public final Integer a() {
        return this.f6675a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        Integer num = this.f6675a;
        Integer a10 = ((f) obj).a();
        if (num == null) {
            if (a10 == null) {
                return true;
            }
            return false;
        }
        return num.equals(a10);
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.f6675a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return hashCode ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f6675a + "}";
    }
}
