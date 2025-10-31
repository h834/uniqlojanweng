package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsProductId.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsProductId {

    /* renamed from: default, reason: not valid java name */
    @b("default")
    @NotNull
    private final List<String> f0default;

    public CmsProductId(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "default");
        this.f0default = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsProductId copy$default(CmsProductId cmsProductId, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsProductId.f0default;
        }
        return cmsProductId.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.f0default;
    }

    @NotNull
    public final CmsProductId copy(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "default");
        return new CmsProductId(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CmsProductId) && Intrinsics.a(this.f0default, ((CmsProductId) obj).f0default)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<String> getDefault() {
        return this.f0default;
    }

    public int hashCode() {
        return this.f0default.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("CmsProductId(default="), this.f0default, ')');
    }
}
