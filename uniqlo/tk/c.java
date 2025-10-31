package tk;

import com.fastretailing.data.inventory.entity.StoreInventory;
import com.fastretailing.data.inventory.entity.StoreInventoryStockStatus;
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

/* compiled from: InventoryStoresMapper.kt */
/* loaded from: classes2.dex */
public final class c implements x<uk.d, StoreInventory> {
    @NotNull
    public static uk.d d(@NotNull StoreInventory entity) {
        gk.x xVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, StoreInventoryStockStatus> result = entity.getResult();
        if (result != null) {
            ArrayList arrayList = new ArrayList(result.size());
            for (Map.Entry<String, StoreInventoryStockStatus> entry : result.entrySet()) {
                String key = entry.getKey();
                StoreInventoryStockStatus value = entry.getValue();
                boolean storeInvPurchaseAvailable = value.getStoreInvPurchaseAvailable();
                if (value.getStockStatus() != null) {
                    x.a aVar = gk.x.Companion;
                    Integer stockStatus = value.getStockStatus();
                    aVar.getClass();
                    xVar = x.a.a(stockStatus);
                } else {
                    xVar = gk.x.EMPTY;
                }
                linkedHashMap.put(key, new uk.c(storeInvPurchaseAvailable, xVar, false));
                arrayList.add(Unit.f21786a);
            }
        }
        return new uk.d(linkedHashMap);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ uk.d a(StoreInventory storeInventory) {
        return d(storeInventory);
    }

    @Override // w7.x
    @NotNull
    public final List<uk.d> b(@NotNull List<? extends StoreInventory> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends StoreInventory> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((StoreInventory) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        StoreInventory entity = (StoreInventory) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
