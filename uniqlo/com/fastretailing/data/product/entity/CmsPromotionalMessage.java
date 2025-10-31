package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsPromotionalMessage.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsPromotionalMessage {

    @b("body")
    private final List<CmsPromotionalMessageBody> body;

    public CmsPromotionalMessage(List<CmsPromotionalMessageBody> list) {
        this.body = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsPromotionalMessage copy$default(CmsPromotionalMessage cmsPromotionalMessage, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsPromotionalMessage.body;
        }
        return cmsPromotionalMessage.copy(list);
    }

    public final List<CmsPromotionalMessageBody> component1() {
        return this.body;
    }

    @NotNull
    public final CmsPromotionalMessage copy(List<CmsPromotionalMessageBody> list) {
        return new CmsPromotionalMessage(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CmsPromotionalMessage) && Intrinsics.a(this.body, ((CmsPromotionalMessage) obj).body)) {
            return true;
        }
        return false;
    }

    public final List<CmsPromotionalMessageBody> getBody() {
        return this.body;
    }

    public int hashCode() {
        List<CmsPromotionalMessageBody> list = this.body;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("CmsPromotionalMessage(body="), this.body, ')');
    }
}
