package com.fastretailing.data.bodygram.entity.local;

import io.objectbox.annotation.Entity;
import kotlin.Metadata;

/* compiled from: BodyGramRecommendedSizeCache.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class BodyGramRecommendedSizeCache {

    /* renamed from: id, reason: collision with root package name */
    private long f7964id;
    private String productId;
    private String recommendedSize;

    public final long a() {
        return this.f7964id;
    }

    public final String b() {
        return this.productId;
    }

    public final String c() {
        return this.recommendedSize;
    }

    public final void d(long j10) {
        this.f7964id = j10;
    }

    public final void e(String str) {
        this.productId = str;
    }

    public final void f(String str) {
        this.recommendedSize = str;
    }
}
