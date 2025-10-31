package kg;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import java.util.Arrays;

/* compiled from: com.google.firebase:firebase-auth-interop@@20.0.0 */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f20850a;

    public b(String str) {
        this.f20850a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        return p.a(this.f20850a, ((b) obj).f20850a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20850a});
    }

    @NonNull
    public final String toString() {
        p.a aVar = new p.a(this);
        aVar.a(this.f20850a, "token");
        return aVar.toString();
    }
}
