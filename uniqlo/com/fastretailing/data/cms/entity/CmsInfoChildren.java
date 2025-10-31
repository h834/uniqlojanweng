package com.fastretailing.data.cms.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoChildren.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoChildren {

    @b("_type")
    @NotNull
    private final String _type;

    @b("messageOne")
    @NotNull
    private final String messageOne;

    @b("productId")
    private final CmsProductId productId;

    @b("typeOne")
    @NotNull
    private final String typeOne;

    @b("url")
    @NotNull
    private final String url;

    public CmsInfoChildren(@NotNull String str, @NotNull String str2, @NotNull String str3, CmsProductId cmsProductId, @NotNull String str4) {
        a.t(str, "messageOne", str2, "url", str3, "_type", str4, "typeOne");
        this.messageOne = str;
        this.url = str2;
        this._type = str3;
        this.productId = cmsProductId;
        this.typeOne = str4;
    }

    public static /* synthetic */ CmsInfoChildren copy$default(CmsInfoChildren cmsInfoChildren, String str, String str2, String str3, CmsProductId cmsProductId, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsInfoChildren.messageOne;
        }
        if ((i10 & 2) != 0) {
            str2 = cmsInfoChildren.url;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = cmsInfoChildren._type;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            cmsProductId = cmsInfoChildren.productId;
        }
        CmsProductId cmsProductId2 = cmsProductId;
        if ((i10 & 16) != 0) {
            str4 = cmsInfoChildren.typeOne;
        }
        return cmsInfoChildren.copy(str, str5, str6, cmsProductId2, str4);
    }

    @NotNull
    public final String component1() {
        return this.messageOne;
    }

    @NotNull
    public final String component2() {
        return this.url;
    }

    @NotNull
    public final String component3() {
        return this._type;
    }

    public final CmsProductId component4() {
        return this.productId;
    }

    @NotNull
    public final String component5() {
        return this.typeOne;
    }

    @NotNull
    public final CmsInfoChildren copy(@NotNull String messageOne, @NotNull String url, @NotNull String _type, CmsProductId cmsProductId, @NotNull String typeOne) {
        Intrinsics.checkNotNullParameter(messageOne, "messageOne");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(typeOne, "typeOne");
        return new CmsInfoChildren(messageOne, url, _type, cmsProductId, typeOne);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoChildren)) {
            return false;
        }
        CmsInfoChildren cmsInfoChildren = (CmsInfoChildren) obj;
        if (Intrinsics.a(this.messageOne, cmsInfoChildren.messageOne) && Intrinsics.a(this.url, cmsInfoChildren.url) && Intrinsics.a(this._type, cmsInfoChildren._type) && Intrinsics.a(this.productId, cmsInfoChildren.productId) && Intrinsics.a(this.typeOne, cmsInfoChildren.typeOne)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getMessageOne() {
        return this.messageOne;
    }

    public final CmsProductId getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getTypeOne() {
        return this.typeOne;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String get_type() {
        return this._type;
    }

    public int hashCode() {
        int hashCode;
        int d5 = a.d(this._type, a.d(this.url, this.messageOne.hashCode() * 31, 31), 31);
        CmsProductId cmsProductId = this.productId;
        if (cmsProductId == null) {
            hashCode = 0;
        } else {
            hashCode = cmsProductId.hashCode();
        }
        return this.typeOne.hashCode() + ((d5 + hashCode) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoChildren(messageOne=");
        sb2.append(this.messageOne);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", _type=");
        sb2.append(this._type);
        sb2.append(", productId=");
        sb2.append(this.productId);
        sb2.append(", typeOne=");
        return androidx.activity.b.h(sb2, this.typeOne, ')');
    }
}
