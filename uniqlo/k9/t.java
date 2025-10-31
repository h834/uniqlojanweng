package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayPromotion.kt */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("registrationImageUrl")
    private final String f20718a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("promotionImageUrl")
    private final String f20719b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("promotionDestinationUrl")
    private final String f20720c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("backgroundColor")
    private final String f20721d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("gradationColor")
    private final String f20722e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("startTime")
    private final Long f20723f;

    /* renamed from: g, reason: collision with root package name */
    @kh.b("endTime")
    private final Long f20724g;

    @kh.b("promotionCode")
    private final String h;

    public final String a() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (Intrinsics.a(this.f20718a, tVar.f20718a) && Intrinsics.a(this.f20719b, tVar.f20719b) && Intrinsics.a(this.f20720c, tVar.f20720c) && Intrinsics.a(this.f20721d, tVar.f20721d) && Intrinsics.a(this.f20722e, tVar.f20722e) && Intrinsics.a(this.f20723f, tVar.f20723f) && Intrinsics.a(this.f20724g, tVar.f20724g) && Intrinsics.a(this.h, tVar.h)) {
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
        String str = this.f20718a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20719b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f20720c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f20721d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f20722e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Long l10 = this.f20723f;
        if (l10 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = l10.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Long l11 = this.f20724g;
        if (l11 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = l11.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str6 = this.h;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i17 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PayPromotion(registrationImageUrl=");
        sb2.append(this.f20718a);
        sb2.append(", promotionImageUrl=");
        sb2.append(this.f20719b);
        sb2.append(", promotionDestinationUrl=");
        sb2.append(this.f20720c);
        sb2.append(", backgroundColor=");
        sb2.append(this.f20721d);
        sb2.append(", gradationColor=");
        sb2.append(this.f20722e);
        sb2.append(", startTime=");
        sb2.append(this.f20723f);
        sb2.append(", endTime=");
        sb2.append(this.f20724g);
        sb2.append(", promotionCode=");
        return androidx.activity.b.h(sb2, this.h, ')');
    }
}
