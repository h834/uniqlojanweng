package ll;

import ag.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f22566a;

    /* renamed from: b, reason: collision with root package name */
    public final String f22567b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22568c;

    /* renamed from: d, reason: collision with root package name */
    public final String f22569d;

    /* renamed from: e, reason: collision with root package name */
    public final String f22570e;

    /* renamed from: f, reason: collision with root package name */
    public final String f22571f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f22572g;
    public final f h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f22573i;

    /* renamed from: j, reason: collision with root package name */
    public final c f22574j;

    /* renamed from: k, reason: collision with root package name */
    public final int f22575k;

    /* renamed from: l, reason: collision with root package name */
    public final String f22576l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f22577m;

    public d(String str, String str2, String str3, String str4, String str5, String str6, Long l10, f fVar, Long l11, c cVar, int i10, String str7, boolean z10) {
        this.f22566a = str;
        this.f22567b = str2;
        this.f22568c = str3;
        this.f22569d = str4;
        this.f22570e = str5;
        this.f22571f = str6;
        this.f22572g = l10;
        this.h = fVar;
        this.f22573i = l11;
        this.f22574j = cVar;
        this.f22575k = i10;
        this.f22576l = str7;
        this.f22577m = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f22566a, dVar.f22566a) && Intrinsics.a(this.f22567b, dVar.f22567b) && Intrinsics.a(this.f22568c, dVar.f22568c) && Intrinsics.a(this.f22569d, dVar.f22569d) && Intrinsics.a(this.f22570e, dVar.f22570e) && Intrinsics.a(this.f22571f, dVar.f22571f) && Intrinsics.a(this.f22572g, dVar.f22572g) && this.h == dVar.h && Intrinsics.a(this.f22573i, dVar.f22573i) && this.f22574j == dVar.f22574j && this.f22575k == dVar.f22575k && Intrinsics.a(this.f22576l, dVar.f22576l) && this.f22577m == dVar.f22577m) {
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
        int i10 = 0;
        String str = this.f22566a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f22567b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f22568c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f22569d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f22570e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f22571f;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Long l10 = this.f22572g;
        if (l10 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = l10.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        f fVar = this.h;
        if (fVar == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = fVar.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Long l11 = this.f22573i;
        if (l11 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = l11.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        c cVar = this.f22574j;
        if (cVar == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = cVar.hashCode();
        }
        int c10 = x.c(this.f22575k, (i19 + hashCode10) * 31, 31);
        String str7 = this.f22576l;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return Boolean.hashCode(this.f22577m) + ((c10 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MessageItem(id=");
        sb2.append(this.f22566a);
        sb2.append(", title=");
        sb2.append(this.f22567b);
        sb2.append(", body=");
        sb2.append(this.f22568c);
        sb2.append(", sender=");
        sb2.append(this.f22569d);
        sb2.append(", transition=");
        sb2.append(this.f22570e);
        sb2.append(", iconUrl=");
        sb2.append(this.f22571f);
        sb2.append(", deliveryDatetime=");
        sb2.append(this.f22572g);
        sb2.append(", type=");
        sb2.append(this.h);
        sb2.append(", deliveryId=");
        sb2.append(this.f22573i);
        sb2.append(", deliveryIdType=");
        sb2.append(this.f22574j);
        sb2.append(", deliverySegment=");
        sb2.append(this.f22575k);
        sb2.append(", imageUrl=");
        sb2.append(this.f22576l);
        sb2.append(", isNewArrival=");
        return a0.f.m(sb2, this.f22577m, ")");
    }
}
