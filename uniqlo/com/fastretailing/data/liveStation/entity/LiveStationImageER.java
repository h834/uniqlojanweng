package com.fastretailing.data.liveStation.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LiveStationEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class LiveStationImageER {

    @b("alt")
    private final String alt;

    @b("height")
    private final Integer height;

    @b("src")
    private final String src;

    @b("_type")
    private final String type;

    @b("width")
    private final Integer width;

    public LiveStationImageER(String str, Integer num, String str2, String str3, Integer num2) {
        this.alt = str;
        this.height = num;
        this.src = str2;
        this.type = str3;
        this.width = num2;
    }

    public static /* synthetic */ LiveStationImageER copy$default(LiveStationImageER liveStationImageER, String str, Integer num, String str2, String str3, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = liveStationImageER.alt;
        }
        if ((i10 & 2) != 0) {
            num = liveStationImageER.height;
        }
        Integer num3 = num;
        if ((i10 & 4) != 0) {
            str2 = liveStationImageER.src;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            str3 = liveStationImageER.type;
        }
        String str5 = str3;
        if ((i10 & 16) != 0) {
            num2 = liveStationImageER.width;
        }
        return liveStationImageER.copy(str, num3, str4, str5, num2);
    }

    public final String component1() {
        return this.alt;
    }

    public final Integer component2() {
        return this.height;
    }

    public final String component3() {
        return this.src;
    }

    public final String component4() {
        return this.type;
    }

    public final Integer component5() {
        return this.width;
    }

    @NotNull
    public final LiveStationImageER copy(String str, Integer num, String str2, String str3, Integer num2) {
        return new LiveStationImageER(str, num, str2, str3, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveStationImageER)) {
            return false;
        }
        LiveStationImageER liveStationImageER = (LiveStationImageER) obj;
        if (Intrinsics.a(this.alt, liveStationImageER.alt) && Intrinsics.a(this.height, liveStationImageER.height) && Intrinsics.a(this.src, liveStationImageER.src) && Intrinsics.a(this.type, liveStationImageER.type) && Intrinsics.a(this.width, liveStationImageER.width)) {
            return true;
        }
        return false;
    }

    public final String getAlt() {
        return this.alt;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getSrc() {
        return this.src;
    }

    public final String getType() {
        return this.type;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.alt;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.height;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.src;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.type;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Integer num2 = this.width;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LiveStationImageER(alt=");
        sb2.append(this.alt);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", src=");
        sb2.append(this.src);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", width=");
        return a.m(sb2, this.width, ')');
    }
}
