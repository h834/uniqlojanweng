package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRecommendationResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductRecommendationResult {

    @b("general")
    private final ProductItemResult general;

    @b("history")
    private final ProductItemResult history;

    @b("ranking")
    private final ProductItemResult ranking;

    /* compiled from: ProductRecommendationResult.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class ProductItemResult {

        @b("items")
        private final List<RecommendedResponseV1> items;

        @b("title")
        private final String title;

        public ProductItemResult(String str, List<RecommendedResponseV1> list) {
            this.title = str;
            this.items = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductItemResult copy$default(ProductItemResult productItemResult, String str, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = productItemResult.title;
            }
            if ((i10 & 2) != 0) {
                list = productItemResult.items;
            }
            return productItemResult.copy(str, list);
        }

        public final String component1() {
            return this.title;
        }

        public final List<RecommendedResponseV1> component2() {
            return this.items;
        }

        @NotNull
        public final ProductItemResult copy(String str, List<RecommendedResponseV1> list) {
            return new ProductItemResult(str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProductItemResult)) {
                return false;
            }
            ProductItemResult productItemResult = (ProductItemResult) obj;
            if (Intrinsics.a(this.title, productItemResult.title) && Intrinsics.a(this.items, productItemResult.items)) {
                return true;
            }
            return false;
        }

        public final List<RecommendedResponseV1> getItems() {
            return this.items;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int hashCode;
            String str = this.title;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            List<RecommendedResponseV1> list = this.items;
            if (list != null) {
                i10 = list.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ProductItemResult(title=");
            sb2.append(this.title);
            sb2.append(", items=");
            return x.j(sb2, this.items, ')');
        }
    }

    public ProductRecommendationResult(ProductItemResult productItemResult, ProductItemResult productItemResult2, ProductItemResult productItemResult3) {
        this.general = productItemResult;
        this.ranking = productItemResult2;
        this.history = productItemResult3;
    }

    public static /* synthetic */ ProductRecommendationResult copy$default(ProductRecommendationResult productRecommendationResult, ProductItemResult productItemResult, ProductItemResult productItemResult2, ProductItemResult productItemResult3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            productItemResult = productRecommendationResult.general;
        }
        if ((i10 & 2) != 0) {
            productItemResult2 = productRecommendationResult.ranking;
        }
        if ((i10 & 4) != 0) {
            productItemResult3 = productRecommendationResult.history;
        }
        return productRecommendationResult.copy(productItemResult, productItemResult2, productItemResult3);
    }

    public final ProductItemResult component1() {
        return this.general;
    }

    public final ProductItemResult component2() {
        return this.ranking;
    }

    public final ProductItemResult component3() {
        return this.history;
    }

    @NotNull
    public final ProductRecommendationResult copy(ProductItemResult productItemResult, ProductItemResult productItemResult2, ProductItemResult productItemResult3) {
        return new ProductRecommendationResult(productItemResult, productItemResult2, productItemResult3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductRecommendationResult)) {
            return false;
        }
        ProductRecommendationResult productRecommendationResult = (ProductRecommendationResult) obj;
        if (Intrinsics.a(this.general, productRecommendationResult.general) && Intrinsics.a(this.ranking, productRecommendationResult.ranking) && Intrinsics.a(this.history, productRecommendationResult.history)) {
            return true;
        }
        return false;
    }

    public final ProductItemResult getGeneral() {
        return this.general;
    }

    public final ProductItemResult getHistory() {
        return this.history;
    }

    public final ProductItemResult getRanking() {
        return this.ranking;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        ProductItemResult productItemResult = this.general;
        int i10 = 0;
        if (productItemResult == null) {
            hashCode = 0;
        } else {
            hashCode = productItemResult.hashCode();
        }
        int i11 = hashCode * 31;
        ProductItemResult productItemResult2 = this.ranking;
        if (productItemResult2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = productItemResult2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        ProductItemResult productItemResult3 = this.history;
        if (productItemResult3 != null) {
            i10 = productItemResult3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductRecommendationResult(general=" + this.general + ", ranking=" + this.ranking + ", history=" + this.history + ')';
    }
}
