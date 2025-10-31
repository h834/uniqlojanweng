package lm;

import com.fastretailing.data.storebasket.entity.BasketProductCount;
import com.fastretailing.data.storebasket.entity.BasketProductCountItem;
import com.fastretailing.data.storebasket.entity.BasketProductCountResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: BasketProductCountMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<mm.a, BasketProductCount> {
    @Override // w7.x
    public final mm.a a(BasketProductCount basketProductCount) {
        BasketProductCountItem basketProductCountItem;
        int i10;
        int i11;
        int i12;
        Integer productsCount;
        BasketProductCount entity = basketProductCount;
        Intrinsics.checkNotNullParameter(entity, "entity");
        BasketProductCountResult result = entity.getResult();
        if (result != null) {
            basketProductCountItem = result.getBasketProductCountItem();
        } else {
            basketProductCountItem = null;
        }
        int i13 = 0;
        if (basketProductCountItem != null) {
            i10 = basketProductCountItem.getEc();
        } else {
            i10 = 0;
        }
        if (basketProductCountItem != null) {
            i11 = basketProductCountItem.getStore();
        } else {
            i11 = 0;
        }
        if (basketProductCountItem != null) {
            i12 = basketProductCountItem.getGuest();
        } else {
            i12 = 0;
        }
        BasketProductCountResult result2 = entity.getResult();
        if (result2 != null && (productsCount = result2.getProductsCount()) != null) {
            i13 = productsCount.intValue();
        }
        return new mm.a(i10, i11, i12, i13);
    }

    @Override // w7.x
    @NotNull
    public final List<mm.a> b(@NotNull List<? extends BasketProductCount> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        BasketProductCount entity = (BasketProductCount) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
