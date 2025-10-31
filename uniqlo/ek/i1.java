package ek;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final List<zl.g0> f13098a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13099b;

    public i1(ArrayList arrayList, String str) {
        this.f13098a = arrayList;
        this.f13099b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        if (Intrinsics.a(this.f13098a, i1Var.f13098a) && Intrinsics.a(this.f13099b, i1Var.f13099b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        List<zl.g0> list = this.f13098a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f13099b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductListLayoutData(productItems=" + this.f13098a + ", subCategoryId=" + this.f13099b + ")";
    }
}
