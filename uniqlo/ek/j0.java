package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13103a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13104b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13105c;

    /* renamed from: d, reason: collision with root package name */
    public final v0 f13106d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13107e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final dn.h f13108f;

    /* renamed from: i, reason: collision with root package name */
    public final o f13109i;

    /* renamed from: p, reason: collision with root package name */
    public final CmsContentVariantType f13110p;

    /* renamed from: q, reason: collision with root package name */
    public final o0 f13111q;

    /* renamed from: r, reason: collision with root package name */
    public final r f13112r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final yr.d f13113s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final yr.d f13114t;

    @NotNull
    public final yr.d u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final yr.d f13115v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final yr.d f13116w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final yr.d f13117x;

    public j0(String str, String str2, String str3, v0 v0Var, String str4, o oVar, CmsContentVariantType cmsContentVariantType, o0 o0Var, r rVar, int i10) {
        dn.h videoPlayerData;
        v0Var = (i10 & 8) != 0 ? null : v0Var;
        str4 = (i10 & 16) != 0 ? "" : str4;
        if ((i10 & 32) != 0) {
            videoPlayerData = new dn.h(0);
        } else {
            videoPlayerData = null;
        }
        oVar = (i10 & 64) != 0 ? null : oVar;
        cmsContentVariantType = (i10 & 128) != 0 ? null : cmsContentVariantType;
        o0Var = (i10 & 256) != 0 ? null : o0Var;
        rVar = (i10 & 512) != 0 ? null : rVar;
        Intrinsics.checkNotNullParameter(videoPlayerData, "videoPlayerData");
        this.f13103a = str;
        this.f13104b = str2;
        this.f13105c = str3;
        this.f13106d = v0Var;
        this.f13107e = str4;
        this.f13108f = videoPlayerData;
        this.f13109i = oVar;
        this.f13110p = cmsContentVariantType;
        this.f13111q = o0Var;
        this.f13112r = rVar;
        this.f13113s = yr.e.a(new d0(this));
        this.f13114t = yr.e.a(new e0(this));
        this.u = yr.e.a(new g0(this));
        this.f13115v = yr.e.a(new h0(this));
        this.f13116w = yr.e.a(new f0(this));
        this.f13117x = yr.e.a(new i0(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (Intrinsics.a(this.f13103a, j0Var.f13103a) && Intrinsics.a(this.f13104b, j0Var.f13104b) && Intrinsics.a(this.f13105c, j0Var.f13105c) && Intrinsics.a(this.f13106d, j0Var.f13106d) && Intrinsics.a(this.f13107e, j0Var.f13107e) && Intrinsics.a(this.f13108f, j0Var.f13108f) && Intrinsics.a(this.f13109i, j0Var.f13109i) && this.f13110p == j0Var.f13110p && Intrinsics.a(this.f13111q, j0Var.f13111q) && Intrinsics.a(this.f13112r, j0Var.f13112r)) {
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
        int i10 = 0;
        String str = this.f13103a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13104b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f13105c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        v0 v0Var = this.f13106d;
        if (v0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = v0Var.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f13107e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int hashCode9 = (this.f13108f.hashCode() + ((i14 + hashCode5) * 31)) * 31;
        o oVar = this.f13109i;
        if (oVar == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = oVar.hashCode();
        }
        int i15 = (hashCode9 + hashCode6) * 31;
        CmsContentVariantType cmsContentVariantType = this.f13110p;
        if (cmsContentVariantType == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = cmsContentVariantType.hashCode();
        }
        int i16 = (i15 + hashCode7) * 31;
        o0 o0Var = this.f13111q;
        if (o0Var == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = o0Var.hashCode();
        }
        int i17 = (i16 + hashCode8) * 31;
        r rVar = this.f13112r;
        if (rVar != null) {
            i10 = rVar.hashCode();
        }
        return i17 + i10;
    }

    @NotNull
    public final String toString() {
        return "ImagePlusTextLayoutData(title=" + this.f13103a + ", description=" + this.f13104b + ", caption=" + this.f13105c + ", media=" + this.f13106d + ", type=" + this.f13107e + ", videoPlayerData=" + this.f13108f + ", mediaChildrenLayoutData=" + this.f13109i + ", variant=" + this.f13110p + ", link=" + this.f13111q + ", contentCardER=" + this.f13112r + ")";
    }
}
