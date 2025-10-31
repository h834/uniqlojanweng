package ek;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13085a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13086b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13087c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13088d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13089e;

    /* renamed from: f, reason: collision with root package name */
    public final v0 f13090f;

    /* renamed from: i, reason: collision with root package name */
    public final List<n1> f13091i;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f13092p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f13093q;

    /* renamed from: r, reason: collision with root package name */
    public final String f13094r;

    /* renamed from: s, reason: collision with root package name */
    public final String f13095s;

    /* renamed from: t, reason: collision with root package name */
    public final r f13096t;

    public i() {
        this(null, null, null, null, null, null, null, null, null, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (Intrinsics.a(this.f13085a, iVar.f13085a) && Intrinsics.a(this.f13086b, iVar.f13086b) && Intrinsics.a(this.f13087c, iVar.f13087c) && Intrinsics.a(this.f13088d, iVar.f13088d) && Intrinsics.a(this.f13089e, iVar.f13089e) && Intrinsics.a(this.f13090f, iVar.f13090f) && Intrinsics.a(this.f13091i, iVar.f13091i) && Intrinsics.a(this.f13092p, iVar.f13092p) && Intrinsics.a(this.f13093q, iVar.f13093q) && Intrinsics.a(this.f13094r, iVar.f13094r) && Intrinsics.a(this.f13095s, iVar.f13095s) && Intrinsics.a(this.f13096t, iVar.f13096t)) {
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
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int i10 = 0;
        String str = this.f13085a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13086b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f13087c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f13088d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f13089e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        v0 v0Var = this.f13090f;
        if (v0Var == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = v0Var.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        List<n1> list = this.f13091i;
        if (list == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Integer num = this.f13092p;
        if (num == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = num.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Integer num2 = this.f13093q;
        if (num2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num2.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str6 = this.f13094r;
        if (str6 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str6.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str7 = this.f13095s;
        if (str7 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str7.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        r rVar = this.f13096t;
        if (rVar != null) {
            i10 = rVar.hashCode();
        }
        return i21 + i10;
    }

    @NotNull
    public final String toString() {
        return "CategoryLayoutData(gaCategory=" + this.f13085a + ", gaLabel=" + this.f13086b + ", title=" + this.f13087c + ", description=" + this.f13088d + ", caption=" + this.f13089e + ", media=" + this.f13090f + ", subCategory=" + this.f13091i + ", categoryId=" + this.f13092p + ", parentGenderId=" + this.f13093q + ", type=" + this.f13094r + ", url=" + this.f13095s + ", contentCardER=" + this.f13096t + ")";
    }

    public i(String str, String str2, String str3, String str4, String str5, v0 v0Var, ArrayList arrayList, String str6, String str7, r rVar, int i10) {
        String str8 = (i10 & 1) != 0 ? "" : str;
        String str9 = (i10 & 2) != 0 ? "" : str2;
        String str10 = (i10 & 4) != 0 ? "" : str3;
        String str11 = (i10 & 8) != 0 ? "" : str4;
        String str12 = (i10 & 16) != 0 ? "" : str5;
        v0 v0Var2 = (i10 & 32) != 0 ? null : v0Var;
        ArrayList arrayList2 = (i10 & 64) != 0 ? null : arrayList;
        Integer num = (i10 & 128) != 0 ? 0 : null;
        Integer num2 = (i10 & 256) != 0 ? 0 : null;
        String str13 = (i10 & 512) != 0 ? "" : str6;
        String str14 = (i10 & 1024) == 0 ? str7 : "";
        r rVar2 = (i10 & 2048) == 0 ? rVar : null;
        this.f13085a = str8;
        this.f13086b = str9;
        this.f13087c = str10;
        this.f13088d = str11;
        this.f13089e = str12;
        this.f13090f = v0Var2;
        this.f13091i = arrayList2;
        this.f13092p = num;
        this.f13093q = num2;
        this.f13094r = str13;
        this.f13095s = str14;
        this.f13096t = rVar2;
    }
}
