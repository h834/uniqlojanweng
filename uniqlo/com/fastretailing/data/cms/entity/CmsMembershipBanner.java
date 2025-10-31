package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsMembershipBanner.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsMembershipBanner {

    @b("body")
    @NotNull
    private final List<CmsMembershipBannerContent> body;

    @b("properties")
    @NotNull
    private final CmsMembershipBannerProperties properties;

    public CmsMembershipBanner(@NotNull CmsMembershipBannerProperties properties, @NotNull List<CmsMembershipBannerContent> body) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(body, "body");
        this.properties = properties;
        this.body = body;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsMembershipBanner copy$default(CmsMembershipBanner cmsMembershipBanner, CmsMembershipBannerProperties cmsMembershipBannerProperties, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cmsMembershipBannerProperties = cmsMembershipBanner.properties;
        }
        if ((i10 & 2) != 0) {
            list = cmsMembershipBanner.body;
        }
        return cmsMembershipBanner.copy(cmsMembershipBannerProperties, list);
    }

    @NotNull
    public final CmsMembershipBannerProperties component1() {
        return this.properties;
    }

    @NotNull
    public final List<CmsMembershipBannerContent> component2() {
        return this.body;
    }

    @NotNull
    public final CmsMembershipBanner copy(@NotNull CmsMembershipBannerProperties properties, @NotNull List<CmsMembershipBannerContent> body) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(body, "body");
        return new CmsMembershipBanner(properties, body);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsMembershipBanner)) {
            return false;
        }
        CmsMembershipBanner cmsMembershipBanner = (CmsMembershipBanner) obj;
        if (Intrinsics.a(this.properties, cmsMembershipBanner.properties) && Intrinsics.a(this.body, cmsMembershipBanner.body)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsMembershipBannerContent> getBody() {
        return this.body;
    }

    @NotNull
    public final CmsMembershipBannerProperties getProperties() {
        return this.properties;
    }

    public int hashCode() {
        return this.body.hashCode() + (this.properties.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsMembershipBanner(properties=");
        sb2.append(this.properties);
        sb2.append(", body=");
        return x.j(sb2, this.body, ')');
    }
}
