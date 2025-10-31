package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j2 extends b1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30990a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f30991b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f30992c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f30993d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f30994e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f30995f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f30996g;

    @NotNull
    public final dn.h h;

    public j2() {
        this(null, null, null, false, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        if (Intrinsics.a(this.f30990a, j2Var.f30990a) && Intrinsics.a(this.f30991b, j2Var.f30991b) && Intrinsics.a(this.f30992c, j2Var.f30992c) && this.f30993d == j2Var.f30993d && Intrinsics.a(this.f30994e, j2Var.f30994e) && Intrinsics.a(this.f30995f, j2Var.f30995f) && Intrinsics.a(this.f30996g, j2Var.f30996g) && Intrinsics.a(this.h, j2Var.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int d5 = a0.f.d(this.f30993d, a0.a.d(this.f30992c, a0.a.d(this.f30991b, this.f30990a.hashCode() * 31, 31), 31), 31);
        int i10 = 0;
        Integer num = this.f30994e;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        Integer num2 = this.f30995f;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num3 = this.f30996g;
        if (num3 != null) {
            i10 = num3.hashCode();
        }
        return this.h.hashCode() + ((i12 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "VideoInline(posterImage=" + this.f30990a + ", videoUrl=" + this.f30991b + ", altText=" + this.f30992c + ", loop=" + this.f30993d + ", width=" + this.f30994e + ", height=" + this.f30995f + ", calculatedHeight=" + this.f30996g + ", videoPlayerData=" + this.h + ")";
    }

    public j2(@NotNull String posterImage, @NotNull String videoUrl, @NotNull String altText, boolean z10, Integer num, Integer num2, Integer num3, @NotNull dn.h videoPlayerData) {
        Intrinsics.checkNotNullParameter(posterImage, "posterImage");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(altText, "altText");
        Intrinsics.checkNotNullParameter(videoPlayerData, "videoPlayerData");
        this.f30990a = posterImage;
        this.f30991b = videoUrl;
        this.f30992c = altText;
        this.f30993d = z10;
        this.f30994e = num;
        this.f30995f = num2;
        this.f30996g = num3;
        this.h = videoPlayerData;
    }

    public /* synthetic */ j2(String str, String str2, String str3, boolean z10, Integer num, Integer num2, int i10) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : num2, null, (i10 & 128) != 0 ? new dn.h(0) : null);
    }
}
