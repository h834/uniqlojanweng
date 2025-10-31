package sk;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class t1 extends i {

    /* renamed from: g, reason: collision with root package name */
    public final String f31085g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<xl.p> f31086i;

    /* renamed from: j, reason: collision with root package name */
    public final String f31087j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f31088k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f31089l;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f31090m;

    public t1() {
        this(null, null, null, null, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // sk.i
    public final String a() {
        return this.f31087j;
    }

    @Override // sk.i
    public final String b() {
        return this.f31085g;
    }

    @Override // sk.i
    public final Boolean c() {
        return this.f31088k;
    }

    @Override // sk.i
    public final Boolean d() {
        return this.f31090m;
    }

    @Override // sk.i
    public final Boolean e() {
        return this.f31089l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        if (Intrinsics.a(this.f31085g, t1Var.f31085g) && this.h == t1Var.h && Intrinsics.a(this.f31086i, t1Var.f31086i) && Intrinsics.a(this.f31087j, t1Var.f31087j) && Intrinsics.a(this.f31088k, t1Var.f31088k) && Intrinsics.a(this.f31089l, t1Var.f31089l) && Intrinsics.a(this.f31090m, t1Var.f31090m)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        String str = this.f31085g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = a2.p.c(this.f31086i, ag.x.c(this.h, hashCode * 31, 31), 31);
        String str2 = this.f31087j;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        Boolean bool = this.f31088k;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        Boolean bool2 = this.f31089l;
        if (bool2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        Boolean bool3 = this.f31090m;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "RecentlyViewedData(title=" + this.f31085g + ", totalCount=" + this.h + ", products=" + this.f31086i + ", scheme=" + this.f31087j + ", isDiscount=" + this.f31088k + ", isNewFilter=" + this.f31089l + ", isLimitedOffer=" + this.f31090m + ")";
    }

    public /* synthetic */ t1(String str, String str2, Boolean bool, Boolean bool2, int i10) {
        this((i10 & 1) != 0 ? null : str, 0, (i10 & 4) != 0 ? new ArrayList() : null, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : bool2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(String str, int i10, @NotNull List<xl.p> products, String str2, Boolean bool, Boolean bool2, Boolean bool3) {
        super(products);
        Intrinsics.checkNotNullParameter(products, "products");
        this.f31085g = str;
        this.h = i10;
        this.f31086i = products;
        this.f31087j = str2;
        this.f31088k = bool;
        this.f31089l = bool2;
        this.f31090m = bool3;
    }
}
