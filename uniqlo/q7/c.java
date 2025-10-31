package q7;

import com.fastretailing.data.bodygram.entity.BodyGramProductInfo;
import com.fastretailing.data.bodygram.entity.BodygramLocal;
import com.fastretailing.data.bodygram.entity.EstimationToken;
import com.fastretailing.data.bodygram.entity.GarmentSupportResponse;
import com.fastretailing.data.bodygram.entity.GetGarmentSupportRequest;
import com.fastretailing.data.bodygram.entity.GetRecommendedSizeRequest;
import com.fastretailing.data.bodygram.entity.ProductInfo;
import com.fastretailing.data.bodygram.entity.RecommendedSizeResponse;
import com.fastretailing.data.bodygram.entity.local.BodyGramRecommendedSizeCache;
import hr.f0;
import ir.f;
import ir.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;
import wq.m;
import yq.e;
import yq.j;

/* compiled from: BodygramMySizeAssistDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c<GarmentSupportT> implements q7.a<GarmentSupportT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f28167a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final BodygramLocal f28168b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<GarmentSupportT, GarmentSupportResponse> f28169c;

    /* compiled from: BodygramMySizeAssistDataManagerImpl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f28170a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c<GarmentSupportT> f28171b;

        public a(String str, c<GarmentSupportT> cVar) {
            this.f28170a = str;
            this.f28171b = cVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            String str;
            RecommendedSizeResponse it = (RecommendedSizeResponse) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            RecommendedSizeResponse.Recommendation recommendation = it.getRecommendation();
            String productId = this.f28170a;
            Intrinsics.checkNotNullParameter(productId, "productId");
            if (recommendation != null) {
                str = recommendation.getRecommendedSize();
            } else {
                str = null;
            }
            BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache = new BodyGramRecommendedSizeCache();
            bodyGramRecommendedSizeCache.f(str);
            bodyGramRecommendedSizeCache.e(productId);
            this.f28171b.f28168b.saveRecommendedSize(bodyGramRecommendedSizeCache);
        }
    }

    /* compiled from: BodygramMySizeAssistDataManagerImpl.kt */
    /* loaded from: classes.dex */
    public static final class b<T, R> implements j {

        /* renamed from: a, reason: collision with root package name */
        public static final b<T, R> f28172a = new b<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            RecommendedSizeResponse it = (RecommendedSizeResponse) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getRecommendation().getRecommendedSize();
        }
    }

    public c(@NotNull d bodygramRemote, @NotNull BodygramLocal bodygramLocal, @NotNull x<GarmentSupportT, GarmentSupportResponse> garmentSupportMapper) {
        Intrinsics.checkNotNullParameter(bodygramRemote, "bodygramRemote");
        Intrinsics.checkNotNullParameter(bodygramLocal, "bodygramLocal");
        Intrinsics.checkNotNullParameter(garmentSupportMapper, "garmentSupportMapper");
        this.f28167a = bodygramRemote;
        this.f28168b = bodygramLocal;
        this.f28169c = garmentSupportMapper;
    }

    @Override // q7.a
    public final void W() {
        this.f28168b.clearRecommendedSizes();
    }

    @Override // q7.a
    @NotNull
    public final f0 X(@NotNull String clientKey, @NotNull String brandId, @NotNull String productId) {
        ag.x.l(clientKey, "clientKey", brandId, "brandId", productId, "productId");
        d dVar = this.f28167a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        m l10 = s.d(dVar.f28173a.b(new GetGarmentSupportRequest(clientKey, new BodyGramProductInfo(new ProductInfo(brandId, productId)))), dVar.f28174b).l();
        q7.b bVar = new q7.b(this);
        l10.getClass();
        f0 f0Var = new f0(l10, bVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // q7.a
    @NotNull
    public final wq.j<String> Y(@NotNull String estimationToken, @NotNull String clientKey, @NotNull String brandId, @NotNull String productId) {
        String str;
        a0.a.t(estimationToken, "estimationToken", clientKey, "clientKey", brandId, "brandId", productId, "productId");
        BodyGramRecommendedSizeCache recommendedSize = this.f28168b.getRecommendedSize(productId);
        if (recommendedSize != null) {
            str = recommendedSize.c();
        } else {
            str = null;
        }
        if (str != null) {
            String c10 = recommendedSize.c();
            Intrinsics.c(c10);
            return wq.j.p(c10);
        }
        d dVar = this.f28167a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(estimationToken, "estimationToken");
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        wq.j l10 = new n(new f(s.d(dVar.f28173a.a(new GetRecommendedSizeRequest(clientKey, new EstimationToken(estimationToken), new BodyGramProductInfo(new ProductInfo(brandId, productId)))), dVar.f28174b), new a(productId, this)), b.f28172a).l();
        Intrinsics.c(l10);
        return l10;
    }

    @Override // q7.a
    public final void saveRecommendedSize(@NotNull BodyGramRecommendedSizeCache bodyGramRecommendedSizeCache) {
        Intrinsics.checkNotNullParameter(bodyGramRecommendedSizeCache, "bodyGramRecommendedSizeCache");
        this.f28168b.saveRecommendedSize(bodyGramRecommendedSizeCache);
    }
}
