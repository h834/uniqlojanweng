package com.fastretailing.data.bodygram.entity.local;

import com.fastretailing.data.bodygram.entity.local.BodyGramRecommendedSizeCacheCursor;
import io.objectbox.c;
import io.objectbox.f;
import vp.b;

/* compiled from: BodyGramRecommendedSizeCache_.java */
/* loaded from: classes.dex */
public final class a implements c<BodyGramRecommendedSizeCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final BodyGramRecommendedSizeCacheCursor.a f7968a = new BodyGramRecommendedSizeCacheCursor.a();

    /* renamed from: b, reason: collision with root package name */
    public static final C0100a f7969b = new C0100a();

    /* renamed from: c, reason: collision with root package name */
    public static final a f7970c;

    /* renamed from: d, reason: collision with root package name */
    public static final f<BodyGramRecommendedSizeCache> f7971d;

    /* renamed from: e, reason: collision with root package name */
    public static final f<BodyGramRecommendedSizeCache> f7972e;

    /* renamed from: f, reason: collision with root package name */
    public static final f<BodyGramRecommendedSizeCache>[] f7973f;

    /* compiled from: BodyGramRecommendedSizeCache_.java */
    /* renamed from: com.fastretailing.data.bodygram.entity.local.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0100a implements b<BodyGramRecommendedSizeCache> {
        @Override // vp.b
        public final long getId(BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache) {
            return bodyGramRecommendedSizeCache.a();
        }
    }

    static {
        a aVar = new a();
        f7970c = aVar;
        f<BodyGramRecommendedSizeCache> fVar = new f<>(aVar, 1, "id", "id");
        f<BodyGramRecommendedSizeCache> fVar2 = new f<>(aVar, 1, 4, "productId");
        f7971d = fVar2;
        f<BodyGramRecommendedSizeCache> fVar3 = new f<>(aVar, 2, 3, "recommendedSize");
        f7972e = fVar3;
        f7973f = new f[]{fVar, fVar2, fVar3};
    }

    @Override // io.objectbox.c
    public final f<BodyGramRecommendedSizeCache>[] getAllProperties() {
        return f7973f;
    }

    @Override // io.objectbox.c
    public final vp.a<BodyGramRecommendedSizeCache> getCursorFactory() {
        return f7968a;
    }

    @Override // io.objectbox.c
    public final String getDbName() {
        return "BodyGramRecommendedSizeCache";
    }

    @Override // io.objectbox.c
    public final Class<BodyGramRecommendedSizeCache> getEntityClass() {
        return BodyGramRecommendedSizeCache.class;
    }

    @Override // io.objectbox.c
    public final int getEntityId() {
        return 14;
    }

    @Override // io.objectbox.c
    public final String getEntityName() {
        return "BodyGramRecommendedSizeCache";
    }

    @Override // io.objectbox.c
    public final b<BodyGramRecommendedSizeCache> getIdGetter() {
        return f7969b;
    }
}
