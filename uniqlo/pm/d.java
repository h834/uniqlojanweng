package pm;

import com.fastretailing.data.store.entity.StoreAreaItem;
import com.fastretailing.data.store.entity.StoreAreaResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreAreaMapper.kt */
/* loaded from: classes2.dex */
public final class d implements w7.x<qm.d, StoreAreaResult> {
    @NotNull
    public static qm.d d(@NotNull StoreAreaResult entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<StoreAreaItem> items = entity.getItems();
        if (items == null) {
            items = zr.b0.f39229a;
        }
        List<StoreAreaItem> list = items;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (StoreAreaItem storeAreaItem : list) {
            arrayList.add(new qm.e(storeAreaItem.getAreaCode(), storeAreaItem.getAreaName()));
        }
        return new qm.d(arrayList);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ qm.d a(StoreAreaResult storeAreaResult) {
        return d(storeAreaResult);
    }

    @Override // w7.x
    @NotNull
    public final List<qm.d> b(@NotNull List<? extends StoreAreaResult> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends StoreAreaResult> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((StoreAreaResult) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        StoreAreaResult entity = (StoreAreaResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(d(entity));
    }
}
