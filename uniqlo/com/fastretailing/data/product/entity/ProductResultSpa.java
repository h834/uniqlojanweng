package com.fastretailing.data.product.entity;

import a2.p;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: ProductResultSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductResultSpa {

    @b("aggregations")
    private final ProductAggregations aggregations;

    @b("items")
    private final List<ProductItem> items;

    @b("pagination")
    private final z pagination;

    @b("relaxedQueries")
    @NotNull
    private final List<String> relaxedQueries;

    @b("relaxedQueryItems")
    @NotNull
    private final List<RelaxedQueryItems> relaxedQueryItems;

    /* compiled from: ProductResultSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class RelaxedQueryItems {

        @b("items")
        private final List<ProductItem> items;

        @b("query")
        private final String query;

        public RelaxedQueryItems(String str, List<ProductItem> list) {
            this.query = str;
            this.items = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RelaxedQueryItems copy$default(RelaxedQueryItems relaxedQueryItems, String str, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = relaxedQueryItems.query;
            }
            if ((i10 & 2) != 0) {
                list = relaxedQueryItems.items;
            }
            return relaxedQueryItems.copy(str, list);
        }

        public final String component1() {
            return this.query;
        }

        public final List<ProductItem> component2() {
            return this.items;
        }

        @NotNull
        public final RelaxedQueryItems copy(String str, List<ProductItem> list) {
            return new RelaxedQueryItems(str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelaxedQueryItems)) {
                return false;
            }
            RelaxedQueryItems relaxedQueryItems = (RelaxedQueryItems) obj;
            if (Intrinsics.a(this.query, relaxedQueryItems.query) && Intrinsics.a(this.items, relaxedQueryItems.items)) {
                return true;
            }
            return false;
        }

        public final List<ProductItem> getItems() {
            return this.items;
        }

        public final String getQuery() {
            return this.query;
        }

        public int hashCode() {
            int hashCode;
            String str = this.query;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            List<ProductItem> list = this.items;
            if (list != null) {
                i10 = list.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelaxedQueryItems(query=");
            sb2.append(this.query);
            sb2.append(", items=");
            return x.j(sb2, this.items, ')');
        }
    }

    public ProductResultSpa(ProductAggregations productAggregations, z zVar, List<ProductItem> list, @NotNull List<String> relaxedQueries, @NotNull List<RelaxedQueryItems> relaxedQueryItems) {
        Intrinsics.checkNotNullParameter(relaxedQueries, "relaxedQueries");
        Intrinsics.checkNotNullParameter(relaxedQueryItems, "relaxedQueryItems");
        this.aggregations = productAggregations;
        this.pagination = zVar;
        this.items = list;
        this.relaxedQueries = relaxedQueries;
        this.relaxedQueryItems = relaxedQueryItems;
    }

    public static /* synthetic */ ProductResultSpa copy$default(ProductResultSpa productResultSpa, ProductAggregations productAggregations, z zVar, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            productAggregations = productResultSpa.aggregations;
        }
        if ((i10 & 2) != 0) {
            zVar = productResultSpa.pagination;
        }
        z zVar2 = zVar;
        if ((i10 & 4) != 0) {
            list = productResultSpa.items;
        }
        List list4 = list;
        if ((i10 & 8) != 0) {
            list2 = productResultSpa.relaxedQueries;
        }
        List list5 = list2;
        if ((i10 & 16) != 0) {
            list3 = productResultSpa.relaxedQueryItems;
        }
        return productResultSpa.copy(productAggregations, zVar2, list4, list5, list3);
    }

    public final ProductAggregations component1() {
        return this.aggregations;
    }

    public final z component2() {
        return this.pagination;
    }

    public final List<ProductItem> component3() {
        return this.items;
    }

    @NotNull
    public final List<String> component4() {
        return this.relaxedQueries;
    }

    @NotNull
    public final List<RelaxedQueryItems> component5() {
        return this.relaxedQueryItems;
    }

    @NotNull
    public final ProductResultSpa copy(ProductAggregations productAggregations, z zVar, List<ProductItem> list, @NotNull List<String> relaxedQueries, @NotNull List<RelaxedQueryItems> relaxedQueryItems) {
        Intrinsics.checkNotNullParameter(relaxedQueries, "relaxedQueries");
        Intrinsics.checkNotNullParameter(relaxedQueryItems, "relaxedQueryItems");
        return new ProductResultSpa(productAggregations, zVar, list, relaxedQueries, relaxedQueryItems);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductResultSpa)) {
            return false;
        }
        ProductResultSpa productResultSpa = (ProductResultSpa) obj;
        if (Intrinsics.a(this.aggregations, productResultSpa.aggregations) && Intrinsics.a(this.pagination, productResultSpa.pagination) && Intrinsics.a(this.items, productResultSpa.items) && Intrinsics.a(this.relaxedQueries, productResultSpa.relaxedQueries) && Intrinsics.a(this.relaxedQueryItems, productResultSpa.relaxedQueryItems)) {
            return true;
        }
        return false;
    }

    public final ProductAggregations getAggregations() {
        return this.aggregations;
    }

    public final List<ProductItem> getItems() {
        return this.items;
    }

    public final z getPagination() {
        return this.pagination;
    }

    @NotNull
    public final List<String> getRelaxedQueries() {
        return this.relaxedQueries;
    }

    @NotNull
    public final List<RelaxedQueryItems> getRelaxedQueryItems() {
        return this.relaxedQueryItems;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        ProductAggregations productAggregations = this.aggregations;
        int i10 = 0;
        if (productAggregations == null) {
            hashCode = 0;
        } else {
            hashCode = productAggregations.hashCode();
        }
        int i11 = hashCode * 31;
        z zVar = this.pagination;
        if (zVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = zVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<ProductItem> list = this.items;
        if (list != null) {
            i10 = list.hashCode();
        }
        return this.relaxedQueryItems.hashCode() + p.c(this.relaxedQueries, (i12 + i10) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductResultSpa(aggregations=");
        sb2.append(this.aggregations);
        sb2.append(", pagination=");
        sb2.append(this.pagination);
        sb2.append(", items=");
        sb2.append(this.items);
        sb2.append(", relaxedQueries=");
        sb2.append(this.relaxedQueries);
        sb2.append(", relaxedQueryItems=");
        return x.j(sb2, this.relaxedQueryItems, ')');
    }
}
