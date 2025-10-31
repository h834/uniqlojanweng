package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30950a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f30951b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f30952c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f30953d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f30954e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f30955f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f30956g;

    @NotNull
    public final dn.h h;

    /* renamed from: i, reason: collision with root package name */
    public final String f30957i;

    public h2(String imageUrl, String videoUrl, String altText, boolean z10, Integer num, Integer num2, String str, int i10) {
        dn.h videoPlayerData;
        videoUrl = (i10 & 2) != 0 ? "" : videoUrl;
        altText = (i10 & 4) != 0 ? "" : altText;
        z10 = (i10 & 8) != 0 ? false : z10;
        num = (i10 & 16) != 0 ? null : num;
        num2 = (i10 & 32) != 0 ? null : num2;
        if ((i10 & 128) != 0) {
            videoPlayerData = new dn.h(0);
        } else {
            videoPlayerData = null;
        }
        str = (i10 & 256) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(altText, "altText");
        Intrinsics.checkNotNullParameter(videoPlayerData, "videoPlayerData");
        this.f30950a = imageUrl;
        this.f30951b = videoUrl;
        this.f30952c = altText;
        this.f30953d = z10;
        this.f30954e = num;
        this.f30955f = num2;
        this.f30956g = null;
        this.h = videoPlayerData;
        this.f30957i = str;
        yr.e.a(new f2(this));
        yr.e.a(new g2(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        if (Intrinsics.a(this.f30950a, h2Var.f30950a) && Intrinsics.a(this.f30951b, h2Var.f30951b) && Intrinsics.a(this.f30952c, h2Var.f30952c) && this.f30953d == h2Var.f30953d && Intrinsics.a(this.f30954e, h2Var.f30954e) && Intrinsics.a(this.f30955f, h2Var.f30955f) && Intrinsics.a(this.f30956g, h2Var.f30956g) && Intrinsics.a(this.h, h2Var.h) && Intrinsics.a(this.f30957i, h2Var.f30957i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int d5 = a0.f.d(this.f30953d, a0.a.d(this.f30952c, a0.a.d(this.f30951b, this.f30950a.hashCode() * 31, 31), 31), 31);
        int i10 = 0;
        Integer num = this.f30954e;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        Integer num2 = this.f30955f;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num3 = this.f30956g;
        if (num3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num3.hashCode();
        }
        int hashCode4 = (this.h.hashCode() + ((i12 + hashCode3) * 31)) * 31;
        String str = this.f30957i;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode4 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VideoImageData(imageUrl=");
        sb2.append(this.f30950a);
        sb2.append(", videoUrl=");
        sb2.append(this.f30951b);
        sb2.append(", altText=");
        sb2.append(this.f30952c);
        sb2.append(", loop=");
        sb2.append(this.f30953d);
        sb2.append(", width=");
        sb2.append(this.f30954e);
        sb2.append(", height=");
        sb2.append(this.f30955f);
        sb2.append(", calculatedHeight=");
        sb2.append(this.f30956g);
        sb2.append(", videoPlayerData=");
        sb2.append(this.h);
        sb2.append(", type=");
        return a0.a.n(sb2, this.f30957i, ")");
    }
}
