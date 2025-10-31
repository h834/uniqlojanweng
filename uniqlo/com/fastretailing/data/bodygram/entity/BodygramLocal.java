package com.fastretailing.data.bodygram.entity;

import com.fastretailing.data.bodygram.entity.local.BodyGramRecommendedSizeCache;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BodygramLocal.kt */
@Metadata
/* loaded from: classes.dex */
public interface BodygramLocal {
    void clearRecommendedSizes();

    BodyGramRecommendedSizeCache getRecommendedSize(@NotNull String str);

    void saveRecommendedSize(@NotNull BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache);
}
