package ea;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: EncodedPayload.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final ba.c f12681a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f12682b;

    public m(@NonNull ba.c cVar, @NonNull byte[] bArr) {
        if (cVar != null) {
            if (bArr != null) {
                this.f12681a = cVar;
                this.f12682b = bArr;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!this.f12681a.equals(mVar.f12681a)) {
            return false;
        }
        return Arrays.equals(this.f12682b, mVar.f12682b);
    }

    public final int hashCode() {
        return ((this.f12681a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12682b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f12681a + ", bytes=[...]}";
    }
}
