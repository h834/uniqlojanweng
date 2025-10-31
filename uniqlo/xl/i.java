package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f35909a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f35910b;

    public i(String str, boolean z10) {
        this.f35909a = str;
        this.f35910b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (Intrinsics.a(this.f35909a, iVar.f35909a) && this.f35910b == iVar.f35910b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f35909a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Boolean.hashCode(this.f35910b) + (hashCode * 31);
    }

    @NotNull
    public final String toString() {
        return "ComingSoonPld(code=" + this.f35909a + ", pldComingSoonFlag=" + this.f35910b + ")";
    }
}
