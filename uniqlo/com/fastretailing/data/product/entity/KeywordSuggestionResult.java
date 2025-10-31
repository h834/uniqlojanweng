package com.fastretailing.data.product.entity;

import a2.p;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestionResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class KeywordSuggestionResult {

    @b("categories")
    @NotNull
    private final List<CategoryResult> categories;

    @b("features")
    @NotNull
    private final List<FeaturesResult> features;

    @b("keywords")
    @NotNull
    private final List<KeywordsResult> keywords;

    public KeywordSuggestionResult(@NotNull List<KeywordsResult> keywords, @NotNull List<FeaturesResult> features, @NotNull List<CategoryResult> categories) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.keywords = keywords;
        this.features = features;
        this.categories = categories;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeywordSuggestionResult copy$default(KeywordSuggestionResult keywordSuggestionResult, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = keywordSuggestionResult.keywords;
        }
        if ((i10 & 2) != 0) {
            list2 = keywordSuggestionResult.features;
        }
        if ((i10 & 4) != 0) {
            list3 = keywordSuggestionResult.categories;
        }
        return keywordSuggestionResult.copy(list, list2, list3);
    }

    @NotNull
    public final List<KeywordsResult> component1() {
        return this.keywords;
    }

    @NotNull
    public final List<FeaturesResult> component2() {
        return this.features;
    }

    @NotNull
    public final List<CategoryResult> component3() {
        return this.categories;
    }

    @NotNull
    public final KeywordSuggestionResult copy(@NotNull List<KeywordsResult> keywords, @NotNull List<FeaturesResult> features, @NotNull List<CategoryResult> categories) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new KeywordSuggestionResult(keywords, features, categories);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordSuggestionResult)) {
            return false;
        }
        KeywordSuggestionResult keywordSuggestionResult = (KeywordSuggestionResult) obj;
        if (Intrinsics.a(this.keywords, keywordSuggestionResult.keywords) && Intrinsics.a(this.features, keywordSuggestionResult.features) && Intrinsics.a(this.categories, keywordSuggestionResult.categories)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CategoryResult> getCategories() {
        return this.categories;
    }

    @NotNull
    public final List<FeaturesResult> getFeatures() {
        return this.features;
    }

    @NotNull
    public final List<KeywordsResult> getKeywords() {
        return this.keywords;
    }

    public int hashCode() {
        return this.categories.hashCode() + p.c(this.features, this.keywords.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("KeywordSuggestionResult(keywords=");
        sb2.append(this.keywords);
        sb2.append(", features=");
        sb2.append(this.features);
        sb2.append(", categories=");
        return x.j(sb2, this.categories, ')');
    }
}
