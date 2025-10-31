package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageToken.kt */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("sub")
    private final String f20716a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("deviceToken")
    private final String f20717b;

    public r(String str, String str2) {
        this.f20716a = str;
        this.f20717b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (Intrinsics.a(this.f20716a, rVar.f20716a) && Intrinsics.a(this.f20717b, rVar.f20717b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f20716a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20717b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MessageToken(sub=");
        sb2.append(this.f20716a);
        sb2.append(", deviceToken=");
        return androidx.activity.b.h(sb2, this.f20717b, ')');
    }
}
