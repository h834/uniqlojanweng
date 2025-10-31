package jm;

import gk.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchStoreBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f20432a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<d> f20433b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f20434c;

    public c(int i10, @NotNull List<d> allStores) {
        boolean z10;
        Intrinsics.checkNotNullParameter(allStores, "allStores");
        this.f20432a = i10;
        this.f20433b = allStores;
        ArrayList arrayList = new ArrayList();
        for (Object obj : allStores) {
            if (((d) obj).f20444k != x.NG_STORE) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        this.f20434c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f20432a == cVar.f20432a && Intrinsics.a(this.f20433b, cVar.f20433b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20433b.hashCode() + (Integer.hashCode(this.f20432a) * 31);
    }

    @NotNull
    public final String toString() {
        return "SearchStoreBusinessModel(totalCount=" + this.f20432a + ", allStores=" + this.f20433b + ")";
    }
}
