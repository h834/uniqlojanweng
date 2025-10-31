package com.fastretailing.data.product.entity.local;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrendingWordsResult.kt */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("total")
    private Integer f8154a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("items")
    @NotNull
    private ArrayList<d> f8155b;

    public o() {
        ArrayList<d> items = new ArrayList<>();
        Intrinsics.checkNotNullParameter(items, "items");
        this.f8154a = null;
        this.f8155b = items;
    }

    @NotNull
    public final ArrayList<d> a() {
        return this.f8155b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (Intrinsics.a(this.f8154a, oVar.f8154a) && Intrinsics.a(this.f8155b, oVar.f8155b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.f8154a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return this.f8155b.hashCode() + (hashCode * 31);
    }

    @NotNull
    public final String toString() {
        return "TrendingWordsResult(total=" + this.f8154a + ", items=" + this.f8155b + ')';
    }
}
