package tk;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStock;
import com.fastretailing.data.search.entity.StockStatus;
import gk.x;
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

/* compiled from: ProductStoreInventoryMapperV2.kt */
/* loaded from: classes2.dex */
public final class e implements x<uk.d, SPAResponseT<Map<String, ? extends ProductStock>>> {
    @NotNull
    public static uk.d d(@NotNull SPAResponseT entity) {
        boolean z10;
        Integer num;
        Intrinsics.checkNotNullParameter(entity, "entity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) entity.getResult();
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ProductStock productStock = (ProductStock) entry.getValue();
                Boolean storePurchaseFlag = productStock.getStorePurchaseFlag();
                boolean z11 = false;
                if (storePurchaseFlag != null) {
                    z10 = storePurchaseFlag.booleanValue();
                } else {
                    z10 = false;
                }
                x.a aVar = gk.x.Companion;
                StockStatus storeStockStatus = productStock.getStoreStockStatus();
                if (storeStockStatus != null) {
                    num = Integer.valueOf(storeStockStatus.getRawValue());
                } else {
                    num = null;
                }
                aVar.getClass();
                gk.x a10 = x.a.a(num);
                Boolean disableSizeChip = productStock.getDisableSizeChip();
                if (disableSizeChip != null) {
                    z11 = disableSizeChip.booleanValue();
                }
                linkedHashMap.put(key, new uk.c(z10, a10, z11));
                arrayList.add(Unit.f21786a);
            }
        }
        return new uk.d(linkedHashMap);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ uk.d a(SPAResponseT<Map<String, ? extends ProductStock>> sPAResponseT) {
        return d(sPAResponseT);
    }

    @Override // w7.x
    @NotNull
    public final List<uk.d> b(@NotNull List<? extends SPAResponseT<Map<String, ? extends ProductStock>>> entities) {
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
