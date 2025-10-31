package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36134a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36135b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f36136c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f36137d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<v> f36138e;

    public u(@NotNull String groupId, @NotNull String positionName, @NotNull String unit, boolean z10, @NotNull List<v> methods) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(positionName, "positionName");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.f36134a = groupId;
        this.f36135b = positionName;
        this.f36136c = unit;
        this.f36137d = z10;
        this.f36138e = methods;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (Intrinsics.a(this.f36134a, uVar.f36134a) && Intrinsics.a(this.f36135b, uVar.f36135b) && Intrinsics.a(this.f36136c, uVar.f36136c) && this.f36137d == uVar.f36137d && Intrinsics.a(this.f36138e, uVar.f36138e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36138e.hashCode() + a0.f.d(this.f36137d, a0.a.d(this.f36136c, a0.a.d(this.f36135b, this.f36134a.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductAlteration(groupId=");
        sb2.append(this.f36134a);
        sb2.append(", positionName=");
        sb2.append(this.f36135b);
        sb2.append(", unit=");
        sb2.append(this.f36136c);
        sb2.append(", alterationRequired=");
        sb2.append(this.f36137d);
        sb2.append(", methods=");
        return androidx.activity.b.i(sb2, this.f36138e, ")");
    }
}
