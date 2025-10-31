package com.fastretailing.data.product.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaxonomyReaderLocal.kt */
@Metadata
/* loaded from: classes.dex */
public interface TaxonomyReaderLocal {
    @NotNull
    ProductTaxonomyResult readTaxonomyTree();

    boolean writeTaxonomyTree(@NotNull ProductTaxonomyResult productTaxonomyResult);
}
