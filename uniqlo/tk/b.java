package tk;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStock;
import com.fastretailing.data.search.entity.StockStatus;
import gk.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.q;

/* compiled from: InventoryL2sMapperV2.kt */
/* loaded from: classes2.dex */
public final class b implements x<uk.a, SPAResponseT<Map<String, ? extends ProductStock>>> {
    @NotNull
    public static uk.a d(@NotNull SPAResponseT entity) {
        r rVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) entity.getResult();
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ProductStock productStock = (ProductStock) entry.getValue();
                StockStatus stockStatus = productStock.getStockStatus();
                String transitStatus = productStock.getTransitStatus();
                if (stockStatus == StockStatus.IN_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                    rVar = r.IN_STOCK;
                } else if (stockStatus == StockStatus.OUT_OF_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                    rVar = r.OUT_OF_STOCK;
                } else if (stockStatus == StockStatus.LOW_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                    rVar = r.LOW_STOCK;
                } else if (Intrinsics.a(transitStatus, "MAY_TRANSIT")) {
                    rVar = r.BACK_ORDER_MAY_TRANSIT;
                } else if (Intrinsics.a(transitStatus, "WILL_TRANSIT")) {
                    rVar = r.BACK_ORDER_WILL_TRANSIT;
                } else {
                    rVar = r.OUT_OF_STOCK;
                }
                linkedHashMap.put(key, new uk.b(productStock.getQuantity(), rVar, productStock.getPreOrderEffectiveTime(), productStock.getBackInStock()));
                arrayList.add(Unit.f21786a);
            }
        }
        return new uk.a(linkedHashMap);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ uk.a a(SPAResponseT<Map<String, ? extends ProductStock>> sPAResponseT) {
        return d(sPAResponseT);
    }

    @Override // w7.x
    @NotNull
    public final List<uk.a> b(@NotNull List<? extends SPAResponseT<Map<String, ? extends ProductStock>>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends SPAResponseT<Map<String, ? extends ProductStock>>> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((SPAResponseT) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
