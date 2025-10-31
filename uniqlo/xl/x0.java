package xl;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSizeItem.kt */
/* loaded from: classes2.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f36166a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36167b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f36168c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f36169d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f36170e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f36171f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f36172g;

    @NotNull
    public final String h;

    public x0(String str, String str2, @NotNull String code, @NotNull String displayCode, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        this.f36166a = str;
        this.f36167b = str2;
        this.f36168c = code;
        this.f36169d = displayCode;
        this.f36170e = z10;
        this.f36171f = z11;
        this.f36172g = z12;
        String upperCase = (str == null ? "" : str).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.h = upperCase + " " + str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        if (Intrinsics.a(this.f36166a, x0Var.f36166a) && Intrinsics.a(this.f36167b, x0Var.f36167b) && Intrinsics.a(this.f36168c, x0Var.f36168c) && Intrinsics.a(this.f36169d, x0Var.f36169d) && this.f36170e == x0Var.f36170e && this.f36171f == x0Var.f36171f && this.f36172g == x0Var.f36172g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        String str = this.f36166a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f36167b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return Boolean.hashCode(this.f36172g) + a0.f.d(this.f36171f, a0.f.d(this.f36170e, a0.a.d(this.f36169d, a0.a.d(this.f36168c, (i11 + i10) * 31, 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductSizeItem(genderName=");
        sb2.append(this.f36166a);
        sb2.append(", name=");
        sb2.append(this.f36167b);
        sb2.append(", code=");
        sb2.append(this.f36168c);
        sb2.append(", displayCode=");
        sb2.append(this.f36169d);
        sb2.append(", hidden=");
        sb2.append(this.f36170e);
        sb2.append(", isAvailable=");
        sb2.append(this.f36171f);
        sb2.append(", isOnlineStoreOnly=");
        return a0.f.m(sb2, this.f36172g, ")");
    }
}
