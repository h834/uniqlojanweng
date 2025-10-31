package com.fastretailing.data.search.entity;

import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductAggregation.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductAggregation {

    @b("colors")
    private final List<SearchProductColor> colors;

    @b("flags")
    private final List<ProductFlag> flags;

    @b("plds")
    private final List<ProductPld> plds;

    @b("priceRange")
    private final List<SearchProductPriceRange> priceRange;

    @b("ratingRange")
    private final List<SearchProductRatingRange> ratingRange;

    @b("sizes")
    private final List<ProductSize> sizes;

    @b("tree")
    private final SearchProductTree tree;

    public SearchProductAggregation(List<SearchProductColor> list, List<ProductFlag> list2, List<ProductSize> list3, List<ProductPld> list4, List<SearchProductPriceRange> list5, List<SearchProductRatingRange> list6, SearchProductTree searchProductTree) {
        this.colors = list;
        this.flags = list2;
        this.sizes = list3;
        this.plds = list4;
        this.priceRange = list5;
        this.ratingRange = list6;
        this.tree = searchProductTree;
    }

    public static /* synthetic */ SearchProductAggregation copy$default(SearchProductAggregation searchProductAggregation, List list, List list2, List list3, List list4, List list5, List list6, SearchProductTree searchProductTree, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = searchProductAggregation.colors;
        }
        if ((i10 & 2) != 0) {
            list2 = searchProductAggregation.flags;
        }
        List list7 = list2;
        if ((i10 & 4) != 0) {
            list3 = searchProductAggregation.sizes;
        }
        List list8 = list3;
        if ((i10 & 8) != 0) {
            list4 = searchProductAggregation.plds;
        }
        List list9 = list4;
        if ((i10 & 16) != 0) {
            list5 = searchProductAggregation.priceRange;
        }
        List list10 = list5;
        if ((i10 & 32) != 0) {
            list6 = searchProductAggregation.ratingRange;
        }
        List list11 = list6;
        if ((i10 & 64) != 0) {
            searchProductTree = searchProductAggregation.tree;
        }
        return searchProductAggregation.copy(list, list7, list8, list9, list10, list11, searchProductTree);
    }

    public final List<SearchProductColor> component1() {
        return this.colors;
    }

    public final List<ProductFlag> component2() {
        return this.flags;
    }

    public final List<ProductSize> component3() {
        return this.sizes;
    }

    public final List<ProductPld> component4() {
        return this.plds;
    }

    public final List<SearchProductPriceRange> component5() {
        return this.priceRange;
    }

    public final List<SearchProductRatingRange> component6() {
        return this.ratingRange;
    }

    public final SearchProductTree component7() {
        return this.tree;
    }

    @NotNull
    public final SearchProductAggregation copy(List<SearchProductColor> list, List<ProductFlag> list2, List<ProductSize> list3, List<ProductPld> list4, List<SearchProductPriceRange> list5, List<SearchProductRatingRange> list6, SearchProductTree searchProductTree) {
        return new SearchProductAggregation(list, list2, list3, list4, list5, list6, searchProductTree);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductAggregation)) {
            return false;
        }
        SearchProductAggregation searchProductAggregation = (SearchProductAggregation) obj;
        if (Intrinsics.a(this.colors, searchProductAggregation.colors) && Intrinsics.a(this.flags, searchProductAggregation.flags) && Intrinsics.a(this.sizes, searchProductAggregation.sizes) && Intrinsics.a(this.plds, searchProductAggregation.plds) && Intrinsics.a(this.priceRange, searchProductAggregation.priceRange) && Intrinsics.a(this.ratingRange, searchProductAggregation.ratingRange) && Intrinsics.a(this.tree, searchProductAggregation.tree)) {
            return true;
        }
        return false;
    }

    public final List<SearchProductColor> getColors() {
        return this.colors;
    }

    public final List<ProductFlag> getFlags() {
        return this.flags;
    }

    public final List<ProductPld> getPlds() {
        return this.plds;
    }

    public final List<SearchProductPriceRange> getPriceRange() {
        return this.priceRange;
    }

    public final List<SearchProductRatingRange> getRatingRange() {
        return this.ratingRange;
    }

    public final List<ProductSize> getSizes() {
        return this.sizes;
    }

    public final SearchProductTree getTree() {
        return this.tree;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        List<SearchProductColor> list = this.colors;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<ProductFlag> list2 = this.flags;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<ProductSize> list3 = this.sizes;
        if (list3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<ProductPld> list4 = this.plds;
        if (list4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<SearchProductPriceRange> list5 = this.priceRange;
        if (list5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<SearchProductRatingRange> list6 = this.ratingRange;
        if (list6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        SearchProductTree searchProductTree = this.tree;
        if (searchProductTree != null) {
            i10 = searchProductTree.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public String toString() {
        return "SearchProductAggregation(colors=" + this.colors + ", flags=" + this.flags + ", sizes=" + this.sizes + ", plds=" + this.plds + ", priceRange=" + this.priceRange + ", ratingRange=" + this.ratingRange + ", tree=" + this.tree + ')';
    }
}
