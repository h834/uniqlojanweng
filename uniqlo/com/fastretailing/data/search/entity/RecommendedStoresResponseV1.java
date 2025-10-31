package com.fastretailing.data.search.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendedStoresResponseV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class RecommendedStoresResponseV1 {

    @b("result")
    private final List<SearchRecommendedStore> result;

    @b("status")
    private final String status;

    public RecommendedStoresResponseV1(String str, List<SearchRecommendedStore> list) {
        this.status = str;
        this.result = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendedStoresResponseV1 copy$default(RecommendedStoresResponseV1 recommendedStoresResponseV1, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = recommendedStoresResponseV1.status;
        }
        if ((i10 & 2) != 0) {
            list = recommendedStoresResponseV1.result;
        }
        return recommendedStoresResponseV1.copy(str, list);
    }

    public final String component1() {
        return this.status;
    }

    public final List<SearchRecommendedStore> component2() {
        return this.result;
    }

    @NotNull
    public final RecommendedStoresResponseV1 copy(String str, List<SearchRecommendedStore> list) {
        return new RecommendedStoresResponseV1(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendedStoresResponseV1)) {
            return false;
        }
        RecommendedStoresResponseV1 recommendedStoresResponseV1 = (RecommendedStoresResponseV1) obj;
        if (Intrinsics.a(this.status, recommendedStoresResponseV1.status) && Intrinsics.a(this.result, recommendedStoresResponseV1.result)) {
            return true;
        }
        return false;
    }

    public final List<SearchRecommendedStore> getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<SearchRecommendedStore> list = this.result;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RecommendedStoresResponseV1(status=");
        sb2.append(this.status);
        sb2.append(", result=");
        return x.j(sb2, this.result, ')');
    }
}
