package com.fastretailing.data.coupon.entity;

import a0.a;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponItemSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponItemSpa {

    @b("activeTime")
    private final Long activeTime;

    @b("amount")
    private final Float amount;

    @b("availableShop")
    private final String availableShop;

    @b("currency")
    private final Currency currency;

    @b("description")
    private final String description;

    @b("endTime")
    private final Long endTime;

    @b("environments")
    private final List<CouponEnvironment> environments;

    @b("free")
    private final Integer free;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    @NotNull
    private final String f7985id;

    @b("imageUrl")
    private final String imageUrl;

    @b("isValid")
    private final Integer isValid;

    @b("memberCouponId")
    private final String memberCouponId;

    @b("name")
    private final String name;

    @b("notes")
    private final String notes;

    @b("redeemedFlag")
    private final Boolean redeemedFlag;

    @b("startTime")
    private final Long startTime;

    @b("type")
    private final Integer type;

    @b("usedDate")
    private final Long usedDate;

    /* compiled from: CouponItemSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Currency {

        @NotNull
        private final String code;

        @NotNull
        private final String symbol;

        public Currency(@NotNull String code, @NotNull String symbol) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            this.code = code;
            this.symbol = symbol;
        }

        public static /* synthetic */ Currency copy$default(Currency currency, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = currency.code;
            }
            if ((i10 & 2) != 0) {
                str2 = currency.symbol;
            }
            return currency.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.code;
        }

        @NotNull
        public final String component2() {
            return this.symbol;
        }

        @NotNull
        public final Currency copy(@NotNull String code, @NotNull String symbol) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            return new Currency(code, symbol);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Currency)) {
                return false;
            }
            Currency currency = (Currency) obj;
            if (Intrinsics.a(this.code, currency.code) && Intrinsics.a(this.symbol, currency.symbol)) {
                return true;
            }
            return false;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getSymbol() {
            return this.symbol;
        }

        public int hashCode() {
            return this.symbol.hashCode() + (this.code.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Currency(code=");
            sb2.append(this.code);
            sb2.append(", symbol=");
            return androidx.activity.b.h(sb2, this.symbol, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CouponItemSpa(Boolean bool, Float f10, String str, String str2, String str3, Currency currency, Long l10, List<? extends CouponEnvironment> list, Integer num, @NotNull String id2, String str4, Integer num2, String str5, Long l11, Integer num3, Long l12, Long l13, String str6) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.redeemedFlag = bool;
        this.amount = f10;
        this.description = str;
        this.availableShop = str2;
        this.notes = str3;
        this.currency = currency;
        this.endTime = l10;
        this.environments = list;
        this.free = num;
        this.f7985id = id2;
        this.imageUrl = str4;
        this.isValid = num2;
        this.name = str5;
        this.startTime = l11;
        this.type = num3;
        this.activeTime = l12;
        this.usedDate = l13;
        this.memberCouponId = str6;
    }

    public final Boolean component1() {
        return this.redeemedFlag;
    }

    @NotNull
    public final String component10() {
        return this.f7985id;
    }

    public final String component11() {
        return this.imageUrl;
    }

    public final Integer component12() {
        return this.isValid;
    }

    public final String component13() {
        return this.name;
    }

    public final Long component14() {
        return this.startTime;
    }

    public final Integer component15() {
        return this.type;
    }

    public final Long component16() {
        return this.activeTime;
    }

    public final Long component17() {
        return this.usedDate;
    }

    public final String component18() {
        return this.memberCouponId;
    }

    public final Float component2() {
        return this.amount;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.availableShop;
    }

    public final String component5() {
        return this.notes;
    }

    public final Currency component6() {
        return this.currency;
    }

    public final Long component7() {
        return this.endTime;
    }

    public final List<CouponEnvironment> component8() {
        return this.environments;
    }

    public final Integer component9() {
        return this.free;
    }

    @NotNull
    public final CouponItemSpa copy(Boolean bool, Float f10, String str, String str2, String str3, Currency currency, Long l10, List<? extends CouponEnvironment> list, Integer num, @NotNull String id2, String str4, Integer num2, String str5, Long l11, Integer num3, Long l12, Long l13, String str6) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new CouponItemSpa(bool, f10, str, str2, str3, currency, l10, list, num, id2, str4, num2, str5, l11, num3, l12, l13, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponItemSpa)) {
            return false;
        }
        CouponItemSpa couponItemSpa = (CouponItemSpa) obj;
        if (Intrinsics.a(this.redeemedFlag, couponItemSpa.redeemedFlag) && Intrinsics.a(this.amount, couponItemSpa.amount) && Intrinsics.a(this.description, couponItemSpa.description) && Intrinsics.a(this.availableShop, couponItemSpa.availableShop) && Intrinsics.a(this.notes, couponItemSpa.notes) && Intrinsics.a(this.currency, couponItemSpa.currency) && Intrinsics.a(this.endTime, couponItemSpa.endTime) && Intrinsics.a(this.environments, couponItemSpa.environments) && Intrinsics.a(this.free, couponItemSpa.free) && Intrinsics.a(this.f7985id, couponItemSpa.f7985id) && Intrinsics.a(this.imageUrl, couponItemSpa.imageUrl) && Intrinsics.a(this.isValid, couponItemSpa.isValid) && Intrinsics.a(this.name, couponItemSpa.name) && Intrinsics.a(this.startTime, couponItemSpa.startTime) && Intrinsics.a(this.type, couponItemSpa.type) && Intrinsics.a(this.activeTime, couponItemSpa.activeTime) && Intrinsics.a(this.usedDate, couponItemSpa.usedDate) && Intrinsics.a(this.memberCouponId, couponItemSpa.memberCouponId)) {
            return true;
        }
        return false;
    }

    public final Long getActiveTime() {
        return this.activeTime;
    }

    public final Float getAmount() {
        return this.amount;
    }

    public final String getAvailableShop() {
        return this.availableShop;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final List<CouponEnvironment> getEnvironments() {
        return this.environments;
    }

    public final Integer getFree() {
        return this.free;
    }

    @NotNull
    public final String getId() {
        return this.f7985id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getMemberCouponId() {
        return this.memberCouponId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final Boolean getRedeemedFlag() {
        return this.redeemedFlag;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Long getUsedDate() {
        return this.usedDate;
    }

    public int hashCode() {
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
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        Boolean bool = this.redeemedFlag;
        int i10 = 0;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i11 = hashCode * 31;
        Float f10 = this.amount;
        if (f10 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = f10.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str = this.description;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str2 = this.availableShop;
        if (str2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str3 = this.notes;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Currency currency = this.currency;
        if (currency == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = currency.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Long l10 = this.endTime;
        if (l10 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = l10.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        List<CouponEnvironment> list = this.environments;
        if (list == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = list.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Integer num = this.free;
        if (num == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num.hashCode();
        }
        int d5 = a.d(this.f7985id, (i18 + hashCode9) * 31, 31);
        String str4 = this.imageUrl;
        if (str4 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str4.hashCode();
        }
        int i19 = (d5 + hashCode10) * 31;
        Integer num2 = this.isValid;
        if (num2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num2.hashCode();
        }
        int i20 = (i19 + hashCode11) * 31;
        String str5 = this.name;
        if (str5 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str5.hashCode();
        }
        int i21 = (i20 + hashCode12) * 31;
        Long l11 = this.startTime;
        if (l11 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = l11.hashCode();
        }
        int i22 = (i21 + hashCode13) * 31;
        Integer num3 = this.type;
        if (num3 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = num3.hashCode();
        }
        int i23 = (i22 + hashCode14) * 31;
        Long l12 = this.activeTime;
        if (l12 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = l12.hashCode();
        }
        int i24 = (i23 + hashCode15) * 31;
        Long l13 = this.usedDate;
        if (l13 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = l13.hashCode();
        }
        int i25 = (i24 + hashCode16) * 31;
        String str6 = this.memberCouponId;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i25 + i10;
    }

    public final Integer isValid() {
        return this.isValid;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CouponItemSpa(redeemedFlag=");
        sb2.append(this.redeemedFlag);
        sb2.append(", amount=");
        sb2.append(this.amount);
        sb2.append(", description=");
        sb2.append(this.description);
        sb2.append(", availableShop=");
        sb2.append(this.availableShop);
        sb2.append(", notes=");
        sb2.append(this.notes);
        sb2.append(", currency=");
        sb2.append(this.currency);
        sb2.append(", endTime=");
        sb2.append(this.endTime);
        sb2.append(", environments=");
        sb2.append(this.environments);
        sb2.append(", free=");
        sb2.append(this.free);
        sb2.append(", id=");
        sb2.append(this.f7985id);
        sb2.append(", imageUrl=");
        sb2.append(this.imageUrl);
        sb2.append(", isValid=");
        sb2.append(this.isValid);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", startTime=");
        sb2.append(this.startTime);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", activeTime=");
        sb2.append(this.activeTime);
        sb2.append(", usedDate=");
        sb2.append(this.usedDate);
        sb2.append(", memberCouponId=");
        return androidx.activity.b.h(sb2, this.memberCouponId, ')');
    }

    public /* synthetic */ CouponItemSpa(Boolean bool, Float f10, String str, String str2, String str3, Currency currency, Long l10, List list, Integer num, String str4, String str5, Integer num2, String str6, Long l11, Integer num3, Long l12, Long l13, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, f10, str, str2, str3, currency, l10, list, num, (i10 & 512) != 0 ? "" : str4, str5, num2, str6, l11, num3, l12, l13, str7);
    }
}
