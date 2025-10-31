package pk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoritePldItem.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f27545a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f27546b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f27547c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f27548d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f27549e;

    public b(String str, @NotNull String code, @NotNull String displayCode, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        this.f27545a = str;
        this.f27546b = code;
        this.f27547c = displayCode;
        this.f27548d = z10;
        this.f27549e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f27545a, bVar.f27545a) && Intrinsics.a(this.f27546b, bVar.f27546b) && Intrinsics.a(this.f27547c, bVar.f27547c) && this.f27548d == bVar.f27548d && this.f27549e == bVar.f27549e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f27545a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Boolean.hashCode(this.f27549e) + a0.f.d(this.f27548d, a0.a.d(this.f27547c, a0.a.d(this.f27546b, hashCode * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        return "FavoritePldItem(name=" + this.f27545a + ", code=" + this.f27546b + ", displayCode=" + this.f27547c + ", hidden=" + this.f27548d + ", isFavorite=" + this.f27549e + ")";
    }
}
