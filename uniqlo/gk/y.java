package gk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreArea.kt */
/* loaded from: classes2.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final y f14869d = new y("", 0, Integer.valueOf(R.string.text_filter_not_spefified));

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final y f14870e = new y("", -1, null);

    /* renamed from: a, reason: collision with root package name */
    public final int f14871a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f14872b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f14873c;

    public /* synthetic */ y() {
        throw null;
    }

    public y(@NotNull String areaName, int i10, Integer num) {
        Intrinsics.checkNotNullParameter(areaName, "areaName");
        this.f14871a = i10;
        this.f14872b = areaName;
        this.f14873c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f14871a == yVar.f14871a && Intrinsics.a(this.f14872b, yVar.f14872b) && Intrinsics.a(this.f14873c, yVar.f14873c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f14872b, Integer.hashCode(this.f14871a) * 31, 31);
        Integer num = this.f14873c;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "StoreArea(areaCode=" + this.f14871a + ", areaName=" + this.f14872b + ", areaLabel=" + this.f14873c + ")";
    }
}
