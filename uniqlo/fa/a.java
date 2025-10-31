package fa;

import ea.n;
import java.util.Arrays;

/* compiled from: AutoValue_BackendRequest.java */
/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    public final Iterable<n> f13644a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f13645b;

    public a() {
        throw null;
    }

    public a(Iterable iterable, byte[] bArr) {
        this.f13644a = iterable;
        this.f13645b = bArr;
    }

    @Override // fa.f
    public final Iterable<n> a() {
        return this.f13644a;
    }

    @Override // fa.f
    public final byte[] b() {
        return this.f13645b;
    }

    public final boolean equals(Object obj) {
        byte[] b9;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f13644a.equals(fVar.a())) {
            if (fVar instanceof a) {
                b9 = ((a) fVar).f13645b;
            } else {
                b9 = fVar.b();
            }
            if (Arrays.equals(this.f13645b, b9)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f13644a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f13645b);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f13644a + ", extras=" + Arrays.toString(this.f13645b) + "}";
    }
}
