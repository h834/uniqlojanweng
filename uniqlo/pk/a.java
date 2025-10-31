package pk;

import ag.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteColorItem.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f27540a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f27541b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f27542c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f27543d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f27544e;

    public a(String str, @NotNull String code, @NotNull String displayCode, boolean z10) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        this.f27540a = str;
        this.f27541b = code;
        this.f27542c = displayCode;
        this.f27543d = z10;
        this.f27544e = x.h(displayCode, " ", str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f27540a, aVar.f27540a) && Intrinsics.a(this.f27541b, aVar.f27541b) && Intrinsics.a(this.f27542c, aVar.f27542c) && this.f27543d == aVar.f27543d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f27540a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Boolean.hashCode(this.f27543d) + a0.a.d(this.f27542c, a0.a.d(this.f27541b, hashCode * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteColorItem(name=");
        sb2.append(this.f27540a);
        sb2.append(", code=");
        sb2.append(this.f27541b);
        sb2.append(", displayCode=");
        sb2.append(this.f27542c);
        sb2.append(", hidden=");
        return a0.f.m(sb2, this.f27543d, ")");
    }
}
