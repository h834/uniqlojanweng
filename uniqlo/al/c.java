package al;

import a0.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zk.e;

/* compiled from: LiveStationBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f1194a;

    /* renamed from: b, reason: collision with root package name */
    public final d f1195b;

    /* renamed from: c, reason: collision with root package name */
    public final d f1196c;

    /* renamed from: d, reason: collision with root package name */
    public final d f1197d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1198e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1199f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final e f1200g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f1201i;

    public c(String str, d dVar, d dVar2, d dVar3, String str2, String str3, @NotNull e destination, String str4, boolean z10) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.f1194a = str;
        this.f1195b = dVar;
        this.f1196c = dVar2;
        this.f1197d = dVar3;
        this.f1198e = str2;
        this.f1199f = str3;
        this.f1200g = destination;
        this.h = str4;
        this.f1201i = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f1194a, cVar.f1194a) && Intrinsics.a(this.f1195b, cVar.f1195b) && Intrinsics.a(this.f1196c, cVar.f1196c) && Intrinsics.a(this.f1197d, cVar.f1197d) && Intrinsics.a(this.f1198e, cVar.f1198e) && Intrinsics.a(this.f1199f, cVar.f1199f) && this.f1200g == cVar.f1200g && Intrinsics.a(this.h, cVar.h) && this.f1201i == cVar.f1201i) {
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
        String str = this.f1194a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        d dVar = this.f1195b;
        if (dVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = dVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        d dVar2 = this.f1196c;
        if (dVar2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = dVar2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        d dVar3 = this.f1197d;
        if (dVar3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = dVar3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.f1198e;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.f1199f;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int hashCode7 = (this.f1200g.hashCode() + ((i15 + hashCode6) * 31)) * 31;
        String str4 = this.h;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return Boolean.hashCode(this.f1201i) + ((hashCode7 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LiveStationChild(promotionText=");
        sb2.append(this.f1194a);
        sb2.append(", promotionalImage=");
        sb2.append(this.f1195b);
        sb2.append(", brandLogo=");
        sb2.append(this.f1196c);
        sb2.append(", icon=");
        sb2.append(this.f1197d);
        sb2.append(", gaCategory=");
        sb2.append(this.f1198e);
        sb2.append(", gaLabel=");
        sb2.append(this.f1199f);
        sb2.append(", destination=");
        sb2.append(this.f1200g);
        sb2.append(", link=");
        sb2.append(this.h);
        sb2.append(", isDisplay=");
        return f.m(sb2, this.f1201i, ")");
    }
}
