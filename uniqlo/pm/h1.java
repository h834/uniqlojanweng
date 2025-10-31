package pm;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.search.entity.BusinessStatus;
import com.fastretailing.data.search.entity.StockStatus;
import com.fastretailing.data.store.entity.StoreStockDetail;
import com.fastretailing.data.store.entity.StoreStockDetailList;
import gk.b0;
import gk.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreStockDetailListMapper.kt */
/* loaded from: classes2.dex */
public final class h1 implements w7.x<qm.f, SPAResponseT<StoreStockDetailList>> {
    @Override // w7.x
    @NotNull
    public final List<qm.f> b(@NotNull List<? extends SPAResponseT<StoreStockDetailList>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends SPAResponseT<StoreStockDetailList>> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((SPAResponseT) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT<StoreStockDetailList> entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(a(entity));
    }

    @Override // w7.x
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final qm.f a(@NotNull SPAResponseT<StoreStockDetailList> entity) {
        int i10;
        int i11;
        int i12;
        List<StoreStockDetail> list;
        int i13;
        String str;
        gk.x xVar;
        BusinessStatus businessStatus;
        w7.z pagination;
        Integer b9;
        w7.z pagination2;
        Integer c10;
        w7.z pagination3;
        Integer d5;
        Intrinsics.checkNotNullParameter(entity, "entity");
        StoreStockDetailList result = entity.getResult();
        if (result != null && (pagination3 = result.getPagination()) != null && (d5 = pagination3.d()) != null) {
            i10 = d5.intValue();
        } else {
            i10 = 0;
        }
        StoreStockDetailList result2 = entity.getResult();
        if (result2 != null && (pagination2 = result2.getPagination()) != null && (c10 = pagination2.c()) != null) {
            i11 = c10.intValue();
        } else {
            i11 = 0;
        }
        StoreStockDetailList result3 = entity.getResult();
        if (result3 != null && (pagination = result3.getPagination()) != null && (b9 = pagination.b()) != null) {
            i12 = b9.intValue();
        } else {
            i12 = 0;
        }
        StoreStockDetailList result4 = entity.getResult();
        if (result4 != null) {
            list = result4.getItems();
        } else {
            list = null;
        }
        if (list == null) {
            list = zr.b0.f39229a;
        }
        List<StoreStockDetail> list2 = list;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        for (StoreStockDetail storeStockDetail : list2) {
            String storeName = storeStockDetail.getStoreName();
            b0.a aVar = gk.b0.Companion;
            Integer storeTypeCode = storeStockDetail.getStoreTypeCode();
            if (storeTypeCode != null) {
                i13 = storeTypeCode.intValue();
            } else {
                i13 = 0;
            }
            aVar.getClass();
            gk.b0 a10 = b0.a.a(i13);
            ArrayList arrayList2 = new ArrayList();
            Boolean menFlag = storeStockDetail.getMenFlag();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.a(menFlag, bool)) {
                arrayList2.add(gk.q.MEN);
            }
            if (Intrinsics.a(storeStockDetail.getWomenFlag(), bool)) {
                arrayList2.add(gk.q.WOMEN);
            }
            if (Intrinsics.a(storeStockDetail.getKidsFlag(), bool)) {
                arrayList2.add(gk.q.KIDS);
            }
            if (Intrinsics.a(storeStockDetail.getBabyFlag(), bool)) {
                arrayList2.add(gk.q.BABY);
            }
            if (Intrinsics.a(storeStockDetail.getMaternityFlag(), bool)) {
                arrayList2.add(gk.q.MATERNITY);
            }
            Double distance = storeStockDetail.getDistance();
            if (distance != null) {
                str = distance.toString();
            } else {
                str = null;
            }
            StockStatus stockStatus = storeStockDetail.getStockStatus();
            if (stockStatus != null) {
                x.a aVar2 = gk.x.Companion;
                Integer valueOf = Integer.valueOf(stockStatus.getRawValue());
                aVar2.getClass();
                xVar = x.a.a(valueOf);
            } else {
                xVar = null;
            }
            Boolean orderAndPickFlag = storeStockDetail.getOrderAndPickFlag();
            String businessStatus2 = storeStockDetail.getBusinessStatus();
            if (businessStatus2 == null || (businessStatus = BusinessStatus.Companion.fromValue(businessStatus2)) == null) {
                businessStatus = BusinessStatus.UNDEFINED;
            }
            arrayList.add(new qm.h(storeName, a10, arrayList2, zr.l0.d(), zr.l0.d(), null, null, null, null, str, true, xVar, orderAndPickFlag, storeStockDetail.getBusinessStatusComment(), storeStockDetail.getIrregularOpenTimeComment(), businessStatus, storeStockDetail.getG1ImsStoreId6()));
        }
        return new qm.f(i10, i11, i12, arrayList);
    }
}
