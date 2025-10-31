package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AlterationDetailBasket.kt */
@Metadata
/* loaded from: classes.dex */
public final class AlterationDetailBasket {

    @b("length")
    private final Number length;

    @b("lengthString")
    private final String lengthString;

    @b("plu")
    private final String plu;

    @b("unit")
    private final String unit;

    public AlterationDetailBasket(String str, Number number, String str2, String str3) {
        this.plu = str;
        this.length = number;
        this.lengthString = str2;
        this.unit = str3;
    }

    public static /* synthetic */ AlterationDetailBasket copy$default(AlterationDetailBasket alterationDetailBasket, String str, Number number, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = alterationDetailBasket.plu;
        }
        if ((i10 & 2) != 0) {
            number = alterationDetailBasket.length;
        }
        if ((i10 & 4) != 0) {
            str2 = alterationDetailBasket.lengthString;
        }
        if ((i10 & 8) != 0) {
            str3 = alterationDetailBasket.unit;
        }
        return alterationDetailBasket.copy(str, number, str2, str3);
    }

    public final String component1() {
        return this.plu;
    }

    public final Number component2() {
        return this.length;
    }

    public final String component3() {
        return this.lengthString;
    }

    public final String component4() {
        return this.unit;
    }

    @NotNull
    public final AlterationDetailBasket copy(String str, Number number, String str2, String str3) {
        return new AlterationDetailBasket(str, number, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlterationDetailBasket)) {
            return false;
        }
        AlterationDetailBasket alterationDetailBasket = (AlterationDetailBasket) obj;
        if (Intrinsics.a(this.plu, alterationDetailBasket.plu) && Intrinsics.a(this.length, alterationDetailBasket.length) && Intrinsics.a(this.lengthString, alterationDetailBasket.lengthString) && Intrinsics.a(this.unit, alterationDetailBasket.unit)) {
            return true;
        }
        return false;
    }

    public final Number getLength() {
        return this.length;
    }

    public final String getLengthString() {
        return this.lengthString;
    }

    public final String getPlu() {
        return this.plu;
    }

    public final String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.plu;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Number number = this.length;
        if (number == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = number.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.lengthString;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.unit;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AlterationDetailBasket(plu=");
        sb2.append(this.plu);
        sb2.append(", length=");
        sb2.append(this.length);
        sb2.append(", lengthString=");
        sb2.append(this.lengthString);
        sb2.append(", unit=");
        return androidx.activity.b.h(sb2, this.unit, ')');
    }
}
