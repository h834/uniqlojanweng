package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class SimilarProductTag {

    @b("group")
    @NotNull
    private final String group;

    @b("groupName")
    @NotNull
    private final String groupName;

    @b("isMatched")
    private final Boolean isMatched;

    @b("tag")
    @NotNull
    private final String tag;

    @b("tagName")
    @NotNull
    private final String tagName;

    public SimilarProductTag(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Boolean bool) {
        a.t(str, "group", str2, "tag", str3, "groupName", str4, "tagName");
        this.group = str;
        this.tag = str2;
        this.groupName = str3;
        this.tagName = str4;
        this.isMatched = bool;
    }

    public static /* synthetic */ SimilarProductTag copy$default(SimilarProductTag similarProductTag, String str, String str2, String str3, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = similarProductTag.group;
        }
        if ((i10 & 2) != 0) {
            str2 = similarProductTag.tag;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = similarProductTag.groupName;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = similarProductTag.tagName;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            bool = similarProductTag.isMatched;
        }
        return similarProductTag.copy(str, str5, str6, str7, bool);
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
        return this.isMatched;
    }

    @NotNull
    public final SimilarProductTag copy(@NotNull String group, @NotNull String tag, @NotNull String groupName, @NotNull String tagName, Boolean bool) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        return new SimilarProductTag(group, tag, groupName, tagName, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarProductTag)) {
            return false;
        }
        SimilarProductTag similarProductTag = (SimilarProductTag) obj;
        if (Intrinsics.a(this.group, similarProductTag.group) && Intrinsics.a(this.tag, similarProductTag.tag) && Intrinsics.a(this.groupName, similarProductTag.groupName) && Intrinsics.a(this.tagName, similarProductTag.tagName) && Intrinsics.a(this.isMatched, similarProductTag.isMatched)) {
            return true;
        }
        return false;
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
        Boolean bool = this.isMatched;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        return d5 + hashCode;
    }

    public final Boolean isMatched() {
        return this.isMatched;
    }

    @NotNull
    public String toString() {
        return "SimilarProductTag(group=" + this.group + ", tag=" + this.tag + ", groupName=" + this.groupName + ", tagName=" + this.tagName + ", isMatched=" + this.isMatched + ')';
    }
}
