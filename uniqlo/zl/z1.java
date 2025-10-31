package zl;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPickupList.kt */
/* loaded from: classes2.dex */
public final class z1 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f39045a;

    /* renamed from: b, reason: collision with root package name */
    public final String f39046b;

    /* renamed from: c, reason: collision with root package name */
    public final String f39047c;

    public z1(@NotNull String targetKey, String str, String str2) {
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        this.f39045a = targetKey;
        this.f39046b = str;
        this.f39047c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        if (Intrinsics.a(this.f39045a, z1Var.f39045a) && Intrinsics.a(this.f39046b, z1Var.f39046b) && Intrinsics.a(this.f39047c, z1Var.f39047c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f39045a.hashCode() * 31;
        int i10 = 0;
        String str = this.f39046b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.f39047c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductPickupList(targetKey=");
        sb2.append(this.f39045a);
        sb2.append(", genderKey=");
        sb2.append(this.f39046b);
        sb2.append(", title=");
        return a0.a.n(sb2, this.f39047c, ")");
    }
}
