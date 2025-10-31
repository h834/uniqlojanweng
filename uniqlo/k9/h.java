package k9;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Banks.kt */
/* loaded from: classes.dex */
public final class h implements SPABFFResponse {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("status")
    private final String f20684a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("result")
    private final g f20685b;

    public final g a() {
        return this.f20685b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f20684a, hVar.f20684a) && Intrinsics.a(this.f20685b, hVar.f20685b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f20684a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        g gVar = this.f20685b;
        if (gVar != null) {
            i10 = gVar.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "Banks(status=" + this.f20684a + ", result=" + this.f20685b + ')';
    }
}
