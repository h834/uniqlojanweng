package e8;

import com.fastretailing.data.inventory.entity.StoreInventoryStockStatusV2;
import com.fastretailing.data.inventory.entity.StoreInventoryV2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zr.k0;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class k<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<String> f12613a;

    public k(List<String> list) {
        this.f12613a = list;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        StoreInventoryV2 storeInventory = (StoreInventoryV2) obj;
        Intrinsics.checkNotNullParameter(storeInventory, "storeInventory");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Map<String, StoreInventoryStockStatusV2>> result = storeInventory.getResult();
        if (result != null) {
            ArrayList arrayList = new ArrayList(result.size());
            for (Map.Entry<String, Map<String, StoreInventoryStockStatusV2>> entry : result.entrySet()) {
                Map<String, StoreInventoryStockStatusV2> value = entry.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, StoreInventoryStockStatusV2> entry2 : value.entrySet()) {
                    if (this.f12613a.contains(entry2.getKey())) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    arrayList2.add((Map) linkedHashMap.put(entry.getKey(), k0.b(new Pair(entry3.getKey(), entry3.getValue()))));
                }
                arrayList.add(arrayList2);
            }
        }
        return new StoreInventoryV2(storeInventory.getStatus(), linkedHashMap);
    }
}
