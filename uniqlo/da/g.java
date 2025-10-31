package da;

import java.util.Arrays;

/* compiled from: AutoValue_ExperimentIds.java */
/* loaded from: classes.dex */
public final class g extends q {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f11878a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f11879b;

    public g(byte[] bArr, byte[] bArr2) {
        this.f11878a = bArr;
        this.f11879b = bArr2;
    }

    @Override // da.q
    public final byte[] a() {
        return this.f11878a;
    }

    @Override // da.q
    public final byte[] b() {
        return this.f11879b;
    }

    public final boolean equals(Object obj) {
        byte[] a10;
        byte[] b9;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        boolean z10 = qVar instanceof g;
        if (z10) {
            a10 = ((g) qVar).f11878a;
        } else {
            a10 = qVar.a();
        }
        if (Arrays.equals(this.f11878a, a10)) {
            if (z10) {
                b9 = ((g) qVar).f11879b;
            } else {
                b9 = qVar.b();
            }
            if (Arrays.equals(this.f11879b, b9)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f11878a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11879b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f11878a) + ", encryptedBlob=" + Arrays.toString(this.f11879b) + "}";
    }
}
