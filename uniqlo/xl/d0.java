package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35844a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35845b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35846c;

    /* renamed from: d, reason: collision with root package name */
    public final String f35847d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f35848e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f35849f;

    public d0(Boolean bool, @NotNull String code, String str, String str2, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.f35844a = code;
        this.f35845b = str;
        this.f35846c = str2;
        this.f35847d = str3;
        this.f35848e = z10;
        this.f35849f = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (Intrinsics.a(this.f35844a, d0Var.f35844a) && Intrinsics.a(this.f35845b, d0Var.f35845b) && Intrinsics.a(this.f35846c, d0Var.f35846c) && Intrinsics.a(this.f35847d, d0Var.f35847d) && this.f35848e == d0Var.f35848e && Intrinsics.a(this.f35849f, d0Var.f35849f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.f35844a.hashCode() * 31;
        int i10 = 0;
        String str = this.f35845b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        String str2 = this.f35846c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f35847d;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int d5 = a0.f.d(this.f35848e, (i12 + hashCode3) * 31, 31);
        Boolean bool = this.f35849f;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductColor(code=" + this.f35844a + ", displayCode=" + this.f35845b + ", filterCode=" + this.f35846c + ", name=" + this.f35847d + ", isFavorite=" + this.f35848e + ", hidden=" + this.f35849f + ")";
    }

    public /* synthetic */ d0(String str, String str2, String str3, String str4, boolean z10) {
        this(Boolean.FALSE, str, str2, str3, str4, z10);
    }
}
