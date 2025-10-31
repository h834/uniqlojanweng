package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductTag {

    @b("display")
    private final Boolean display;

    @b("group")
    @NotNull
    private final String group;

    @b("groupName")
    @NotNull
    private final String groupName;

    @b("tag")
    @NotNull
    private final String tag;

    @b("tagName")
    @NotNull
    private final String tagName;

    public ProductTag(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Boolean bool) {
        a.t(str, "group", str2, "tag", str3, "groupName", str4, "tagName");
        this.group = str;
        this.tag = str2;
        this.groupName = str3;
        this.tagName = str4;
        this.display = bool;
    }

    public static /* synthetic */ ProductTag copy$default(ProductTag productTag, String str, String str2, String str3, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productTag.group;
        }
        if ((i10 & 2) != 0) {
            str2 = productTag.tag;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = productTag.groupName;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = productTag.tagName;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            bool = productTag.display;
        }
        return productTag.copy(str, str5, str6, str7, bool);
    }

    @NotNull
    public final String component1() {
        return this.group;
    }

    @NotNull
    public final String component2() {
        return this.tag;
    }

    @NotNull
    public final String component3() {
        return this.groupName;
    }

    @NotNull
    public final String component4() {
        return this.tagName;
    }

    public final Boolean component5() {
        return this.display;
    }

    @NotNull
    public final ProductTag copy(@NotNull String group, @NotNull String tag, @NotNull String groupName, @NotNull String tagName, Boolean bool) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        return new ProductTag(group, tag, groupName, tagName, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductTag)) {
            return false;
        }
        ProductTag productTag = (ProductTag) obj;
        if (Intrinsics.a(this.group, productTag.group) && Intrinsics.a(this.tag, productTag.tag) && Intrinsics.a(this.groupName, productTag.groupName) && Intrinsics.a(this.tagName, productTag.tagName) && Intrinsics.a(this.display, productTag.display)) {
            return true;
        }
        return false;
    }

    public final Boolean getDisplay() {
        return this.display;
    }

    @NotNull
    public final String getGroup() {
        return this.group;
    }

    @NotNull
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTagName() {
        return this.tagName;
    }

    public int hashCode() {
        int hashCode;
        int d5 = a.d(this.tagName, a.d(this.groupName, a.d(this.tag, this.group.hashCode() * 31, 31), 31), 31);
        Boolean bool = this.display;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public String toString() {
        return "ProductTag(group=" + this.group + ", tag=" + this.tag + ", groupName=" + this.groupName + ", tagName=" + this.tagName + ", display=" + this.display + ')';
    }
}
