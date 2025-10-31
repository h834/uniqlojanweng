package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class x1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<w1> f31129a;

    /* renamed from: b, reason: collision with root package name */
    public final gp.e<?> f31130b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f31131c;

    public x1() {
        throw null;
    }

    public x1(ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f31129a = items;
        this.f31130b = null;
        this.f31131c = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        if (Intrinsics.a(this.f31129a, x1Var.f31129a) && Intrinsics.a(this.f31130b, x1Var.f31130b) && this.f31131c == x1Var.f31131c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f31129a.hashCode() * 31;
        gp.e<?> eVar = this.f31130b;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        return Boolean.hashCode(this.f31131c) + ((hashCode2 + hashCode) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SingleMediaListData(items=");
        sb2.append(this.f31129a);
        sb2.append(", adapter=");
        sb2.append(this.f31130b);
        sb2.append(", isAttachedToWindow=");
        return a0.f.m(sb2, this.f31131c, ")");
    }
}
