package com.fastretailing.data.bodygram.entity;

import com.fastretailing.data.bodygram.entity.local.BodyGramRecommendedSizeCache;
import io.objectbox.a;
import io.objectbox.query.QueryBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BodygramLocalImpl.kt */
@Metadata
/* loaded from: classes.dex */
public final class BodygramLocalImpl implements BodygramLocal {

    @NotNull
    private final a<BodyGramRecommendedSizeCache> bodyGramBox;

    public BodygramLocalImpl(@NotNull a<BodyGramRecommendedSizeCache> bodyGramBox) {
        Intrinsics.checkNotNullParameter(bodyGramBox, "bodyGramBox");
        this.bodyGramBox = bodyGramBox;
    }

    @Override // com.fastretailing.data.bodygram.entity.BodygramLocal
    public void clearRecommendedSizes() {
        this.bodyGramBox.m();
    }

    @Override // com.fastretailing.data.bodygram.entity.BodygramLocal
    public BodyGramRecommendedSizeCache getRecommendedSize(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        QueryBuilder<BodyGramRecommendedSizeCache> i10 = this.bodyGramBox.i();
        i10.e(com.fastretailing.data.bodygram.entity.local.a.f7971d, productId, QueryBuilder.b.CASE_INSENSITIVE);
        i10.c(QueryBuilder.a.AND);
        i10.l(com.fastretailing.data.bodygram.entity.local.a.f7972e);
        return i10.a().d0();
    }

    @Override // com.fastretailing.data.bodygram.entity.BodygramLocal
    public void saveRecommendedSize(@NotNull BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache) {
        Intrinsics.checkNotNullParameter(bodyGramRecommendedSizeCache, "bodyGramRecommendedSizeCache");
        if (bodyGramRecommendedSizeCache.c() != null) {
            this.bodyGramBox.g(bodyGramRecommendedSizeCache);
        }
    }
}
