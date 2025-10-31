package com.fastretailing.data.product.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductFlags.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductFlags {

    @b("priceFlags")
    @NotNull
    private final List<FlagContents> priceFlags;

    @b("productFlags")
    @NotNull
    private final List<FlagContents> productFlags;

    /* compiled from: ProductFlags.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class EffectiveTime {

        @b("end")
        private final Long end;

        @b("start")
        private final Long start;

        public EffectiveTime(Long l10, Long l11) {
            this.start = l10;
            this.end = l11;
        }

        public static /* synthetic */ EffectiveTime copy$default(EffectiveTime effectiveTime, Long l10, Long l11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                l10 = effectiveTime.start;
            }
            if ((i10 & 2) != 0) {
                l11 = effectiveTime.end;
            }
            return effectiveTime.copy(l10, l11);
        }

        public final Long component1() {
            return this.start;
        }

        public final Long component2() {
            return this.end;
        }

        @NotNull
        public final EffectiveTime copy(Long l10, Long l11) {
            return new EffectiveTime(l10, l11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EffectiveTime)) {
                return false;
            }
            EffectiveTime effectiveTime = (EffectiveTime) obj;
            if (Intrinsics.a(this.start, effectiveTime.start) && Intrinsics.a(this.end, effectiveTime.end)) {
                return true;
            }
            return false;
        }

        public final Long getEnd() {
            return this.end;
        }

        public final Long getStart() {
            return this.start;
        }

        public int hashCode() {
            int hashCode;
            Long l10 = this.start;
            int i10 = 0;
            if (l10 == null) {
                hashCode = 0;
            } else {
                hashCode = l10.hashCode();
            }
            int i11 = hashCode * 31;
            Long l11 = this.end;
            if (l11 != null) {
                i10 = l11.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public String toString() {
            return "EffectiveTime(start=" + this.start + ", end=" + this.end + ')';
        }
    }

    /* compiled from: ProductFlags.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class FlagContents {

        @b("code")
        @NotNull
        private final String code;

        @b("detail")
        private final String detail;

        @b("effectiveTime")
        private final EffectiveTime effectiveTime;

        @b("flagColor")
        private final String flagColor;

        /* renamed from: id, reason: collision with root package name */
        @b("id")
        private final int f8014id;

        @b("name")
        @NotNull
        private final String name;

        @b("nameWording")
        private final NameWording nameWording;

        @b("type")
        private final String type;

        public FlagContents(@NotNull String code, int i10, @NotNull String name, String str, EffectiveTime effectiveTime, String str2, String str3, NameWording nameWording) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(name, "name");
            this.code = code;
            this.f8014id = i10;
            this.name = name;
            this.type = str;
            this.effectiveTime = effectiveTime;
            this.detail = str2;
            this.flagColor = str3;
            this.nameWording = nameWording;
        }

        public static /* synthetic */ FlagContents copy$default(FlagContents flagContents, String str, int i10, String str2, String str3, EffectiveTime effectiveTime, String str4, String str5, NameWording nameWording, int i11, Object obj) {
            String str6;
            int i12;
            String str7;
            String str8;
            EffectiveTime effectiveTime2;
            String str9;
            String str10;
            NameWording nameWording2;
            if ((i11 & 1) != 0) {
                str6 = flagContents.code;
            } else {
                str6 = str;
            }
            if ((i11 & 2) != 0) {
                i12 = flagContents.f8014id;
            } else {
                i12 = i10;
            }
            if ((i11 & 4) != 0) {
                str7 = flagContents.name;
            } else {
                str7 = str2;
            }
            if ((i11 & 8) != 0) {
                str8 = flagContents.type;
            } else {
                str8 = str3;
            }
            if ((i11 & 16) != 0) {
                effectiveTime2 = flagContents.effectiveTime;
            } else {
                effectiveTime2 = effectiveTime;
            }
            if ((i11 & 32) != 0) {
                str9 = flagContents.detail;
            } else {
                str9 = str4;
            }
            if ((i11 & 64) != 0) {
                str10 = flagContents.flagColor;
            } else {
                str10 = str5;
            }
            if ((i11 & 128) != 0) {
                nameWording2 = flagContents.nameWording;
            } else {
                nameWording2 = nameWording;
            }
            return flagContents.copy(str6, i12, str7, str8, effectiveTime2, str9, str10, nameWording2);
        }

        @NotNull
        public final String component1() {
            return this.code;
        }

        public final int component2() {
            return this.f8014id;
        }

        @NotNull
        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.type;
        }

        public final EffectiveTime component5() {
            return this.effectiveTime;
        }

        public final String component6() {
            return this.detail;
        }

        public final String component7() {
            return this.flagColor;
        }

        public final NameWording component8() {
            return this.nameWording;
        }

        @NotNull
        public final FlagContents copy(@NotNull String code, int i10, @NotNull String name, String str, EffectiveTime effectiveTime, String str2, String str3, NameWording nameWording) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(name, "name");
            return new FlagContents(code, i10, name, str, effectiveTime, str2, str3, nameWording);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlagContents)) {
                return false;
            }
            FlagContents flagContents = (FlagContents) obj;
            if (Intrinsics.a(this.code, flagContents.code) && this.f8014id == flagContents.f8014id && Intrinsics.a(this.name, flagContents.name) && Intrinsics.a(this.type, flagContents.type) && Intrinsics.a(this.effectiveTime, flagContents.effectiveTime) && Intrinsics.a(this.detail, flagContents.detail) && Intrinsics.a(this.flagColor, flagContents.flagColor) && Intrinsics.a(this.nameWording, flagContents.nameWording)) {
                return true;
            }
            return false;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final EffectiveTime getEffectiveTime() {
            return this.effectiveTime;
        }

        public final String getFlagColor() {
            return this.flagColor;
        }

        public final int getId() {
            return this.f8014id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final NameWording getNameWording() {
            return this.nameWording;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int d5 = a.d(this.name, x.c(this.f8014id, this.code.hashCode() * 31, 31), 31);
            String str = this.type;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (d5 + hashCode) * 31;
            EffectiveTime effectiveTime = this.effectiveTime;
            if (effectiveTime == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = effectiveTime.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str2 = this.detail;
            if (str2 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str2.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str3 = this.flagColor;
            if (str3 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str3.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            NameWording nameWording = this.nameWording;
            if (nameWording != null) {
                i10 = nameWording.hashCode();
            }
            return i14 + i10;
        }

        @NotNull
        public String toString() {
            return "FlagContents(code=" + this.code + ", id=" + this.f8014id + ", name=" + this.name + ", type=" + this.type + ", effectiveTime=" + this.effectiveTime + ", detail=" + this.detail + ", flagColor=" + this.flagColor + ", nameWording=" + this.nameWording + ')';
        }
    }

    /* compiled from: ProductFlags.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class NameWording {

        @b("flagWithTime")
        private final String flagWithTime;

        @b("substitutions")
        private final Substitutions substitutions;

        public NameWording(String str, Substitutions substitutions) {
            this.flagWithTime = str;
            this.substitutions = substitutions;
        }

        public static /* synthetic */ NameWording copy$default(NameWording nameWording, String str, Substitutions substitutions, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = nameWording.flagWithTime;
            }
            if ((i10 & 2) != 0) {
                substitutions = nameWording.substitutions;
            }
            return nameWording.copy(str, substitutions);
        }

        public final String component1() {
            return this.flagWithTime;
        }

        public final Substitutions component2() {
            return this.substitutions;
        }

        @NotNull
        public final NameWording copy(String str, Substitutions substitutions) {
            return new NameWording(str, substitutions);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NameWording)) {
                return false;
            }
            NameWording nameWording = (NameWording) obj;
            if (Intrinsics.a(this.flagWithTime, nameWording.flagWithTime) && Intrinsics.a(this.substitutions, nameWording.substitutions)) {
                return true;
            }
            return false;
        }

        public final String getFlagWithTime() {
            return this.flagWithTime;
        }

        public final Substitutions getSubstitutions() {
            return this.substitutions;
        }

        public int hashCode() {
            int hashCode;
            String str = this.flagWithTime;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            Substitutions substitutions = this.substitutions;
            if (substitutions != null) {
                i10 = substitutions.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public String toString() {
            return "NameWording(flagWithTime=" + this.flagWithTime + ", substitutions=" + this.substitutions + ')';
        }
    }

    /* compiled from: ProductFlags.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Substitutions {

        @b("date")
        private final String date;

        @b("flagName")
        private final String flagName;

        @b("month")
        private final String month;

        public Substitutions(String str, String str2, String str3) {
            this.date = str;
            this.month = str2;
            this.flagName = str3;
        }

        public static /* synthetic */ Substitutions copy$default(Substitutions substitutions, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = substitutions.date;
            }
            if ((i10 & 2) != 0) {
                str2 = substitutions.month;
            }
            if ((i10 & 4) != 0) {
                str3 = substitutions.flagName;
            }
            return substitutions.copy(str, str2, str3);
        }

        public final String component1() {
            return this.date;
        }

        public final String component2() {
            return this.month;
        }

        public final String component3() {
            return this.flagName;
        }

        @NotNull
        public final Substitutions copy(String str, String str2, String str3) {
            return new Substitutions(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Substitutions)) {
                return false;
            }
            Substitutions substitutions = (Substitutions) obj;
            if (Intrinsics.a(this.date, substitutions.date) && Intrinsics.a(this.month, substitutions.month) && Intrinsics.a(this.flagName, substitutions.flagName)) {
                return true;
            }
            return false;
        }

        public final String getDate() {
            return this.date;
        }

        public final String getFlagName() {
            return this.flagName;
        }

        public final String getMonth() {
            return this.month;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            String str = this.date;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.month;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.flagName;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Substitutions(date=");
            sb2.append(this.date);
            sb2.append(", month=");
            sb2.append(this.month);
            sb2.append(", flagName=");
            return androidx.activity.b.h(sb2, this.flagName, ')');
        }
    }

    public ProductFlags(@NotNull List<FlagContents> productFlags, @NotNull List<FlagContents> priceFlags) {
        Intrinsics.checkNotNullParameter(productFlags, "productFlags");
        Intrinsics.checkNotNullParameter(priceFlags, "priceFlags");
        this.productFlags = productFlags;
        this.priceFlags = priceFlags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductFlags copy$default(ProductFlags productFlags, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productFlags.productFlags;
        }
        if ((i10 & 2) != 0) {
            list2 = productFlags.priceFlags;
        }
        return productFlags.copy(list, list2);
    }

    @NotNull
    public final List<FlagContents> component1() {
        return this.productFlags;
    }

    @NotNull
    public final List<FlagContents> component2() {
        return this.priceFlags;
    }

    @NotNull
    public final ProductFlags copy(@NotNull List<FlagContents> productFlags, @NotNull List<FlagContents> priceFlags) {
        Intrinsics.checkNotNullParameter(productFlags, "productFlags");
        Intrinsics.checkNotNullParameter(priceFlags, "priceFlags");
        return new ProductFlags(productFlags, priceFlags);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductFlags)) {
            return false;
        }
        ProductFlags productFlags = (ProductFlags) obj;
        if (Intrinsics.a(this.productFlags, productFlags.productFlags) && Intrinsics.a(this.priceFlags, productFlags.priceFlags)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<FlagContents> getPriceFlags() {
        return this.priceFlags;
    }

    @NotNull
    public final List<FlagContents> getProductFlags() {
        return this.productFlags;
    }

    public int hashCode() {
        return this.priceFlags.hashCode() + (this.productFlags.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductFlags(productFlags=");
        sb2.append(this.productFlags);
        sb2.append(", priceFlags=");
        return x.j(sb2, this.priceFlags, ')');
    }
}
