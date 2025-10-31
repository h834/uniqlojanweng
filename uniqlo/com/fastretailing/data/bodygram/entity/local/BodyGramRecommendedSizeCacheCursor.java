package com.fastretailing.data.bodygram.entity.local;

import com.fastretailing.data.bodygram.entity.local.a;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* loaded from: classes.dex */
public final class BodyGramRecommendedSizeCacheCursor extends Cursor<BodyGramRecommendedSizeCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final a.C0100a f7965a = com.fastretailing.data.bodygram.entity.local.a.f7969b;

    /* renamed from: b, reason: collision with root package name */
    public static final int f7966b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f7967c;

    /* loaded from: classes.dex */
    public static final class a implements vp.a<BodyGramRecommendedSizeCache> {
        @Override // vp.a
        public final Cursor<BodyGramRecommendedSizeCache> createCursor(Transaction transaction, long j10, BoxStore boxStore) {
            return new BodyGramRecommendedSizeCacheCursor(transaction, j10, boxStore);
        }
    }

    static {
        a aVar = com.fastretailing.data.bodygram.entity.local.a.f7968a;
        f7966b = 4;
        a aVar2 = com.fastretailing.data.bodygram.entity.local.a.f7968a;
        f7967c = 3;
    }

    public BodyGramRecommendedSizeCacheCursor(Transaction transaction, long j10, BoxStore boxStore) {
        super(transaction, j10, com.fastretailing.data.bodygram.entity.local.a.f7970c, boxStore);
    }

    @Override // io.objectbox.Cursor
    public final long getId(BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache) {
        f7965a.getClass();
        return bodyGramRecommendedSizeCache.a();
    }

    @Override // io.objectbox.Cursor
    public final long put(BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache) {
        int i10;
        BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache2 = bodyGramRecommendedSizeCache;
        String b9 = bodyGramRecommendedSizeCache2.b();
        int i11 = 0;
        if (b9 != null) {
            i10 = f7966b;
        } else {
            i10 = 0;
        }
        String c10 = bodyGramRecommendedSizeCache2.c();
        if (c10 != null) {
            i11 = f7967c;
        }
        long collect313311 = Cursor.collect313311(this.cursor, bodyGramRecommendedSizeCache2.a(), 3, i10, b9, i11, c10, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        bodyGramRecommendedSizeCache2.d(collect313311);
        return collect313311;
    }
}
