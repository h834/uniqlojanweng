package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36015a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public String f36016b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f36017c;

    public o0(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ag.x.l(str, "promoId", str2, "listPageUrl", str3, "description");
        this.f36015a = str;
        this.f36016b = str2;
        this.f36017c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (Intrinsics.a(this.f36015a, o0Var.f36015a) && Intrinsics.a(this.f36016b, o0Var.f36016b) && Intrinsics.a(this.f36017c, o0Var.f36017c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36017c.hashCode() + a0.a.d(this.f36016b, this.f36015a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        String str = this.f36016b;
        StringBuilder sb2 = new StringBuilder("ProductMultiBuy(promoId=");
        ag.x.m(sb2, this.f36015a, ", listPageUrl=", str, ", description=");
        return a0.a.n(sb2, this.f36017c, ")");
    }
}
