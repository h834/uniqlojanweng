package com.fastretailing.data.message.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class MessageItem {

    @b("body")
    private final String body;

    @b("deliveryDatetime")
    private final Long deliveryDatetime;

    @b("deliveryId")
    private final Long deliveryId;

    @b("deliveryIdType")
    private final MessageDeliveryIdType deliveryIdType;

    @b("deliverySegment")
    private final Integer deliverySegment;

    @b("iconUrl")
    private final String iconUrl;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f7988id;

    @b("imageUrl")
    private final String imageUrl;

    @b("sender")
    private final String sender;

    @b("title")
    private final String title;

    @b(alternate = {"transitionUrl"}, value = "transition")
    private final String transition;

    @b("type")
    private final MessageType type;

    public MessageItem(String str, String str2, String str3, String str4, String str5, String str6, Long l10, MessageType messageType, Long l11, MessageDeliveryIdType messageDeliveryIdType, Integer num, String str7) {
        this.f7988id = str;
        this.title = str2;
        this.body = str3;
        this.sender = str4;
        this.transition = str5;
        this.iconUrl = str6;
        this.deliveryDatetime = l10;
        this.type = messageType;
        this.deliveryId = l11;
        this.deliveryIdType = messageDeliveryIdType;
        this.deliverySegment = num;
        this.imageUrl = str7;
    }

    public final String component1() {
        return this.f7988id;
    }

    public final MessageDeliveryIdType component10() {
        return this.deliveryIdType;
    }

    public final Integer component11() {
        return this.deliverySegment;
    }

    public final String component12() {
        return this.imageUrl;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.body;
    }

    public final String component4() {
        return this.sender;
    }

    public final String component5() {
        return this.transition;
    }

    public final String component6() {
        return this.iconUrl;
    }

    public final Long component7() {
        return this.deliveryDatetime;
    }

    public final MessageType component8() {
        return this.type;
    }

    public final Long component9() {
        return this.deliveryId;
    }

    @NotNull
    public final MessageItem copy(String str, String str2, String str3, String str4, String str5, String str6, Long l10, MessageType messageType, Long l11, MessageDeliveryIdType messageDeliveryIdType, Integer num, String str7) {
        return new MessageItem(str, str2, str3, str4, str5, str6, l10, messageType, l11, messageDeliveryIdType, num, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageItem)) {
            return false;
        }
        MessageItem messageItem = (MessageItem) obj;
        if (Intrinsics.a(this.f7988id, messageItem.f7988id) && Intrinsics.a(this.title, messageItem.title) && Intrinsics.a(this.body, messageItem.body) && Intrinsics.a(this.sender, messageItem.sender) && Intrinsics.a(this.transition, messageItem.transition) && Intrinsics.a(this.iconUrl, messageItem.iconUrl) && Intrinsics.a(this.deliveryDatetime, messageItem.deliveryDatetime) && this.type == messageItem.type && Intrinsics.a(this.deliveryId, messageItem.deliveryId) && this.deliveryIdType == messageItem.deliveryIdType && Intrinsics.a(this.deliverySegment, messageItem.deliverySegment) && Intrinsics.a(this.imageUrl, messageItem.imageUrl)) {
            return true;
        }
        return false;
    }

    public final String getBody() {
        return this.body;
    }

    public final Long getDeliveryDatetime() {
        return this.deliveryDatetime;
    }

    public final Long getDeliveryId() {
        return this.deliveryId;
    }

    public final MessageDeliveryIdType getDeliveryIdType() {
        return this.deliveryIdType;
    }

    public final Integer getDeliverySegment() {
        return this.deliverySegment;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.f7988id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTransition() {
        return this.transition;
    }

    public final MessageType getType() {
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
        int hashCode11;
        String str = this.f7988id;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.title;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.body;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.sender;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.transition;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.iconUrl;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Long l10 = this.deliveryDatetime;
        if (l10 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = l10.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        MessageType messageType = this.type;
        if (messageType == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = messageType.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Long l11 = this.deliveryId;
        if (l11 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = l11.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        MessageDeliveryIdType messageDeliveryIdType = this.deliveryIdType;
        if (messageDeliveryIdType == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = messageDeliveryIdType.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Integer num = this.deliverySegment;
        if (num == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str7 = this.imageUrl;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return i21 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("MessageItem(id=");
        sb2.append(this.f7988id);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", body=");
        sb2.append(this.body);
        sb2.append(", sender=");
        sb2.append(this.sender);
        sb2.append(", transition=");
        sb2.append(this.transition);
        sb2.append(", iconUrl=");
        sb2.append(this.iconUrl);
        sb2.append(", deliveryDatetime=");
        sb2.append(this.deliveryDatetime);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", deliveryId=");
        sb2.append(this.deliveryId);
        sb2.append(", deliveryIdType=");
        sb2.append(this.deliveryIdType);
        sb2.append(", deliverySegment=");
        sb2.append(this.deliverySegment);
        sb2.append(", imageUrl=");
        return androidx.activity.b.h(sb2, this.imageUrl, ')');
    }
}
