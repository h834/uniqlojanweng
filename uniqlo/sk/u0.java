package sk;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class u0 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<n0> f31091a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<m> f31092b;

    /* renamed from: c, reason: collision with root package name */
    public final e f31093c;

    /* renamed from: d, reason: collision with root package name */
    public final gp.e<?> f31094d;

    /* renamed from: e, reason: collision with root package name */
    public final e7.c<Drawable> f31095e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f31096f;

    public u0() {
        throw null;
    }

    public u0(ArrayList listItems, ArrayList destinations, e eVar, int i10) {
        eVar = (i10 & 4) != 0 ? null : eVar;
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(destinations, "destinations");
        this.f31091a = listItems;
        this.f31092b = destinations;
        this.f31093c = eVar;
        this.f31094d = null;
        this.f31095e = null;
        this.f31096f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (Intrinsics.a(this.f31091a, u0Var.f31091a) && Intrinsics.a(this.f31092b, u0Var.f31092b) && Intrinsics.a(this.f31093c, u0Var.f31093c) && Intrinsics.a(this.f31094d, u0Var.f31094d) && Intrinsics.a(this.f31095e, u0Var.f31095e) && this.f31096f == u0Var.f31096f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int c10 = a2.p.c(this.f31092b, this.f31091a.hashCode() * 31, 31);
        int i10 = 0;
        e eVar = this.f31093c;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        int i11 = (c10 + hashCode) * 31;
        gp.e<?> eVar2 = this.f31094d;
        if (eVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = eVar2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        e7.c<Drawable> cVar = this.f31095e;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return Boolean.hashCode(this.f31096f) + ((i12 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediaBannerHorizontalListData(listItems=" + this.f31091a + ", destinations=" + this.f31092b + ", autoPlay=" + this.f31093c + ", adapter=" + this.f31094d + ", target=" + this.f31095e + ", isAttachedToWindow=" + this.f31096f + ")";
    }
}
