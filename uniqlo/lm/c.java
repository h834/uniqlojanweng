package lm;

import com.fastretailing.data.storebasket.entity.CurrencyEntity;
import com.fastretailing.data.storebasket.entity.L2StoreBasketOrderSummaryEntity;
import com.fastretailing.data.storebasket.entity.L2StoreBasketOrderSummaryEntryEntity;
import com.fastretailing.data.storebasket.entity.L2StoreBasketResult;
import com.fastretailing.data.storebasket.entity.L2StoreBaskets;
import com.fastretailing.data.storebasket.entity.PriceEntity;
import com.fastretailing.data.storebasket.entity.StoreInfoEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mm.d;
import mm.e;
import mm.f;
import mm.g;
import mm.h;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;
import zr.q;

/* compiled from: L2StoreBasketsResultMapper.kt */
/* loaded from: classes2.dex */
public final class c implements x<f, L2StoreBaskets> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final f a(L2StoreBaskets l2StoreBaskets) {
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        mm.c cVar;
        h hVar;
        L2StoreBaskets entity = l2StoreBaskets;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<L2StoreBasketResult> result = entity.getResult();
        b0 b0Var = null;
        if (result != null) {
            List<L2StoreBasketResult> list = result;
            ArrayList arrayList = new ArrayList(q.i(list));
            for (L2StoreBasketResult l2StoreBasketResult : list) {
                String id2 = l2StoreBasketResult.getId();
                String etag = l2StoreBasketResult.getEtag();
                L2StoreBasketOrderSummaryEntity orderSummary = l2StoreBasketResult.getOrderSummary();
                if (orderSummary == null) {
                    cVar = null;
                } else {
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
                }
                String taxPolicy = l2StoreBasketResult.getTaxPolicy();
                String purchasePriorityStock = l2StoreBasketResult.getPurchasePriorityStock();
                StoreInfoEntity pickUpStore = l2StoreBasketResult.getPickUpStore();
                if (pickUpStore == null) {
                    hVar = null;
                } else {
                    hVar = new h(pickUpStore.getId(), pickUpStore.getName(), pickUpStore.getG1ImsStoreId6());
                }
                arrayList.add(new e(id2, etag, cVar, taxPolicy, purchasePriorityStock, hVar));
            }
            b0Var = arrayList;
        }
        if (b0Var == null) {
            b0Var = b0.f39229a;
        }
        return new f(b0Var);
    }

    @Override // w7.x
    @NotNull
    public final List<f> b(@NotNull List<? extends L2StoreBaskets> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        L2StoreBaskets entity = (L2StoreBaskets) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    public final d d(L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity) {
        PriceEntity price = l2StoreBasketOrderSummaryEntryEntity.getPrice();
        CurrencyEntity currency = price.getCurrency();
        return new d(new g(new mm.b(currency.getCode(), currency.getSymbol()), price.getValue()), l2StoreBasketOrderSummaryEntryEntity.getLabel());
    }
}
