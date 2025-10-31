package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class x0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13271a;

    /* renamed from: b, reason: collision with root package name */
    public final w0 f13272b;

    /* renamed from: c, reason: collision with root package name */
    public final w0 f13273c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final o f13274d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13275e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13276f;

    /* renamed from: i, reason: collision with root package name */
    public final w0 f13277i;

    /* renamed from: p, reason: collision with root package name */
    public final w0 f13278p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final r f13279q;

    public x0(String str, w0 w0Var, w0 w0Var2, @NotNull o children, String str2, String str3, w0 w0Var3, w0 w0Var4, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13271a = str;
        this.f13272b = w0Var;
        this.f13273c = w0Var2;
        this.f13274d = children;
        this.f13275e = str2;
        this.f13276f = str3;
        this.f13277i = w0Var3;
        this.f13278p = w0Var4;
        this.f13279q = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        if (Intrinsics.a(this.f13271a, x0Var.f13271a) && Intrinsics.a(this.f13272b, x0Var.f13272b) && Intrinsics.a(this.f13273c, x0Var.f13273c) && Intrinsics.a(this.f13274d, x0Var.f13274d) && Intrinsics.a(this.f13275e, x0Var.f13275e) && Intrinsics.a(this.f13276f, x0Var.f13276f) && Intrinsics.a(this.f13277i, x0Var.f13277i) && Intrinsics.a(this.f13278p, x0Var.f13278p) && Intrinsics.a(this.f13279q, x0Var.f13279q)) {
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
        String str = this.f13271a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        w0 w0Var = this.f13272b;
        if (w0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = w0Var.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        w0 w0Var2 = this.f13273c;
        if (w0Var2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = w0Var2.hashCode();
        }
        int hashCode7 = (this.f13274d.hashCode() + ((i12 + hashCode3) * 31)) * 31;
        String str2 = this.f13275e;
        if (str2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str2.hashCode();
        }
        int i13 = (hashCode7 + hashCode4) * 31;
        String str3 = this.f13276f;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        w0 w0Var3 = this.f13277i;
        if (w0Var3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = w0Var3.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        w0 w0Var4 = this.f13278p;
        if (w0Var4 != null) {
            i10 = w0Var4.hashCode();
        }
        return this.f13279q.hashCode() + ((i15 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediaEnhancementLayoutData(type=" + this.f13271a + ", bottomLeftContent=" + this.f13272b + ", bottomRightContent=" + this.f13273c + ", children=" + this.f13274d + ", gaCategory=" + this.f13275e + ", gaLabel=" + this.f13276f + ", topLeftContent=" + this.f13277i + ", topRightContent=" + this.f13278p + ", contentCardER=" + this.f13279q + ")";
    }
}
