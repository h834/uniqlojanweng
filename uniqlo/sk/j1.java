package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final c0 f30974a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f30975b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f30976c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f30977d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f30978e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f30979f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f30980g;
    public final Integer h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final dn.h f30981i;

    /* renamed from: j, reason: collision with root package name */
    public final Boolean f30982j;

    /* renamed from: k, reason: collision with root package name */
    public final String f30983k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f30984l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f30985m;

    /* renamed from: n, reason: collision with root package name */
    public final String f30986n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f30987o;

    /* renamed from: p, reason: collision with root package name */
    public final String f30988p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f30989q;

    public j1(c0 layout, String imageUrl, String videoUrl, String altText, boolean z10, Integer num, Integer num2, Boolean bool, String str, String title, String description, String str2, Integer num3, String str3, Integer num4) {
        dn.h videoPlayerData = new dn.h(0);
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(altText, "altText");
        Intrinsics.checkNotNullParameter(videoPlayerData, "videoPlayerData");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f30974a = layout;
        this.f30975b = imageUrl;
        this.f30976c = videoUrl;
        this.f30977d = altText;
        this.f30978e = z10;
        this.f30979f = num;
        this.f30980g = num2;
        this.h = null;
        this.f30981i = videoPlayerData;
        this.f30982j = bool;
        this.f30983k = str;
        this.f30984l = title;
        this.f30985m = description;
        this.f30986n = str2;
        this.f30987o = num3;
        this.f30988p = str3;
        this.f30989q = num4;
        yr.e.a(new h1(this));
        yr.e.a(new i1(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        if (this.f30974a == j1Var.f30974a && Intrinsics.a(this.f30975b, j1Var.f30975b) && Intrinsics.a(this.f30976c, j1Var.f30976c) && Intrinsics.a(this.f30977d, j1Var.f30977d) && this.f30978e == j1Var.f30978e && Intrinsics.a(this.f30979f, j1Var.f30979f) && Intrinsics.a(this.f30980g, j1Var.f30980g) && Intrinsics.a(this.h, j1Var.h) && Intrinsics.a(this.f30981i, j1Var.f30981i) && Intrinsics.a(this.f30982j, j1Var.f30982j) && Intrinsics.a(this.f30983k, j1Var.f30983k) && Intrinsics.a(this.f30984l, j1Var.f30984l) && Intrinsics.a(this.f30985m, j1Var.f30985m) && Intrinsics.a(this.f30986n, j1Var.f30986n) && Intrinsics.a(this.f30987o, j1Var.f30987o) && Intrinsics.a(this.f30988p, j1Var.f30988p) && Intrinsics.a(this.f30989q, j1Var.f30989q)) {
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
        int d5 = a0.f.d(this.f30978e, a0.a.d(this.f30977d, a0.a.d(this.f30976c, a0.a.d(this.f30975b, this.f30974a.hashCode() * 31, 31), 31), 31), 31);
        int i10 = 0;
        Integer num = this.f30979f;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        Integer num2 = this.f30980g;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num3 = this.h;
        if (num3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num3.hashCode();
        }
        int hashCode9 = (this.f30981i.hashCode() + ((i12 + hashCode3) * 31)) * 31;
        Boolean bool = this.f30982j;
        if (bool == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool.hashCode();
        }
        int i13 = (hashCode9 + hashCode4) * 31;
        String str = this.f30983k;
        if (str == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str.hashCode();
        }
        int d10 = a0.a.d(this.f30985m, a0.a.d(this.f30984l, (i13 + hashCode5) * 31, 31), 31);
        String str2 = this.f30986n;
        if (str2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str2.hashCode();
        }
        int i14 = (d10 + hashCode6) * 31;
        Integer num4 = this.f30987o;
        if (num4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num4.hashCode();
        }
        int i15 = (i14 + hashCode7) * 31;
        String str3 = this.f30988p;
        if (str3 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str3.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        Integer num5 = this.f30989q;
        if (num5 != null) {
            i10 = num5.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        return "NewVideoPlusTextData(layout=" + this.f30974a + ", imageUrl=" + this.f30975b + ", videoUrl=" + this.f30976c + ", altText=" + this.f30977d + ", loop=" + this.f30978e + ", width=" + this.f30979f + ", height=" + this.f30980g + ", calculatedHeight=" + this.h + ", videoPlayerData=" + this.f30981i + ", displayViewItemButton=" + this.f30982j + ", viewItemButtonText=" + this.f30983k + ", title=" + this.f30984l + ", description=" + this.f30985m + ", price=" + this.f30986n + ", priceColor=" + this.f30987o + ", flag=" + this.f30988p + ", flagColor=" + this.f30989q + ")";
    }
}
