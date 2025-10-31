package tk;

import com.fastretailing.data.inventory.entity.StoreInventoryStockStatusV2;
import com.fastretailing.data.inventory.entity.StoreInventoryV2;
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

/* compiled from: InventoryStoresMapperV2.kt */
/* loaded from: classes2.dex */
public final class d implements x<uk.d, StoreInventoryV2> {
    @NotNull
    public static uk.d d(@NotNull StoreInventoryV2 entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Map<String, StoreInventoryStockStatusV2>> result = entity.getResult();
        if (result != null) {
            ArrayList arrayList = new ArrayList(result.size());
            for (Map.Entry<String, Map<String, StoreInventoryStockStatusV2>> entry : result.entrySet()) {
                Map<String, StoreInventoryStockStatusV2> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList(value.size());
                for (Map.Entry<String, StoreInventoryStockStatusV2> entry2 : value.entrySet()) {
                    String key = entry.getKey();
                    StoreInventoryStockStatusV2 value2 = entry2.getValue();
                    boolean storePurchaseFlag = value2.getStorePurchaseFlag();
                    x.a aVar = gk.x.Companion;
                    Integer valueOf = Integer.valueOf(value2.getStockStatus().getRawValue());
                    aVar.getClass();
                    linkedHashMap.put(key, new uk.c(storePurchaseFlag, x.a.a(valueOf), false));
                    arrayList2.add(Unit.f21786a);
                }
                arrayList.add(arrayList2);
            }
        }
        return new uk.d(linkedHashMap);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ uk.d a(StoreInventoryV2 storeInventoryV2) {
        return d(storeInventoryV2);
    }

    @Override // w7.x
    @NotNull
    public final List<uk.d> b(@NotNull List<? extends StoreInventoryV2> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends StoreInventoryV2> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((StoreInventoryV2) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        StoreInventoryV2 entity = (StoreInventoryV2) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
