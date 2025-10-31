package com.fastretailing.data.product.entity;

import ag.x;
import com.fastretailing.data.navigation.entity.CmsContentEr;
import com.fastretailing.data.navigation.entity.CmsContentType;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsPromotionalMessageBody.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsPromotionalMessageBody {

    @b("productId")
    @NotNull
    private final CmsContentEr components;

    @b("content")
    private final List<CmsContentEr> content;

    @b("position")
    private final CmsPromotionalMessagePosition position;

    @b("_type")
    private final CmsContentType type;

    public CmsPromotionalMessageBody(CmsContentType cmsContentType, @NotNull CmsContentEr components, CmsPromotionalMessagePosition cmsPromotionalMessagePosition, List<CmsContentEr> list) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.type = cmsContentType;
        this.components = components;
        this.position = cmsPromotionalMessagePosition;
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsPromotionalMessageBody copy$default(CmsPromotionalMessageBody cmsPromotionalMessageBody, CmsContentType cmsContentType, CmsContentEr cmsContentEr, CmsPromotionalMessagePosition cmsPromotionalMessagePosition, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cmsContentType = cmsPromotionalMessageBody.type;
        }
        if ((i10 & 2) != 0) {
            cmsContentEr = cmsPromotionalMessageBody.components;
        }
        if ((i10 & 4) != 0) {
            cmsPromotionalMessagePosition = cmsPromotionalMessageBody.position;
        }
        if ((i10 & 8) != 0) {
            list = cmsPromotionalMessageBody.content;
        }
        return cmsPromotionalMessageBody.copy(cmsContentType, cmsContentEr, cmsPromotionalMessagePosition, list);
    }

    public final CmsContentType component1() {
        return this.type;
    }

    @NotNull
    public final CmsContentEr component2() {
        return this.components;
    }

    public final CmsPromotionalMessagePosition component3() {
        return this.position;
    }

    public final List<CmsContentEr> component4() {
        return this.content;
    }

    @NotNull
    public final CmsPromotionalMessageBody copy(CmsContentType cmsContentType, @NotNull CmsContentEr components, CmsPromotionalMessagePosition cmsPromotionalMessagePosition, List<CmsContentEr> list) {
        Intrinsics.checkNotNullParameter(components, "components");
        return new CmsPromotionalMessageBody(cmsContentType, components, cmsPromotionalMessagePosition, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsPromotionalMessageBody)) {
            return false;
        }
        CmsPromotionalMessageBody cmsPromotionalMessageBody = (CmsPromotionalMessageBody) obj;
        if (this.type == cmsPromotionalMessageBody.type && Intrinsics.a(this.components, cmsPromotionalMessageBody.components) && this.position == cmsPromotionalMessageBody.position && Intrinsics.a(this.content, cmsPromotionalMessageBody.content)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final CmsContentEr getComponents() {
        return this.components;
    }

    public final List<CmsContentEr> getContent() {
        return this.content;
    }

    public final CmsPromotionalMessagePosition getPosition() {
        return this.position;
    }

    public final CmsContentType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        CmsContentType cmsContentType = this.type;
        int i10 = 0;
        if (cmsContentType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsContentType.hashCode();
        }
        int hashCode3 = (this.components.hashCode() + (hashCode * 31)) * 31;
        CmsPromotionalMessagePosition cmsPromotionalMessagePosition = this.position;
        if (cmsPromotionalMessagePosition == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = cmsPromotionalMessagePosition.hashCode();
        }
        int i11 = (hashCode3 + hashCode2) * 31;
        List<CmsContentEr> list = this.content;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsPromotionalMessageBody(type=");
        sb2.append(this.type);
        sb2.append(", components=");
        sb2.append(this.components);
        sb2.append(", position=");
        sb2.append(this.position);
        sb2.append(", content=");
        return x.j(sb2, this.content, ')');
    }
}
