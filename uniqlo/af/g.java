package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
/* loaded from: classes2.dex */
public final class g extends f0.d.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f684a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f685b;

    public g(String str, byte[] bArr) {
        this.f684a = str;
        this.f685b = bArr;
    }

    @Override // af.f0.d.a
    @NonNull
    public final byte[] a() {
        return this.f685b;
    }

    @Override // af.f0.d.a
    @NonNull
    public final String b() {
        return this.f684a;
    }

    public final boolean equals(Object obj) {
        byte[] a10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.d.a)) {
            return false;
        }
        f0.d.a aVar = (f0.d.a) obj;
        if (this.f684a.equals(aVar.b())) {
            if (aVar instanceof g) {
                a10 = ((g) aVar).f685b;
            } else {
                a10 = aVar.a();
            }
            if (Arrays.equals(this.f685b, a10)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f684a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f685b);
    }

    public final String toString() {
        return "File{filename=" + this.f684a + ", contents=" + Arrays.toString(this.f685b) + "}";
    }
}
