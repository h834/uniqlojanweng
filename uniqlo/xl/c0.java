package xl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCollectionModelBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c0 extends z {

    /* renamed from: b, reason: collision with root package name */
    public final int f35838b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35839c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<m0> f35840d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(int i10, @NotNull ArrayList items) {
        super(items);
        Intrinsics.checkNotNullParameter(items, "items");
        this.f35838b = i10;
        this.f35839c = null;
        this.f35840d = items;
    }

    @Override // xl.z
    @NotNull
    public final List<m0> a() {
        return this.f35840d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (this.f35838b == c0Var.f35838b && Intrinsics.a(this.f35839c, c0Var.f35839c) && Intrinsics.a(this.f35840d, c0Var.f35840d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f35838b) * 31;
        String str = this.f35839c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f35840d.hashCode() + ((hashCode2 + hashCode) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductCollectionModelBusinessModel(totalCount=");
        sb2.append(this.f35838b);
        sb2.append(", title=");
        sb2.append(this.f35839c);
        sb2.append(", items=");
        return androidx.activity.b.i(sb2, this.f35840d, ")");
    }
}
