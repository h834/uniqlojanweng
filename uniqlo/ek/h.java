package ek;

import ek.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERDestinationBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h extends t {

    /* renamed from: c, reason: collision with root package name */
    public boolean f13074c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13075d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13076e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13077f;

    /* renamed from: i, reason: collision with root package name */
    public final k f13078i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final t.a f13079p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(boolean z10, int i10, boolean z11, k kVar, t.a dest, int i11) {
        super(dest);
        z11 = (i11 & 4) != 0 ? true : z11;
        boolean z12 = (i11 & 8) != 0;
        kVar = (i11 & 16) != 0 ? null : kVar;
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.f13074c = z10;
        this.f13075d = i10;
        this.f13076e = z11;
        this.f13077f = z12;
        this.f13078i = kVar;
        this.f13079p = dest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f13074c == hVar.f13074c && this.f13075d == hVar.f13075d && this.f13076e == hVar.f13076e && this.f13077f == hVar.f13077f && Intrinsics.a(this.f13078i, hVar.f13078i) && Intrinsics.a(this.f13079p, hVar.f13079p)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.f.d(this.f13077f, a0.f.d(this.f13076e, ag.x.c(this.f13075d, Boolean.hashCode(this.f13074c) * 31, 31), 31), 31);
        k kVar = this.f13078i;
        if (kVar == null) {
            hashCode = 0;
        } else {
            hashCode = kVar.hashCode();
        }
        return this.f13079p.hashCode() + ((d5 + hashCode) * 31);
    }

    @NotNull
    public final String toString() {
        return "CategoryDestination(showSubCategory=" + this.f13074c + ", position=" + this.f13075d + ", showAnimation=" + this.f13076e + ", showCategoryAnimation=" + this.f13077f + ", model=" + this.f13078i + ", dest=" + this.f13079p + ")";
    }
}
