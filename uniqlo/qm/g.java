package qm;

import com.fastretailing.data.search.entity.BusinessStatus;
import gk.b0;
import gk.l;
import gk.q;
import gk.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListItem.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f28567a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f28568b;

    /* renamed from: c, reason: collision with root package name */
    public final List<q> f28569c;

    /* renamed from: d, reason: collision with root package name */
    public final String f28570d;

    /* renamed from: e, reason: collision with root package name */
    public final String f28571e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f28572f;

    /* renamed from: g, reason: collision with root package name */
    public final x f28573g;
    public final Boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f28574i;

    /* renamed from: j, reason: collision with root package name */
    public final Boolean f28575j;

    /* renamed from: k, reason: collision with root package name */
    public final String f28576k;

    /* renamed from: l, reason: collision with root package name */
    public final BusinessStatus f28577l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final l f28578m;

    /* JADX WARN: Multi-variable type inference failed */
    public g(String str, b0 b0Var, List<? extends q> list, String str2, String str3, Integer num, x xVar, Boolean bool, boolean z10, Boolean bool2, String str4, BusinessStatus businessStatus, @NotNull l displayedStoreType) {
        Intrinsics.checkNotNullParameter(displayedStoreType, "displayedStoreType");
        this.f28567a = str;
        this.f28568b = b0Var;
        this.f28569c = list;
        this.f28570d = str2;
        this.f28571e = str3;
        this.f28572f = num;
        this.f28573g = xVar;
        this.h = bool;
        this.f28574i = z10;
        this.f28575j = bool2;
        this.f28576k = str4;
        this.f28577l = businessStatus;
        this.f28578m = displayedStoreType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f28567a, gVar.f28567a) && this.f28568b == gVar.f28568b && Intrinsics.a(this.f28569c, gVar.f28569c) && Intrinsics.a(this.f28570d, gVar.f28570d) && Intrinsics.a(this.f28571e, gVar.f28571e) && Intrinsics.a(this.f28572f, gVar.f28572f) && this.f28573g == gVar.f28573g && Intrinsics.a(this.h, gVar.h) && this.f28574i == gVar.f28574i && Intrinsics.a(this.f28575j, gVar.f28575j) && Intrinsics.a(this.f28576k, gVar.f28576k) && this.f28577l == gVar.f28577l && this.f28578m == gVar.f28578m) {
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
        String str = this.f28567a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        b0 b0Var = this.f28568b;
        if (b0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = b0Var.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<q> list = this.f28569c;
        if (list == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str2 = this.f28570d;
        if (str2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str3 = this.f28571e;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num = this.f28572f;
        if (num == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        x xVar = this.f28573g;
        if (xVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = xVar.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Boolean bool = this.h;
        if (bool == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool.hashCode();
        }
        int d5 = a0.f.d(this.f28574i, (i17 + hashCode8) * 31, 31);
        Boolean bool2 = this.f28575j;
        if (bool2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool2.hashCode();
        }
        int i18 = (d5 + hashCode9) * 31;
        String str4 = this.f28576k;
        if (str4 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str4.hashCode();
        }
        int i19 = (i18 + hashCode10) * 31;
        BusinessStatus businessStatus = this.f28577l;
        if (businessStatus != null) {
            i10 = businessStatus.hashCode();
        }
        return this.f28578m.hashCode() + ((i19 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "StoreListItem(storeName=" + this.f28567a + ", storeTypeCode=" + this.f28568b + ", genders=" + this.f28569c + ", businessHour=" + this.f28570d + ", distance=" + this.f28571e + ", distanceUnit=" + this.f28572f + ", stockStatus=" + this.f28573g + ", orderAndPickFlag=" + this.h + ", showDistance=" + this.f28574i + ", storeInvPurchaseAvailable=" + this.f28575j + ", g1ImsStoreId6=" + this.f28576k + ", businessStatus=" + this.f28577l + ", displayedStoreType=" + this.f28578m + ")";
    }

    public /* synthetic */ g(String str, b0 b0Var, List list, String str2, String str3, Integer num, x xVar, Boolean bool, boolean z10, Boolean bool2, String str4, BusinessStatus businessStatus) {
        this(str, b0Var, list, str2, str3, num, xVar, bool, z10, bool2, str4, businessStatus, l.UNKNOWN);
    }
}
