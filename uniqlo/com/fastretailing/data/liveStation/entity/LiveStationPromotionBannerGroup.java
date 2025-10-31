package com.fastretailing.data.liveStation.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LiveStationEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class LiveStationPromotionBannerGroup {

    @b("endTime")
    private final Long endTime;

    @b("children")
    private final List<LiveStationPromotionChildren> liveStationPromotionChildrenList;

    @b("startTime")
    private final Long startTime;

    @b("_type")
    private final String type;

    public LiveStationPromotionBannerGroup(List<LiveStationPromotionChildren> list, Long l10, Long l11, String str) {
        this.liveStationPromotionChildrenList = list;
        this.endTime = l10;
        this.startTime = l11;
        this.type = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveStationPromotionBannerGroup copy$default(LiveStationPromotionBannerGroup liveStationPromotionBannerGroup, List list, Long l10, Long l11, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = liveStationPromotionBannerGroup.liveStationPromotionChildrenList;
        }
        if ((i10 & 2) != 0) {
            l10 = liveStationPromotionBannerGroup.endTime;
        }
        if ((i10 & 4) != 0) {
            l11 = liveStationPromotionBannerGroup.startTime;
        }
        if ((i10 & 8) != 0) {
            str = liveStationPromotionBannerGroup.type;
        }
        return liveStationPromotionBannerGroup.copy(list, l10, l11, str);
    }

    public final List<LiveStationPromotionChildren> component1() {
        return this.liveStationPromotionChildrenList;
    }

    public final Long component2() {
        return this.endTime;
    }

    public final Long component3() {
        return this.startTime;
    }

    public final String component4() {
        return this.type;
    }

    @NotNull
    public final LiveStationPromotionBannerGroup copy(List<LiveStationPromotionChildren> list, Long l10, Long l11, String str) {
        return new LiveStationPromotionBannerGroup(list, l10, l11, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveStationPromotionBannerGroup)) {
            return false;
        }
        LiveStationPromotionBannerGroup liveStationPromotionBannerGroup = (LiveStationPromotionBannerGroup) obj;
        if (Intrinsics.a(this.liveStationPromotionChildrenList, liveStationPromotionBannerGroup.liveStationPromotionChildrenList) && Intrinsics.a(this.endTime, liveStationPromotionBannerGroup.endTime) && Intrinsics.a(this.startTime, liveStationPromotionBannerGroup.startTime) && Intrinsics.a(this.type, liveStationPromotionBannerGroup.type)) {
            return true;
        }
        return false;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final List<LiveStationPromotionChildren> getLiveStationPromotionChildrenList() {
        return this.liveStationPromotionChildrenList;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        List<LiveStationPromotionChildren> list = this.liveStationPromotionChildrenList;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        Long l10 = this.endTime;
        if (l10 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l10.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Long l11 = this.startTime;
        if (l11 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = l11.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str = this.type;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LiveStationPromotionBannerGroup(liveStationPromotionChildrenList=");
        sb2.append(this.liveStationPromotionChildrenList);
        sb2.append(", endTime=");
        sb2.append(this.endTime);
        sb2.append(", startTime=");
        sb2.append(this.startTime);
        sb2.append(", type=");
        return androidx.activity.b.h(sb2, this.type, ')');
    }
}
