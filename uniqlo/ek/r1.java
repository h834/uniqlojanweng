package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class r1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13194a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13195b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13196c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f13197d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13198e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f13199f;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f13200i;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f13201p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final dn.h f13202q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final r f13203r;

    public r1(String str, String videoUrl, String posterImage, String altText, boolean z10, String aspectRatio, Integer num, Integer num2, r contentCardER) {
        dn.h videoPlayerData = new dn.h(0);
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(posterImage, "posterImage");
        Intrinsics.checkNotNullParameter(altText, "altText");
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        Intrinsics.checkNotNullParameter(videoPlayerData, "videoPlayerData");
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13194a = str;
        this.f13195b = videoUrl;
        this.f13196c = posterImage;
        this.f13197d = altText;
        this.f13198e = z10;
        this.f13199f = aspectRatio;
        this.f13200i = num;
        this.f13201p = num2;
        this.f13202q = videoPlayerData;
        this.f13203r = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        if (Intrinsics.a(this.f13194a, r1Var.f13194a) && Intrinsics.a(this.f13195b, r1Var.f13195b) && Intrinsics.a(this.f13196c, r1Var.f13196c) && Intrinsics.a(this.f13197d, r1Var.f13197d) && this.f13198e == r1Var.f13198e && Intrinsics.a(this.f13199f, r1Var.f13199f) && Intrinsics.a(this.f13200i, r1Var.f13200i) && Intrinsics.a(this.f13201p, r1Var.f13201p) && Intrinsics.a(this.f13202q, r1Var.f13202q) && Intrinsics.a(this.f13203r, r1Var.f13203r)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f13194a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.a.d(this.f13199f, a0.f.d(this.f13198e, a0.a.d(this.f13197d, a0.a.d(this.f13196c, a0.a.d(this.f13195b, hashCode * 31, 31), 31), 31), 31), 31);
        Integer num = this.f13200i;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        Integer num2 = this.f13201p;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return this.f13203r.hashCode() + ((this.f13202q.hashCode() + ((i11 + i10) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "VideoInLineLayoutData(type=" + this.f13194a + ", videoUrl=" + this.f13195b + ", posterImage=" + this.f13196c + ", altText=" + this.f13197d + ", loop=" + this.f13198e + ", aspectRatio=" + this.f13199f + ", height=" + this.f13200i + ", width=" + this.f13201p + ", videoPlayerData=" + this.f13202q + ", contentCardER=" + this.f13203r + ")";
    }
}
