package com.fastretailing.data.product.entity.local;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductColorCache.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class ProductColorCache {
    transient BoxStore __boxStore;
    private String code;
    private String displayCode;
    private String filterCode;
    private Boolean hidden;

    /* renamed from: id, reason: collision with root package name */
    private long f8057id;
    private Boolean isFavorite;
    private Boolean isSynced;
    private String name;
    public ToOne<ProductCache> product;
    private Integer sortIndex;
    private Integer unsyncedCount;

    public ProductColorCache() {
        this(0L, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public final String a() {
        return this.code;
    }

    public final String b() {
        return this.displayCode;
    }

    public final String c() {
        return this.filterCode;
    }

    public final Boolean d() {
        return this.hidden;
    }

    public final long e() {
        return this.f8057id;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ProductColorCache) && Intrinsics.a(((ProductColorCache) obj).code, this.code)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.name;
    }

    public final Integer g() {
        return this.sortIndex;
    }

    public final Integer h() {
        return this.unsyncedCount;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int hashCode = Long.hashCode(this.f8057id) * 31;
        String str = this.code;
        int i18 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i19 = (hashCode + i10) * 31;
        String str2 = this.displayCode;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i20 = (i19 + i11) * 31;
        String str3 = this.name;
        if (str3 != null) {
            i12 = str3.hashCode();
        } else {
            i12 = 0;
        }
        int i21 = (i20 + i12) * 31;
        Boolean bool = this.hidden;
        if (bool != null) {
            i13 = bool.hashCode();
        } else {
            i13 = 0;
        }
        int i22 = (i21 + i13) * 31;
        Boolean bool2 = this.isFavorite;
        if (bool2 != null) {
            i14 = bool2.hashCode();
        } else {
            i14 = 0;
        }
        int i23 = (i22 + i14) * 31;
        Boolean bool3 = this.isSynced;
        if (bool3 != null) {
            i15 = bool3.hashCode();
        } else {
            i15 = 0;
        }
        int i24 = (i23 + i15) * 31;
        Integer num = this.unsyncedCount;
        if (num != null) {
            i16 = num.intValue();
        } else {
            i16 = 0;
        }
        int i25 = (i24 + i16) * 31;
        Integer num2 = this.sortIndex;
        if (num2 != null) {
            i17 = num2.intValue();
        } else {
            i17 = 0;
        }
        int i26 = (i25 + i17) * 31;
        ToOne<ProductCache> toOne = this.product;
        if (toOne != null) {
            i18 = toOne.hashCode();
        }
        return i26 + i18;
    }

    public final Boolean i() {
        return this.isFavorite;
    }

    public final Boolean j() {
        return this.isSynced;
    }

    public final void k() {
        int i10;
        Integer num = this.unsyncedCount;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        if (i10 > -1) {
            this.unsyncedCount = Integer.valueOf(i10 - 1);
        }
    }

    public final void l() {
        int i10;
        Integer num = this.unsyncedCount;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        if (i10 < 1) {
            this.unsyncedCount = Integer.valueOf(i10 + 1);
        }
    }

    public final void m(Boolean bool) {
        this.isFavorite = bool;
    }

    public final void n(long j10) {
        this.f8057id = j10;
    }

    public final void o(Integer num) {
        this.sortIndex = num;
    }

    public final void p(Boolean bool) {
        this.isSynced = bool;
    }

    public final void q(Integer num) {
        this.unsyncedCount = num;
    }

    @NotNull
    public final String toString() {
        return "code = " + this.code + ", isFavorite = " + this.isFavorite + ", isSynced = " + this.isSynced + ", sortIndex = " + this.sortIndex + ", unsyncedCount = " + this.unsyncedCount;
    }

    public ProductColorCache(long j10, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, ToOne<ProductCache> toOne) {
        this.f8057id = j10;
        this.code = str;
        this.displayCode = str2;
        this.filterCode = str3;
        this.name = str4;
        this.hidden = bool;
        this.isFavorite = bool2;
        this.isSynced = bool3;
        this.unsyncedCount = num;
        this.sortIndex = num2;
        this.product = toOne;
        this.product = new ToOne<>(this, i.f8119q);
    }

    public /* synthetic */ ProductColorCache(long j10, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, ToOne toOne, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : bool2, (i10 & 128) != 0 ? Boolean.TRUE : bool3, (i10 & 256) != 0 ? null : num, (i10 & 512) != 0 ? null : num2, (i10 & 1024) == 0 ? toOne : null);
    }
}
