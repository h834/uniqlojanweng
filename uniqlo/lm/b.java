package lm;

import com.fastretailing.data.storebasket.entity.CurrencyEntity;
import com.fastretailing.data.storebasket.entity.L2StoreBasket;
import com.fastretailing.data.storebasket.entity.L2StoreBasketOrderSummaryEntity;
import com.fastretailing.data.storebasket.entity.L2StoreBasketOrderSummaryEntryEntity;
import com.fastretailing.data.storebasket.entity.L2StoreBasketResult;
import com.fastretailing.data.storebasket.entity.PriceEntity;
import com.fastretailing.data.storebasket.entity.StoreInfoEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mm.d;
import mm.e;
import mm.g;
import mm.h;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: L2StoreBasketResultMapper.kt */
/* loaded from: classes2.dex */
public final class b implements x<e, L2StoreBasket> {
    @Override // w7.x
    public final e a(L2StoreBasket l2StoreBasket) {
        String str;
        String str2;
        mm.c cVar;
        String str3;
        String str4;
        String str5;
        String str6;
        StoreInfoEntity pickUpStore;
        L2StoreBasketOrderSummaryEntity orderSummary;
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        L2StoreBasket entity = l2StoreBasket;
        Intrinsics.checkNotNullParameter(entity, "entity");
        L2StoreBasketResult result = entity.getResult();
        h hVar = null;
        if (result != null) {
            str = result.getId();
        } else {
            str = null;
        }
        if (result != null) {
            str2 = result.getEtag();
        } else {
            str2 = null;
        }
        if (result != null && (orderSummary = result.getOrderSummary()) != null) {
            int productsCount = orderSummary.getProductsCount();
            L2StoreBasketOrderSummaryEntryEntity itemsSubtotal = orderSummary.getItemsSubtotal();
            if (itemsSubtotal != null) {
                dVar = d(itemsSubtotal);
            } else {
                dVar = null;
            }
            L2StoreBasketOrderSummaryEntryEntity subtotal = orderSummary.getSubtotal();
            if (subtotal != null) {
                dVar2 = d(subtotal);
            } else {
                dVar2 = null;
            }
            L2StoreBasketOrderSummaryEntryEntity tax = orderSummary.getTax();
            if (tax != null) {
                dVar3 = d(tax);
            } else {
                dVar3 = null;
            }
            L2StoreBasketOrderSummaryEntryEntity total = orderSummary.getTotal();
            if (total != null) {
                dVar4 = d(total);
            } else {
                dVar4 = null;
            }
            cVar = new mm.c(productsCount, dVar, dVar2, dVar3, dVar4);
        } else {
            cVar = null;
        }
        if (result != null) {
            str3 = result.getTaxPolicy();
        } else {
            str3 = null;
        }
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        if (result != null) {
            str5 = result.getPurchasePriorityStock();
        } else {
            str5 = null;
        }
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        if (result != null && (pickUpStore = result.getPickUpStore()) != null) {
            hVar = new h(pickUpStore.getId(), pickUpStore.getName(), pickUpStore.getG1ImsStoreId6());
        }
        return new e(str, str2, cVar, str4, str6, hVar);
    }

    @Override // w7.x
    @NotNull
    public final List<e> b(@NotNull List<? extends L2StoreBasket> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        L2StoreBasket entity = (L2StoreBasket) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    public final d d(L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity) {
        PriceEntity price = l2StoreBasketOrderSummaryEntryEntity.getPrice();
        CurrencyEntity currency = price.getCurrency();
        return new d(new g(new mm.b(currency.getCode(), currency.getSymbol()), price.getValue()), l2StoreBasketOrderSummaryEntryEntity.getLabel());
    }
}
