package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13004a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13005b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13006c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f13007d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f13008e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final r f13009f;

    public b0(String str, @NotNull String src, @NotNull String alt, Integer num, Integer num2, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(alt, "alt");
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13004a = str;
        this.f13005b = src;
        this.f13006c = alt;
        this.f13007d = num;
        this.f13008e = num2;
        this.f13009f = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (Intrinsics.a(this.f13004a, b0Var.f13004a) && Intrinsics.a(this.f13005b, b0Var.f13005b) && Intrinsics.a(this.f13006c, b0Var.f13006c) && Intrinsics.a(this.f13007d, b0Var.f13007d) && Intrinsics.a(this.f13008e, b0Var.f13008e) && Intrinsics.a(this.f13009f, b0Var.f13009f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f13004a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.a.d(this.f13006c, a0.a.d(this.f13005b, hashCode * 31, 31), 31);
        Integer num = this.f13007d;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        Integer num2 = this.f13008e;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return this.f13009f.hashCode() + ((i11 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "ImageLayoutData(type=" + this.f13004a + ", src=" + this.f13005b + ", alt=" + this.f13006c + ", height=" + this.f13007d + ", width=" + this.f13008e + ", contentCardER=" + this.f13009f + ")";
    }
}
