package wm;

import a2.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterState.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<g> f34804a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<h> f34805b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<d> f34806c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<b> f34807d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends g> genders, @NotNull List<h> modelHeights, @NotNull List<d> colors, @NotNull List<b> clothesSizes) {
        Intrinsics.checkNotNullParameter(genders, "genders");
        Intrinsics.checkNotNullParameter(modelHeights, "modelHeights");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(clothesSizes, "clothesSizes");
        this.f34804a = genders;
        this.f34805b = modelHeights;
        this.f34806c = colors;
        this.f34807d = clothesSizes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a a(a aVar, ArrayList arrayList, List colors, ArrayList arrayList2, int i10) {
        List<g> genders;
        if ((i10 & 1) != 0) {
            genders = aVar.f34804a;
        } else {
            genders = null;
        }
        List modelHeights = arrayList;
        if ((i10 & 2) != 0) {
            modelHeights = aVar.f34805b;
        }
        if ((i10 & 4) != 0) {
            colors = aVar.f34806c;
        }
        List clothesSizes = arrayList2;
        if ((i10 & 8) != 0) {
            clothesSizes = aVar.f34807d;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(genders, "genders");
        Intrinsics.checkNotNullParameter(modelHeights, "modelHeights");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(clothesSizes, "clothesSizes");
        return new a(genders, modelHeights, colors, clothesSizes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f34804a, aVar.f34804a) && Intrinsics.a(this.f34805b, aVar.f34805b) && Intrinsics.a(this.f34806c, aVar.f34806c) && Intrinsics.a(this.f34807d, aVar.f34807d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34807d.hashCode() + p.c(this.f34806c, p.c(this.f34805b, this.f34804a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "AllFilters(genders=" + this.f34804a + ", modelHeights=" + this.f34805b + ", colors=" + this.f34806c + ", clothesSizes=" + this.f34807d + ")";
    }
}
