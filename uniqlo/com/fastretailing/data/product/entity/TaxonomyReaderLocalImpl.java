package com.fastretailing.data.product.entity;

import aj.t;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import jh.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaxonomyReaderLocalImpl.kt */
@Metadata
/* loaded from: classes.dex */
public final class TaxonomyReaderLocalImpl implements TaxonomyReaderLocal {

    @NotNull
    private final h gson;

    @NotNull
    private final File taxonomyTreeFile;

    public TaxonomyReaderLocalImpl(@NotNull File taxonomyTreeFile, @NotNull h gson) {
        Intrinsics.checkNotNullParameter(taxonomyTreeFile, "taxonomyTreeFile");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.taxonomyTreeFile = taxonomyTreeFile;
        this.gson = gson;
    }

    @Override // com.fastretailing.data.product.entity.TaxonomyReaderLocal
    @NotNull
    public ProductTaxonomyResult readTaxonomyTree() {
        if (this.taxonomyTreeFile.exists()) {
            FileReader fileReader = new FileReader(this.taxonomyTreeFile);
            try {
                ProductTaxonomyResult productTaxonomyResult = (ProductTaxonomyResult) this.gson.b(fileReader, ProductTaxonomyResult.class);
                t.F(fileReader, null);
                Intrinsics.c(productTaxonomyResult);
                return productTaxonomyResult;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    t.F(fileReader, th2);
                    throw th3;
                }
            }
        }
        return new ProductTaxonomyResult(null, null, null, null);
    }

    @Override // com.fastretailing.data.product.entity.TaxonomyReaderLocal
    public boolean writeTaxonomyTree(@NotNull ProductTaxonomyResult tree) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        try {
            FileWriter fileWriter = new FileWriter(this.taxonomyTreeFile, false);
            try {
                this.gson.k(tree, fileWriter);
                Unit unit = Unit.f21786a;
                t.F(fileWriter, null);
                return true;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }
}
