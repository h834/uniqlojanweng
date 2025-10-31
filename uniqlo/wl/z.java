package wl;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductRecommendationResult;
import com.fastretailing.data.product.entity.RecommendedResponseV1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRecommendationMapper.kt */
/* loaded from: classes2.dex */
public final class z implements w7.x<am.f, SPAResponseT<ProductRecommendationResult>> {
    @Override // w7.x
    public final am.f a(SPAResponseT<ProductRecommendationResult> sPAResponseT) {
        List<RecommendedResponseV1> list;
        String str;
        ProductRecommendationResult.ProductItemResult general;
        ProductRecommendationResult.ProductItemResult general2;
        ProductRecommendationResult.ProductItemResult general3;
        SPAResponseT<ProductRecommendationResult> entity = sPAResponseT;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ProductRecommendationResult result = entity.getResult();
        List<RecommendedResponseV1> list2 = null;
        if (result != null && (general3 = result.getGeneral()) != null) {
            list = general3.getItems();
        } else {
            list = null;
        }
        if (list == null) {
            list = zr.b0.f39229a;
        }
        int size = list.size();
        ProductRecommendationResult result2 = entity.getResult();
        if (result2 != null && (general2 = result2.getGeneral()) != null) {
            str = general2.getTitle();
        } else {
            str = null;
        }
        ProductRecommendationResult result3 = entity.getResult();
        if (result3 != null && (general = result3.getGeneral()) != null) {
            list2 = general.getItems();
        }
        if (list2 == null) {
            list2 = zr.b0.f39229a;
        }
        return new am.f(g2.a(list2), Integer.valueOf(size), str, (am.e) null, (List) null, (List) null, 112);
    }

    @Override // w7.x
    @NotNull
    public final List<am.f> b(@NotNull List<? extends SPAResponseT<ProductRecommendationResult>> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
