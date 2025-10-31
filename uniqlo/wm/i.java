package wm;

import a2.p;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterState.kt */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f34821a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f34822b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<d> f34823c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<b> f34824d;

    public i(@NotNull g gender, @NotNull h modelHeight, @NotNull List<d> colors, @NotNull List<b> clothesSizes) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(modelHeight, "modelHeight");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(clothesSizes, "clothesSizes");
        this.f34821a = gender;
        this.f34822b = modelHeight;
        this.f34823c = colors;
        this.f34824d = clothesSizes;
    }

    public static i a(i iVar, g gender, h modelHeight, List colors, List clothesSizes, int i10) {
        if ((i10 & 1) != 0) {
            gender = iVar.f34821a;
        }
        if ((i10 & 2) != 0) {
            modelHeight = iVar.f34822b;
        }
        if ((i10 & 4) != 0) {
            colors = iVar.f34823c;
        }
        if ((i10 & 8) != 0) {
            clothesSizes = iVar.f34824d;
        }
        iVar.getClass();
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(modelHeight, "modelHeight");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(clothesSizes, "clothesSizes");
        return new i(gender, modelHeight, colors, clothesSizes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f34821a == iVar.f34821a && Intrinsics.a(this.f34822b, iVar.f34822b) && Intrinsics.a(this.f34823c, iVar.f34823c) && Intrinsics.a(this.f34824d, iVar.f34824d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34824d.hashCode() + p.c(this.f34823c, (this.f34822b.hashCode() + (this.f34821a.hashCode() * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "SelectedFilters(gender=" + this.f34821a + ", modelHeight=" + this.f34822b + ", colors=" + this.f34823c + ", clothesSizes=" + this.f34824d + ")";
    }
}
