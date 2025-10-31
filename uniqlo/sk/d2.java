package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d2 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30896a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f30897b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f30898c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final u f30899d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final c f30900e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final l0 f30901f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f30902g;

    public d2(@NotNull String title, @NotNull String subTitle, Integer num, @NotNull u headerType, @NotNull c alignment, @NotNull l0 margins, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(headerType, "headerType");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(margins, "margins");
        this.f30896a = title;
        this.f30897b = subTitle;
        this.f30898c = num;
        this.f30899d = headerType;
        this.f30900e = alignment;
        this.f30901f = margins;
        this.f30902g = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        if (Intrinsics.a(this.f30896a, d2Var.f30896a) && Intrinsics.a(this.f30897b, d2Var.f30897b) && Intrinsics.a(this.f30898c, d2Var.f30898c) && this.f30899d == d2Var.f30899d && this.f30900e == d2Var.f30900e && this.f30901f == d2Var.f30901f && this.f30902g == d2Var.f30902g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f30897b, this.f30896a.hashCode() * 31, 31);
        Integer num = this.f30898c;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return Boolean.hashCode(this.f30902g) + ((this.f30901f.hashCode() + ((this.f30900e.hashCode() + ((this.f30899d.hashCode() + ((d5 + hashCode) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TitleData(title=");
        sb2.append(this.f30896a);
        sb2.append(", subTitle=");
        sb2.append(this.f30897b);
        sb2.append(", color=");
        sb2.append(this.f30898c);
        sb2.append(", headerType=");
        sb2.append(this.f30899d);
        sb2.append(", alignment=");
        sb2.append(this.f30900e);
        sb2.append(", margins=");
        sb2.append(this.f30901f);
        sb2.append(", uppercase=");
        return a0.f.m(sb2, this.f30902g, ")");
    }
}
