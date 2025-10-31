package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class o1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13166a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13167b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13168c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13169d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13170e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13171f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final t f13172i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final r f13173p;

    public o1(String str, String str2, String str3, String str4, String str5, String str6, @NotNull t destination, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13166a = str;
        this.f13167b = str2;
        this.f13168c = str3;
        this.f13169d = str4;
        this.f13170e = str5;
        this.f13171f = str6;
        this.f13172i = destination;
        this.f13173p = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        if (Intrinsics.a(this.f13166a, o1Var.f13166a) && Intrinsics.a(this.f13167b, o1Var.f13167b) && Intrinsics.a(this.f13168c, o1Var.f13168c) && Intrinsics.a(this.f13169d, o1Var.f13169d) && Intrinsics.a(this.f13170e, o1Var.f13170e) && Intrinsics.a(this.f13171f, o1Var.f13171f) && Intrinsics.a(this.f13172i, o1Var.f13172i) && Intrinsics.a(this.f13173p, o1Var.f13173p)) {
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
        int i10 = 0;
        String str = this.f13166a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13167b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f13168c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f13169d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f13170e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f13171f;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return this.f13173p.hashCode() + ((this.f13172i.hashCode() + ((i15 + i10) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "TabChildrenLayoutData(type=" + this.f13166a + ", gaCategory=" + this.f13167b + ", gaLabel=" + this.f13168c + ", label=" + this.f13169d + ", target=" + this.f13170e + ", url=" + this.f13171f + ", destination=" + this.f13172i + ", contentCardER=" + this.f13173p + ")";
    }
}
