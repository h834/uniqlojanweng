package com.fastretailing.data.liveStation.entity;

import a0.a;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LiveStationEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class LiveStationPromotionChildren {

    @b("backgroundColor")
    @NotNull
    private final String backgroundColor;

    @b("destination")
    private final String destination;

    @b("display")
    private final Boolean display;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("icon")
    private final List<LiveStationImageER> icon;

    @b("link")
    private final String link;

    @b("logo")
    private final List<LiveStationImageER> logo;

    @b("mainImage")
    private final List<LiveStationImageER> mainImage;

    @b("promotionText")
    private final String promotionText;

    @b("target")
    private final String target;

    @b("_type")
    private final String type;

    public LiveStationPromotionChildren(String str, Boolean bool, String str2, String str3, List<LiveStationImageER> list, String str4, List<LiveStationImageER> list2, List<LiveStationImageER> list3, String str5, String str6, @NotNull String backgroundColor, String str7) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        this.destination = str;
        this.display = bool;
        this.gaCategory = str2;
        this.gaLabel = str3;
        this.icon = list;
        this.link = str4;
        this.logo = list2;
        this.mainImage = list3;
        this.promotionText = str5;
        this.target = str6;
        this.backgroundColor = backgroundColor;
        this.type = str7;
    }

    public final String component1() {
        return this.destination;
    }

    public final String component10() {
        return this.target;
    }

    @NotNull
    public final String component11() {
        return this.backgroundColor;
    }

    public final String component12() {
        return this.type;
    }

    public final Boolean component2() {
        return this.display;
    }

    public final String component3() {
        return this.gaCategory;
    }

    public final String component4() {
        return this.gaLabel;
    }

    public final List<LiveStationImageER> component5() {
        return this.icon;
    }

    public final String component6() {
        return this.link;
    }

    public final List<LiveStationImageER> component7() {
        return this.logo;
    }

    public final List<LiveStationImageER> component8() {
        return this.mainImage;
    }

    public final String component9() {
        return this.promotionText;
    }

    @NotNull
    public final LiveStationPromotionChildren copy(String str, Boolean bool, String str2, String str3, List<LiveStationImageER> list, String str4, List<LiveStationImageER> list2, List<LiveStationImageER> list3, String str5, String str6, @NotNull String backgroundColor, String str7) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        return new LiveStationPromotionChildren(str, bool, str2, str3, list, str4, list2, list3, str5, str6, backgroundColor, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveStationPromotionChildren)) {
            return false;
        }
        LiveStationPromotionChildren liveStationPromotionChildren = (LiveStationPromotionChildren) obj;
        if (Intrinsics.a(this.destination, liveStationPromotionChildren.destination) && Intrinsics.a(this.display, liveStationPromotionChildren.display) && Intrinsics.a(this.gaCategory, liveStationPromotionChildren.gaCategory) && Intrinsics.a(this.gaLabel, liveStationPromotionChildren.gaLabel) && Intrinsics.a(this.icon, liveStationPromotionChildren.icon) && Intrinsics.a(this.link, liveStationPromotionChildren.link) && Intrinsics.a(this.logo, liveStationPromotionChildren.logo) && Intrinsics.a(this.mainImage, liveStationPromotionChildren.mainImage) && Intrinsics.a(this.promotionText, liveStationPromotionChildren.promotionText) && Intrinsics.a(this.target, liveStationPromotionChildren.target) && Intrinsics.a(this.backgroundColor, liveStationPromotionChildren.backgroundColor) && Intrinsics.a(this.type, liveStationPromotionChildren.type)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final Boolean getDisplay() {
        return this.display;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final List<LiveStationImageER> getIcon() {
        return this.icon;
    }

    public final String getLink() {
        return this.link;
    }

    public final List<LiveStationImageER> getLogo() {
        return this.logo;
    }

    public final List<LiveStationImageER> getMainImage() {
        return this.mainImage;
    }

    public final String getPromotionText() {
        return this.promotionText;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getType() {
        return this.type;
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
        String str = this.destination;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Boolean bool = this.display;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.gaCategory;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.gaLabel;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<LiveStationImageER> list = this.icon;
        if (list == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str4 = this.link;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        List<LiveStationImageER> list2 = this.logo;
        if (list2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list2.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        List<LiveStationImageER> list3 = this.mainImage;
        if (list3 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = list3.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str5 = this.promotionText;
        if (str5 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str5.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str6 = this.target;
        if (str6 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str6.hashCode();
        }
        int d5 = a.d(this.backgroundColor, (i19 + hashCode10) * 31, 31);
        String str7 = this.type;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LiveStationPromotionChildren(destination=");
        sb2.append(this.destination);
        sb2.append(", display=");
        sb2.append(this.display);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", icon=");
        sb2.append(this.icon);
        sb2.append(", link=");
        sb2.append(this.link);
        sb2.append(", logo=");
        sb2.append(this.logo);
        sb2.append(", mainImage=");
        sb2.append(this.mainImage);
        sb2.append(", promotionText=");
        sb2.append(this.promotionText);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", backgroundColor=");
        sb2.append(this.backgroundColor);
        sb2.append(", type=");
        return androidx.activity.b.h(sb2, this.type, ')');
    }
}
