package nk;

import ag.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteProductsBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f24509a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24510b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<c> f24511c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<c> f24512d;

    public e(int i10, int i11, @NotNull List<c> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        this.f24509a = i10;
        this.f24510b = i11;
        this.f24511c = products;
        this.f24512d = products;
    }

    @NotNull
    public final ArrayList a() {
        boolean z10;
        List<c> list = this.f24512d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((c) obj).f24491g != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f24509a == eVar.f24509a && this.f24510b == eVar.f24510b && Intrinsics.a(this.f24511c, eVar.f24511c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24511c.hashCode() + x.c(this.f24510b, Integer.hashCode(this.f24509a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteProductsBusinessModel(totalCount=");
        sb2.append(this.f24509a);
        sb2.append(", unsyncedTotal=");
        sb2.append(this.f24510b);
        sb2.append(", products=");
        return androidx.activity.b.i(sb2, this.f24511c, ")");
    }
}
