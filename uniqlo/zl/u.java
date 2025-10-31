package zl;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
/* loaded from: classes2.dex */
public final class u extends f0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f38936a;

    /* renamed from: b, reason: collision with root package name */
    public final al.d f38937b;

    /* renamed from: c, reason: collision with root package name */
    public final al.d f38938c;

    /* renamed from: d, reason: collision with root package name */
    public final al.d f38939d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f38940e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f38941f;

    /* renamed from: i, reason: collision with root package name */
    public final String f38942i;

    /* renamed from: p, reason: collision with root package name */
    public final String f38943p;

    /* renamed from: q, reason: collision with root package name */
    public final zk.e f38944q;

    /* renamed from: r, reason: collision with root package name */
    public final String f38945r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f38946s;

    public u(String str, al.d dVar, al.d dVar2, al.d dVar3, Long l10, Long l11, String str2, String str3, zk.e eVar, String str4, boolean z10) {
        this.f38936a = str;
        this.f38937b = dVar;
        this.f38938c = dVar2;
        this.f38939d = dVar3;
        this.f38940e = l10;
        this.f38941f = l11;
        this.f38942i = str2;
        this.f38943p = str3;
        this.f38944q = eVar;
        this.f38945r = str4;
        this.f38946s = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (Intrinsics.a(this.f38936a, uVar.f38936a) && Intrinsics.a(this.f38937b, uVar.f38937b) && Intrinsics.a(this.f38938c, uVar.f38938c) && Intrinsics.a(this.f38939d, uVar.f38939d) && Intrinsics.a(this.f38940e, uVar.f38940e) && Intrinsics.a(this.f38941f, uVar.f38941f) && Intrinsics.a(this.f38942i, uVar.f38942i) && Intrinsics.a(this.f38943p, uVar.f38943p) && this.f38944q == uVar.f38944q && Intrinsics.a(this.f38945r, uVar.f38945r) && this.f38946s == uVar.f38946s) {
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
        int i10 = 0;
        String str = this.f38936a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        al.d dVar = this.f38937b;
        if (dVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = dVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        al.d dVar2 = this.f38938c;
        if (dVar2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = dVar2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        al.d dVar3 = this.f38939d;
        if (dVar3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = dVar3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Long l10 = this.f38940e;
        if (l10 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = l10.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Long l11 = this.f38941f;
        if (l11 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = l11.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str2 = this.f38942i;
        if (str2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str2.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str3 = this.f38943p;
        if (str3 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str3.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        zk.e eVar = this.f38944q;
        if (eVar == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = eVar.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str4 = this.f38945r;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return Boolean.hashCode(this.f38946s) + ((i19 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LiveStationBannerData(promotionalText=");
        sb2.append(this.f38936a);
        sb2.append(", promotionalImage=");
        sb2.append(this.f38937b);
        sb2.append(", brandLogo=");
        sb2.append(this.f38938c);
        sb2.append(", icon=");
        sb2.append(this.f38939d);
        sb2.append(", startTime=");
        sb2.append(this.f38940e);
        sb2.append(", endTime=");
        sb2.append(this.f38941f);
        sb2.append(", gaCategory=");
        sb2.append(this.f38942i);
        sb2.append(", gaLabel=");
        sb2.append(this.f38943p);
        sb2.append(", destination=");
        sb2.append(this.f38944q);
        sb2.append(", link=");
        sb2.append(this.f38945r);
        sb2.append(", isDisplay=");
        return a0.f.m(sb2, this.f38946s, ")");
    }

    public u() {
        this(null, null, null, null, null, null, null, null, null, null, false);
    }
}
