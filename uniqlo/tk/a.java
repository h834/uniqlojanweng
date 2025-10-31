package tk;

import com.fastretailing.data.inventory.entity.EcInventory;
import com.fastretailing.data.inventory.entity.Inventory;
import com.fastretailing.data.inventory.entity.InventoryStockStatus;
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

/* compiled from: InventoryL2sMapperV1.kt */
/* loaded from: classes2.dex */
public final class a implements x<uk.a, Inventory> {
    @NotNull
    public static uk.a d(@NotNull Inventory entity) {
        r rVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, EcInventory> result = entity.getResult();
        if (result != null) {
            ArrayList arrayList = new ArrayList(result.size());
            for (Map.Entry<String, EcInventory> entry : result.entrySet()) {
                String key = entry.getKey();
                EcInventory value = entry.getValue();
                InventoryStockStatus stockStatus = value.getStockStatus();
                String transitStatus = value.getTransitStatus();
                if (transitStatus == null) {
                    transitStatus = "NO_TRANSIT";
                }
                if (value.getPreOrderEffectiveTime() != null) {
                    rVar = r.PRE_ORDER;
                } else if (stockStatus == InventoryStockStatus.IN_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                    rVar = r.IN_STOCK;
                } else if (stockStatus == InventoryStockStatus.OUT_OF_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                    rVar = r.OUT_OF_STOCK;
                } else if (stockStatus == InventoryStockStatus.LOW_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                    rVar = r.LOW_STOCK;
                } else if (Intrinsics.a(transitStatus, "MAY_TRANSIT")) {
                    rVar = r.BACK_ORDER_MAY_TRANSIT;
                } else if (Intrinsics.a(transitStatus, "WILL_TRANSIT")) {
                    rVar = r.BACK_ORDER_WILL_TRANSIT;
                } else {
                    rVar = r.OUT_OF_STOCK;
                }
                linkedHashMap.put(key, new uk.b(value.getStockQuantity(), rVar, value.getPreOrderEffectiveTime(), value.getBackInStock()));
                arrayList.add(Unit.f21786a);
            }
        }
        return new uk.a(linkedHashMap);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ uk.a a(Inventory inventory) {
        return d(inventory);
    }

    @Override // w7.x
    @NotNull
    public final List<uk.a> b(@NotNull List<? extends Inventory> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends Inventory> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((Inventory) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Inventory entity = (Inventory) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
