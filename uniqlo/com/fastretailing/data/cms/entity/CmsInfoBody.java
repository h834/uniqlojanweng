package com.fastretailing.data.cms.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoBody.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoBody {

    @b("_type")
    @NotNull
    private final String _type;

    @b("content")
    @NotNull
    private final List<CmsInfoContent> content;

    @b("type")
    @NotNull
    private final String type;

    public CmsInfoBody(@NotNull String _type, @NotNull String type, @NotNull List<CmsInfoContent> content) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        this._type = _type;
        this.type = type;
        this.content = content;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsInfoBody copy$default(CmsInfoBody cmsInfoBody, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsInfoBody._type;
        }
        if ((i10 & 2) != 0) {
            str2 = cmsInfoBody.type;
        }
        if ((i10 & 4) != 0) {
            list = cmsInfoBody.content;
        }
        return cmsInfoBody.copy(str, str2, list);
    }

    @NotNull
    public final String component1() {
        return this._type;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final List<CmsInfoContent> component3() {
        return this.content;
    }

    @NotNull
    public final CmsInfoBody copy(@NotNull String _type, @NotNull String type, @NotNull List<CmsInfoContent> content) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        return new CmsInfoBody(_type, type, content);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoBody)) {
            return false;
        }
        CmsInfoBody cmsInfoBody = (CmsInfoBody) obj;
        if (Intrinsics.a(this._type, cmsInfoBody._type) && Intrinsics.a(this.type, cmsInfoBody.type) && Intrinsics.a(this.content, cmsInfoBody.content)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsInfoContent> getContent() {
        return this.content;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String get_type() {
        return this._type;
    }

    public int hashCode() {
        return this.content.hashCode() + a.d(this.type, this._type.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoBody(_type=");
        sb2.append(this._type);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", content=");
        return x.j(sb2, this.content, ')');
    }
}
