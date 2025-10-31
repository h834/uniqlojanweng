package c8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductIds.kt */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f7231a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7232b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7233c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7234d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7235e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f7236f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f7237g;

    public /* synthetic */ d0(String str, String str2, String str3, String str4, String str5, Boolean bool, int i10) {
        this(str, str2, str3, str4, str5, (i10 & 32) != 0 ? null : bool, (Integer) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (Intrinsics.a(this.f7231a, d0Var.f7231a) && Intrinsics.a(this.f7232b, d0Var.f7232b) && Intrinsics.a(this.f7233c, d0Var.f7233c) && Intrinsics.a(this.f7234d, d0Var.f7234d) && Intrinsics.a(this.f7235e, d0Var.f7235e) && Intrinsics.a(this.f7236f, d0Var.f7236f) && Intrinsics.a(this.f7237g, d0Var.f7237g)) {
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
        String str = this.f7231a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f7232b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f7233c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f7234d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f7235e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Boolean bool = this.f7236f;
        if (bool == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = bool.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num = this.f7237g;
        if (num != null) {
            i10 = num.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductIds(l1Id=");
        sb2.append(this.f7231a);
        sb2.append(", colorCode=");
        sb2.append(this.f7232b);
        sb2.append(", sizeCode=");
        sb2.append(this.f7233c);
        sb2.append(", pldCode=");
        sb2.append(this.f7234d);
        sb2.append(", l2Id=");
        sb2.append(this.f7235e);
        sb2.append(", isRepresentative=");
        sb2.append(this.f7236f);
        sb2.append(", sortIndex=");
        return a0.a.m(sb2, this.f7237g, ')');
    }

    public d0(String str, String str2, String str3, String str4, String str5, Boolean bool, Integer num) {
        this.f7231a = str;
        this.f7232b = str2;
        this.f7233c = str3;
        this.f7234d = str4;
        this.f7235e = str5;
        this.f7236f = bool;
        this.f7237g = num;
    }
}
