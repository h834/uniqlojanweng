package com.fastretailing.data.search.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductTree.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductTree {

    @b("categories")
    private final List<SearchProductTreeCategory> categories;

    @b("classes")
    private final List<SearchProductTreeClass> classes;

    @b("genders")
    private final List<SearchProductTreeGender> genders;

    public SearchProductTree(List<SearchProductTreeGender> list, List<SearchProductTreeClass> list2, List<SearchProductTreeCategory> list3) {
        this.genders = list;
        this.classes = list2;
        this.categories = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchProductTree copy$default(SearchProductTree searchProductTree, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = searchProductTree.genders;
        }
        if ((i10 & 2) != 0) {
            list2 = searchProductTree.classes;
        }
        if ((i10 & 4) != 0) {
            list3 = searchProductTree.categories;
        }
        return searchProductTree.copy(list, list2, list3);
    }

    public final List<SearchProductTreeGender> component1() {
        return this.genders;
    }

    public final List<SearchProductTreeClass> component2() {
        return this.classes;
    }

    public final List<SearchProductTreeCategory> component3() {
        return this.categories;
    }

    @NotNull
    public final SearchProductTree copy(List<SearchProductTreeGender> list, List<SearchProductTreeClass> list2, List<SearchProductTreeCategory> list3) {
        return new SearchProductTree(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductTree)) {
            return false;
        }
        SearchProductTree searchProductTree = (SearchProductTree) obj;
        if (Intrinsics.a(this.genders, searchProductTree.genders) && Intrinsics.a(this.classes, searchProductTree.classes) && Intrinsics.a(this.categories, searchProductTree.categories)) {
            return true;
        }
        return false;
    }

    public final List<SearchProductTreeCategory> getCategories() {
        return this.categories;
    }

    public final List<SearchProductTreeClass> getClasses() {
        return this.classes;
    }

    public final List<SearchProductTreeGender> getGenders() {
        return this.genders;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        List<SearchProductTreeGender> list = this.genders;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<SearchProductTreeClass> list2 = this.classes;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<SearchProductTreeCategory> list3 = this.categories;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchProductTree(genders=");
        sb2.append(this.genders);
        sb2.append(", classes=");
        sb2.append(this.classes);
        sb2.append(", categories=");
        return x.j(sb2, this.categories, ')');
    }
}
