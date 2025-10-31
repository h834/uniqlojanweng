package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: HomeStylingListResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class HomeStylingListResult {

    @b("pagination")
    @NotNull
    private final z pagination;

    @b(alternate = {"styles"}, value = "images")
    @NotNull
    private final List<HomeStylingItem> styles;

    public HomeStylingListResult(@NotNull z pagination, @NotNull List<HomeStylingItem> styles) {
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(styles, "styles");
        this.pagination = pagination;
        this.styles = styles;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeStylingListResult copy$default(HomeStylingListResult homeStylingListResult, z zVar, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            zVar = homeStylingListResult.pagination;
        }
        if ((i10 & 2) != 0) {
            list = homeStylingListResult.styles;
        }
        return homeStylingListResult.copy(zVar, list);
    }

    @NotNull
    public final z component1() {
        return this.pagination;
    }

    @NotNull
    public final List<HomeStylingItem> component2() {
        return this.styles;
    }

    @NotNull
    public final HomeStylingListResult copy(@NotNull z pagination, @NotNull List<HomeStylingItem> styles) {
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(styles, "styles");
        return new HomeStylingListResult(pagination, styles);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeStylingListResult)) {
            return false;
        }
        HomeStylingListResult homeStylingListResult = (HomeStylingListResult) obj;
        if (Intrinsics.a(this.pagination, homeStylingListResult.pagination) && Intrinsics.a(this.styles, homeStylingListResult.styles)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final z getPagination() {
        return this.pagination;
    }

    @NotNull
    public final List<HomeStylingItem> getStyles() {
        return this.styles;
    }

    public int hashCode() {
        return this.styles.hashCode() + (this.pagination.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("HomeStylingListResult(pagination=");
        sb2.append(this.pagination);
        sb2.append(", styles=");
        return x.j(sb2, this.styles, ')');
    }
}
