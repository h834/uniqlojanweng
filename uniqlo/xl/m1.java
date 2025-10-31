package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInventoryItem.kt */
/* loaded from: classes2.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36002a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36003b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f36004c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f36005d;

    /* renamed from: e, reason: collision with root package name */
    public final String f36006e;

    /* renamed from: f, reason: collision with root package name */
    public final gk.x f36007f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f36008g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final gk.l f36009i;

    public m1(@NotNull String storeId, @NotNull String title, Integer num, Integer num2, String str, gk.x xVar, Boolean bool, String str2, @NotNull gk.l displayedStoreType) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(displayedStoreType, "displayedStoreType");
        this.f36002a = storeId;
        this.f36003b = title;
        this.f36004c = num;
        this.f36005d = num2;
        this.f36006e = str;
        this.f36007f = xVar;
        this.f36008g = bool;
        this.h = str2;
        this.f36009i = displayedStoreType;
    }

    public static m1 a(m1 m1Var, String str, Integer num, Integer num2, gk.x xVar, Boolean bool, int i10) {
        String storeId;
        String title;
        Integer num3;
        Integer num4;
        String str2;
        gk.x xVar2;
        Boolean bool2;
        String str3;
        gk.l lVar = null;
        if ((i10 & 1) != 0) {
            storeId = m1Var.f36002a;
        } else {
            storeId = null;
        }
        if ((i10 & 2) != 0) {
            title = m1Var.f36003b;
        } else {
            title = str;
        }
        if ((i10 & 4) != 0) {
            num3 = m1Var.f36004c;
        } else {
            num3 = num;
        }
        if ((i10 & 8) != 0) {
            num4 = m1Var.f36005d;
        } else {
            num4 = num2;
        }
        if ((i10 & 16) != 0) {
            str2 = m1Var.f36006e;
        } else {
            str2 = null;
        }
        if ((i10 & 32) != 0) {
            xVar2 = m1Var.f36007f;
        } else {
            xVar2 = xVar;
        }
        if ((i10 & 64) != 0) {
            bool2 = m1Var.f36008g;
        } else {
            bool2 = bool;
        }
        if ((i10 & 128) != 0) {
            str3 = m1Var.h;
        } else {
            str3 = null;
        }
        if ((i10 & 256) != 0) {
            lVar = m1Var.f36009i;
        }
        gk.l displayedStoreType = lVar;
        m1Var.getClass();
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(displayedStoreType, "displayedStoreType");
        return new m1(storeId, title, num3, num4, str2, xVar2, bool2, str3, displayedStoreType);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        if (Intrinsics.a(this.f36002a, m1Var.f36002a) && Intrinsics.a(this.f36003b, m1Var.f36003b) && Intrinsics.a(this.f36004c, m1Var.f36004c) && Intrinsics.a(this.f36005d, m1Var.f36005d) && Intrinsics.a(this.f36006e, m1Var.f36006e) && this.f36007f == m1Var.f36007f && Intrinsics.a(this.f36008g, m1Var.f36008g) && Intrinsics.a(this.h, m1Var.h) && this.f36009i == m1Var.f36009i) {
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
        int d5 = a0.a.d(this.f36003b, this.f36002a.hashCode() * 31, 31);
        int i10 = 0;
        Integer num = this.f36004c;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        Integer num2 = this.f36005d;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str = this.f36006e;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        gk.x xVar = this.f36007f;
        if (xVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = xVar.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Boolean bool = this.f36008g;
        if (bool == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str2 = this.h;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return this.f36009i.hashCode() + ((i15 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "StoreInventoryItem(storeId=" + this.f36002a + ", title=" + this.f36003b + ", subTitle=" + this.f36004c + ", icon=" + this.f36005d + ", distanceToStore=" + this.f36006e + ", stockStatus=" + this.f36007f + ", storeInvPurchaseAvailable=" + this.f36008g + ", g1ImsStoreId6=" + this.h + ", displayedStoreType=" + this.f36009i + ")";
    }

    public /* synthetic */ m1(String str, String str2, Integer num, Integer num2, String str3, gk.l lVar, int i10) {
        this(str, str2, num, num2, null, null, null, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? gk.l.UNKNOWN : lVar);
    }
}
