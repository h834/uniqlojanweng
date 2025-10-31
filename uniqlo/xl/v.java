package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f36147a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36148b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f36149c;

    /* renamed from: d, reason: collision with root package name */
    public final w f36150d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<String> f36151e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f36152f;

    public v() {
        throw null;
    }

    public v(int i10, String displayName, String plu, w wVar, List lengths) {
        Intrinsics.checkNotNullParameter(displayName, "name");
        Intrinsics.checkNotNullParameter(plu, "plu");
        Intrinsics.checkNotNullParameter(lengths, "lengths");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.f36147a = i10;
        this.f36148b = displayName;
        this.f36149c = plu;
        this.f36150d = wVar;
        this.f36151e = lengths;
        this.f36152f = displayName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (this.f36147a == vVar.f36147a && Intrinsics.a(this.f36148b, vVar.f36148b) && Intrinsics.a(this.f36149c, vVar.f36149c) && Intrinsics.a(this.f36150d, vVar.f36150d) && Intrinsics.a(this.f36151e, vVar.f36151e) && Intrinsics.a(this.f36152f, vVar.f36152f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f36149c, a0.a.d(this.f36148b, Integer.hashCode(this.f36147a) * 31, 31), 31);
        w wVar = this.f36150d;
        if (wVar == null) {
            hashCode = 0;
        } else {
            hashCode = wVar.hashCode();
        }
        return this.f36152f.hashCode() + a2.p.c(this.f36151e, (d5 + hashCode) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "ProductAlterationMethod(id=" + this.f36147a + ", name=" + this.f36148b + ", plu=" + this.f36149c + ", price=" + this.f36150d + ", lengths=" + this.f36151e + ", displayName=" + this.f36152f + ")";
    }
}
