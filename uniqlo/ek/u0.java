package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class u0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13232a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13233b;

    /* renamed from: c, reason: collision with root package name */
    public final fk.d f13234c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f13235d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f13236e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13237f;

    /* renamed from: i, reason: collision with root package name */
    public final String f13238i;

    /* renamed from: p, reason: collision with root package name */
    public final List<o> f13239p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final r f13240q;

    /* JADX WARN: Multi-variable type inference failed */
    public u0(String str, boolean z10, fk.d dVar, Boolean bool, Boolean bool2, String str2, String str3, List<? extends o> list, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13232a = str;
        this.f13233b = z10;
        this.f13234c = dVar;
        this.f13235d = bool;
        this.f13236e = bool2;
        this.f13237f = str2;
        this.f13238i = str3;
        this.f13239p = list;
        this.f13240q = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (Intrinsics.a(this.f13232a, u0Var.f13232a) && this.f13233b == u0Var.f13233b && this.f13234c == u0Var.f13234c && Intrinsics.a(this.f13235d, u0Var.f13235d) && Intrinsics.a(this.f13236e, u0Var.f13236e) && Intrinsics.a(this.f13237f, u0Var.f13237f) && Intrinsics.a(this.f13238i, u0Var.f13238i) && Intrinsics.a(this.f13239p, u0Var.f13239p) && Intrinsics.a(this.f13240q, u0Var.f13240q)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int i10 = 0;
        String str = this.f13232a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.f.d(this.f13233b, hashCode * 31, 31);
        fk.d dVar = this.f13234c;
        if (dVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = dVar.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        Boolean bool = this.f13235d;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        Boolean bool2 = this.f13236e;
        if (bool2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str2 = this.f13237f;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        String str3 = this.f13238i;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        List<o> list = this.f13239p;
        if (list != null) {
            i10 = list.hashCode();
        }
        return this.f13240q.hashCode() + ((i15 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediaCarouselLayoutData(type=" + this.f13232a + ", isSeparateComponent=" + this.f13233b + ", arrowVariant=" + this.f13234c + ", autoplay=" + this.f13235d + ", ecRenewal=" + this.f13236e + ", gaCategory=" + this.f13237f + ", gaLabel=" + this.f13238i + ", childList=" + this.f13239p + ", contentCardER=" + this.f13240q + ")";
    }
}
