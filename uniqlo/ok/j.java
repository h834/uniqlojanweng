package ok;

import gk.k;
import h1.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteProductItemForActionMenu.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25881a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f25882b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f25883c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f25884d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f25885e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final k f25886f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f25887g;

    @NotNull
    public final n h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final n f25888i;

    public j(@NotNull String colorChip, @NotNull String colorText, @NotNull String size, @NotNull String pld, @NotNull String genderName, @NotNull k collectionProductIds, boolean z10) {
        Intrinsics.checkNotNullParameter(colorChip, "colorChip");
        Intrinsics.checkNotNullParameter(colorText, "colorText");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(pld, "pld");
        Intrinsics.checkNotNullParameter(genderName, "genderName");
        Intrinsics.checkNotNullParameter(collectionProductIds, "collectionProductIds");
        this.f25881a = colorChip;
        this.f25882b = colorText;
        this.f25883c = size;
        this.f25884d = pld;
        this.f25885e = genderName;
        this.f25886f = collectionProductIds;
        this.f25887g = z10;
        this.h = new n(false);
        this.f25888i = new n(false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (Intrinsics.a(this.f25881a, jVar.f25881a) && Intrinsics.a(this.f25882b, jVar.f25882b) && Intrinsics.a(this.f25883c, jVar.f25883c) && Intrinsics.a(this.f25884d, jVar.f25884d) && Intrinsics.a(this.f25885e, jVar.f25885e) && Intrinsics.a(this.f25886f, jVar.f25886f) && this.f25887g == jVar.f25887g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25887g) + ((this.f25886f.hashCode() + a0.a.d(this.f25885e, a0.a.d(this.f25884d, a0.a.d(this.f25883c, a0.a.d(this.f25882b, this.f25881a.hashCode() * 31, 31), 31), 31), 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteProductItemForActionMenu(colorChip=");
        sb2.append(this.f25881a);
        sb2.append(", colorText=");
        sb2.append(this.f25882b);
        sb2.append(", size=");
        sb2.append(this.f25883c);
        sb2.append(", pld=");
        sb2.append(this.f25884d);
        sb2.append(", genderName=");
        sb2.append(this.f25885e);
        sb2.append(", collectionProductIds=");
        sb2.append(this.f25886f);
        sb2.append(", isRepresentative=");
        return a0.f.m(sb2, this.f25887g, ")");
    }
}
