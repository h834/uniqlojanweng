package com.fastretailing.data.liveStation.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: LiveStationEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class LiveStationResult {

    @b("liveStation")
    private final List<LiveStationPromotionBannerGroup> liveStationPromotionBannerGroup;

    @b("_type")
    private final String type;

    public LiveStationResult(List<LiveStationPromotionBannerGroup> list, String str) {
        this.liveStationPromotionBannerGroup = list;
        this.type = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveStationResult copy$default(LiveStationResult liveStationResult, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = liveStationResult.liveStationPromotionBannerGroup;
        }
        if ((i10 & 2) != 0) {
            str = liveStationResult.type;
        }
        return liveStationResult.copy(list, str);
    }

    public final List<LiveStationPromotionBannerGroup> component1() {
        return this.liveStationPromotionBannerGroup;
    }

    public final String component2() {
        return this.type;
    }

    @NotNull
    public final LiveStationResult copy(List<LiveStationPromotionBannerGroup> list, String str) {
        return new LiveStationResult(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveStationResult)) {
            return false;
        }
        LiveStationResult liveStationResult = (LiveStationResult) obj;
        if (Intrinsics.a(this.liveStationPromotionBannerGroup, liveStationResult.liveStationPromotionBannerGroup) && Intrinsics.a(this.type, liveStationResult.type)) {
            return true;
        }
        return false;
    }

    public final List<LiveStationPromotionBannerGroup> getLiveStationPromotionBannerGroup() {
        return this.liveStationPromotionBannerGroup;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        List<LiveStationPromotionBannerGroup> list = this.liveStationPromotionBannerGroup;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.type;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LiveStationResult(liveStationPromotionBannerGroup=");
        sb2.append(this.liveStationPromotionBannerGroup);
        sb2.append(", type=");
        return androidx.activity.b.h(sb2, this.type, ')');
    }

    public LiveStationResult() {
        this(b0.f39229a, "");
    }
}
