package jm;

import a0.f;
import a2.p;
import com.fastretailing.data.search.entity.BusinessStatus;
import gk.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchRecommendedStoreBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f20420a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f20421b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f20422c;

    /* renamed from: d, reason: collision with root package name */
    public final uk.c f20423d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final l f20424e;

    /* renamed from: f, reason: collision with root package name */
    public final String f20425f;

    /* renamed from: g, reason: collision with root package name */
    public final String f20426g;

    @NotNull
    public final BusinessStatus h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f20427i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f20428j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f20429k;

    public a(@NotNull String storeId, @NotNull String storeName, @NotNull String g1ImsStoreId6, uk.c cVar, @NotNull l displayedStoreType, String str, String str2, @NotNull BusinessStatus businessStatus, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        Intrinsics.checkNotNullParameter(displayedStoreType, "displayedStoreType");
        Intrinsics.checkNotNullParameter(businessStatus, "businessStatus");
        this.f20420a = storeId;
        this.f20421b = storeName;
        this.f20422c = g1ImsStoreId6;
        this.f20423d = cVar;
        this.f20424e = displayedStoreType;
        this.f20425f = str;
        this.f20426g = str2;
        this.h = businessStatus;
        this.f20427i = z10;
        this.f20428j = z11;
        StringBuilder sb2 = new StringBuilder();
        if (o0.f(str)) {
            p.q(sb2, "(", str, ") ");
        }
        if (o0.f(str2)) {
            p.q(sb2, "(", str2, ")");
        }
        sb2.append(r.T(r.U(storeName).toString()).toString());
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        this.f20429k = sb3;
    }

    public static a a(a aVar, uk.c cVar, boolean z10, int i10) {
        String storeId;
        String storeName;
        String g1ImsStoreId6;
        uk.c cVar2;
        l displayedStoreType;
        String str;
        String str2;
        boolean z11;
        boolean z12;
        BusinessStatus businessStatus = null;
        if ((i10 & 1) != 0) {
            storeId = aVar.f20420a;
        } else {
            storeId = null;
        }
        if ((i10 & 2) != 0) {
            storeName = aVar.f20421b;
        } else {
            storeName = null;
        }
        if ((i10 & 4) != 0) {
            g1ImsStoreId6 = aVar.f20422c;
        } else {
            g1ImsStoreId6 = null;
        }
        if ((i10 & 8) != 0) {
            cVar2 = aVar.f20423d;
        } else {
            cVar2 = cVar;
        }
        if ((i10 & 16) != 0) {
            displayedStoreType = aVar.f20424e;
        } else {
            displayedStoreType = null;
        }
        if ((i10 & 32) != 0) {
            str = aVar.f20425f;
        } else {
            str = null;
        }
        if ((i10 & 64) != 0) {
            str2 = aVar.f20426g;
        } else {
            str2 = null;
        }
        if ((i10 & 128) != 0) {
            businessStatus = aVar.h;
        }
        BusinessStatus businessStatus2 = businessStatus;
        if ((i10 & 256) != 0) {
            z11 = aVar.f20427i;
        } else {
            z11 = z10;
        }
        if ((i10 & 512) != 0) {
            z12 = aVar.f20428j;
        } else {
            z12 = false;
        }
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        Intrinsics.checkNotNullParameter(displayedStoreType, "displayedStoreType");
        Intrinsics.checkNotNullParameter(businessStatus2, "businessStatus");
        return new a(storeId, storeName, g1ImsStoreId6, cVar2, displayedStoreType, str, str2, businessStatus2, z11, z12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f20420a, aVar.f20420a) && Intrinsics.a(this.f20421b, aVar.f20421b) && Intrinsics.a(this.f20422c, aVar.f20422c) && Intrinsics.a(this.f20423d, aVar.f20423d) && this.f20424e == aVar.f20424e && Intrinsics.a(this.f20425f, aVar.f20425f) && Intrinsics.a(this.f20426g, aVar.f20426g) && this.h == aVar.h && this.f20427i == aVar.f20427i && this.f20428j == aVar.f20428j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int d5 = a0.a.d(this.f20422c, a0.a.d(this.f20421b, this.f20420a.hashCode() * 31, 31), 31);
        int i10 = 0;
        uk.c cVar = this.f20423d;
        if (cVar == null) {
            hashCode = 0;
        } else {
            hashCode = cVar.hashCode();
        }
        int hashCode3 = (this.f20424e.hashCode() + ((d5 + hashCode) * 31)) * 31;
        String str = this.f20425f;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i11 = (hashCode3 + hashCode2) * 31;
        String str2 = this.f20426g;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return Boolean.hashCode(this.f20428j) + f.d(this.f20427i, (this.h.hashCode() + ((i11 + i10) * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SearchRecommendedStoreBusinessModel(storeId=");
        sb2.append(this.f20420a);
        sb2.append(", storeName=");
        sb2.append(this.f20421b);
        sb2.append(", g1ImsStoreId6=");
        sb2.append(this.f20422c);
        sb2.append(", stockStatus=");
        sb2.append(this.f20423d);
        sb2.append(", displayedStoreType=");
        sb2.append(this.f20424e);
        sb2.append(", businessStatusComment=");
        sb2.append(this.f20425f);
        sb2.append(", irregularOpenTimeComment=");
        sb2.append(this.f20426g);
        sb2.append(", businessStatus=");
        sb2.append(this.h);
        sb2.append(", orderAndPickFlag=");
        sb2.append(this.f20427i);
        sb2.append(", isAlsoRecommendedStore=");
        return f.m(sb2, this.f20428j, ")");
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, BusinessStatus businessStatus, boolean z10, boolean z11, int i10) {
        this(str, str2, str3, null, (i10 & 16) != 0 ? l.UNKNOWN : null, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? BusinessStatus.UNDEFINED : businessStatus, (i10 & 256) != 0 ? false : z10, (i10 & 512) != 0 ? false : z11);
    }
}
