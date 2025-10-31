package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f36071a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36072b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36073c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f36074d;

    public s0(String str, String str2, String str3, Boolean bool) {
        this.f36071a = str;
        this.f36072b = str2;
        this.f36073c = str3;
        this.f36074d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        if (Intrinsics.a(this.f36071a, s0Var.f36071a) && Intrinsics.a(this.f36072b, s0Var.f36072b) && Intrinsics.a(this.f36073c, s0Var.f36073c) && Intrinsics.a(this.f36074d, s0Var.f36074d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f36071a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f36072b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f36073c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Boolean bool = this.f36074d;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductPld(code=" + this.f36071a + ", displayCode=" + this.f36072b + ", name=" + this.f36073c + ", hidden=" + this.f36074d + ")";
    }
}
