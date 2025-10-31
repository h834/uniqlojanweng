package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class o1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f31037a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<xl.b0> f31038b;

    /* renamed from: c, reason: collision with root package name */
    public String f31039c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public List<q1> f31040d;

    public o1(String str, @NotNull List productListItems, boolean z10) {
        Intrinsics.checkNotNullParameter(productListItems, "productListItems");
        this.f31037a = z10;
        this.f31038b = productListItems;
        this.f31039c = str;
        this.f31040d = new ArrayList();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        if (this.f31037a == o1Var.f31037a && Intrinsics.a(this.f31038b, o1Var.f31038b) && Intrinsics.a(this.f31039c, o1Var.f31039c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int c10 = a2.p.c(this.f31038b, Boolean.hashCode(this.f31037a) * 31, 31);
        String str = this.f31039c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return c10 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "ProductCollectionData(isFavoriteHidden=" + this.f31037a + ", productListItems=" + this.f31038b + ", analyticsEventCategory=" + this.f31039c + ")";
    }

    public /* synthetic */ o1(boolean z10) {
        this(null, new ArrayList(), z10);
    }
}
