package xl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductNextModelBusinessModel.kt */
/* loaded from: classes2.dex */
public final class p0 extends z {

    /* renamed from: b, reason: collision with root package name */
    public final int f36037b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36038c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<m0> f36039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(int i10, @NotNull ArrayList items) {
        super(items);
        Intrinsics.checkNotNullParameter(items, "items");
        this.f36037b = i10;
        this.f36038c = null;
        this.f36039d = items;
    }

    @Override // xl.z
    @NotNull
    public final List<m0> a() {
        return this.f36039d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f36037b == p0Var.f36037b && Intrinsics.a(this.f36038c, p0Var.f36038c) && Intrinsics.a(this.f36039d, p0Var.f36039d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f36037b) * 31;
        String str = this.f36038c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f36039d.hashCode() + ((hashCode2 + hashCode) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductNextModelBusinessModel(totalCount=");
        sb2.append(this.f36037b);
        sb2.append(", title=");
        sb2.append(this.f36038c);
        sb2.append(", items=");
        return androidx.activity.b.i(sb2, this.f36039d, ")");
    }
}
