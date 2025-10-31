package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionRating.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionRating {

    @b("average")
    private final Float average;

    @b("count")
    private final Integer count;

    @b("fit")
    private final Integer fit;

    @b("rateCount")
    private final CollectionRateCount rateCount;

    public CollectionRating(Float f10, Integer num, Integer num2, CollectionRateCount collectionRateCount) {
        this.average = f10;
        this.count = num;
        this.fit = num2;
        this.rateCount = collectionRateCount;
    }

    public static /* synthetic */ CollectionRating copy$default(CollectionRating collectionRating, Float f10, Integer num, Integer num2, CollectionRateCount collectionRateCount, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = collectionRating.average;
        }
        if ((i10 & 2) != 0) {
            num = collectionRating.count;
        }
        if ((i10 & 4) != 0) {
            num2 = collectionRating.fit;
        }
        if ((i10 & 8) != 0) {
            collectionRateCount = collectionRating.rateCount;
        }
        return collectionRating.copy(f10, num, num2, collectionRateCount);
    }

    public final Float component1() {
        return this.average;
    }

    public final Integer component2() {
        return this.count;
    }

    public final Integer component3() {
        return this.fit;
    }

    public final CollectionRateCount component4() {
        return this.rateCount;
    }

    @NotNull
    public final CollectionRating copy(Float f10, Integer num, Integer num2, CollectionRateCount collectionRateCount) {
        return new CollectionRating(f10, num, num2, collectionRateCount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionRating)) {
            return false;
        }
        CollectionRating collectionRating = (CollectionRating) obj;
        if (Intrinsics.a(this.average, collectionRating.average) && Intrinsics.a(this.count, collectionRating.count) && Intrinsics.a(this.fit, collectionRating.fit) && Intrinsics.a(this.rateCount, collectionRating.rateCount)) {
            return true;
        }
        return false;
    }

    public final Float getAverage() {
        return this.average;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Integer getFit() {
        return this.fit;
    }

    public final CollectionRateCount getRateCount() {
        return this.rateCount;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Float f10 = this.average;
        int i10 = 0;
        if (f10 == null) {
            hashCode = 0;
        } else {
            hashCode = f10.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.count;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num2 = this.fit;
        if (num2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        CollectionRateCount collectionRateCount = this.rateCount;
        if (collectionRateCount != null) {
            i10 = collectionRateCount.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "CollectionRating(average=" + this.average + ", count=" + this.count + ", fit=" + this.fit + ", rateCount=" + this.rateCount + ')';
    }
}
