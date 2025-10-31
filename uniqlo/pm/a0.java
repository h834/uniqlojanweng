package pm;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.search.entity.BusinessStatus;
import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.StoreList;
import gk.b0;
import gk.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListMapper.kt */
/* loaded from: classes2.dex */
public final class a0 implements w7.x<qm.f, SPAResponseT<StoreList>> {
    @Override // w7.x
    @NotNull
    public final List<qm.f> b(@NotNull List<? extends SPAResponseT<StoreList>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends SPAResponseT<StoreList>> list = entities;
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
        SPAResponseT<StoreList> entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(a(entity));
    }

    @Override // w7.x
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final qm.f a(@NotNull SPAResponseT<StoreList> entity) {
        int i10;
        int i11;
        int i12;
        List<Store> list;
        boolean z10;
        BusinessStatus businessStatus;
        w7.z pagination;
        Integer b9;
        w7.z pagination2;
        Integer c10;
        w7.z pagination3;
        Integer d5;
        Intrinsics.checkNotNullParameter(entity, "entity");
        StoreList result = entity.getResult();
        if (result != null && (pagination3 = result.getPagination()) != null && (d5 = pagination3.d()) != null) {
            i10 = d5.intValue();
        } else {
            i10 = 0;
        }
        StoreList result2 = entity.getResult();
        if (result2 != null && (pagination2 = result2.getPagination()) != null && (c10 = pagination2.c()) != null) {
            i11 = c10.intValue();
        } else {
            i11 = 0;
        }
        StoreList result3 = entity.getResult();
        if (result3 != null && (pagination = result3.getPagination()) != null && (b9 = pagination.b()) != null) {
            i12 = b9.intValue();
        } else {
            i12 = 0;
        }
        StoreList result4 = entity.getResult();
        if (result4 != null) {
            list = result4.getItems();
        } else {
            list = null;
        }
        if (list == null) {
            list = zr.b0.f39229a;
        }
        List<Store> list2 = list;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        for (Store store : list2) {
            String storeName = store.getStoreName();
            b0.a aVar = gk.b0.Companion;
            int storeTypeCode = store.getStoreTypeCode();
            aVar.getClass();
            gk.b0 a10 = b0.a.a(storeTypeCode);
            ArrayList arrayList2 = new ArrayList();
            if (store.getWomenFlg() == 1) {
                arrayList2.add(gk.q.WOMEN);
            }
            if (store.getMenFlg() == 1) {
                arrayList2.add(gk.q.MEN);
            }
            if (store.getKidsFlag() == 1) {
                arrayList2.add(gk.q.KIDS);
            }
            if (store.getBabyFlag() == 1) {
                arrayList2.add(gk.q.BABY);
            }
            if (store.getMaternityFlag() == 1) {
                arrayList2.add(gk.q.MATERNITY);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String sunOpenAt = store.getSunOpenAt();
            if (sunOpenAt != null) {
                linkedHashMap.put(om.a.SUN, sunOpenAt);
            }
            String monOpenAt = store.getMonOpenAt();
            if (monOpenAt != null) {
                linkedHashMap.put(om.a.MON, monOpenAt);
            }
            String tueOpenAt = store.getTueOpenAt();
            if (tueOpenAt != null) {
                linkedHashMap.put(om.a.TUE, tueOpenAt);
            }
            String wedOpenAt = store.getWedOpenAt();
            if (wedOpenAt != null) {
                linkedHashMap.put(om.a.WED, wedOpenAt);
            }
            String thuOpenAt = store.getThuOpenAt();
            if (thuOpenAt != null) {
                linkedHashMap.put(om.a.THU, thuOpenAt);
            }
            String friOpenAt = store.getFriOpenAt();
            if (friOpenAt != null) {
                linkedHashMap.put(om.a.FRI, friOpenAt);
            }
            String satOpenAt = store.getSatOpenAt();
            if (satOpenAt != null) {
                linkedHashMap.put(om.a.SAT, satOpenAt);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String sunCloseAt = store.getSunCloseAt();
            if (sunCloseAt != null) {
                linkedHashMap2.put(om.a.SUN, sunCloseAt);
            }
            String monCloseAt = store.getMonCloseAt();
            if (monCloseAt != null) {
                linkedHashMap2.put(om.a.MON, monCloseAt);
            }
            String tueCloseAt = store.getTueCloseAt();
            if (tueCloseAt != null) {
                linkedHashMap2.put(om.a.TUE, tueCloseAt);
            }
            String wedCloseAt = store.getWedCloseAt();
            if (wedCloseAt != null) {
                linkedHashMap2.put(om.a.WED, wedCloseAt);
            }
            String thuCloseAt = store.getThuCloseAt();
            if (thuCloseAt != null) {
                linkedHashMap2.put(om.a.THU, thuCloseAt);
            }
            String friCloseAt = store.getFriCloseAt();
            if (friCloseAt != null) {
                linkedHashMap2.put(om.a.FRI, friCloseAt);
            }
            String satCloseAt = store.getSatCloseAt();
            if (satCloseAt != null) {
                linkedHashMap2.put(om.a.SAT, satCloseAt);
            }
            String openHours = store.getOpenHours();
            String storeHoliday = store.getStoreHoliday();
            String lat = store.getLat();
            String lon = store.getLon();
            String distance = store.getDistance();
            x.a aVar2 = gk.x.Companion;
            Integer valueOf = Integer.valueOf(store.getStockStatus());
            aVar2.getClass();
            gk.x a11 = x.a.a(valueOf);
            Boolean orderAndPickFlag = store.getOrderAndPickFlag();
            if (store.getInventoryFlg() == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            String businessStatus2 = store.getBusinessStatus();
            if (businessStatus2 == null || (businessStatus = BusinessStatus.Companion.fromValue(businessStatus2)) == null) {
                businessStatus = BusinessStatus.UNDEFINED;
            }
            arrayList.add(new qm.h(storeName, a10, arrayList2, linkedHashMap, linkedHashMap2, openHours, storeHoliday, lat, lon, distance, z10, a11, orderAndPickFlag, store.getBusinessStatusShortComment(), store.getIrregularOpenTimeShortComment(), businessStatus, store.getG1ImsStoreId6()));
        }
        return new qm.f(i10, i11, i12, arrayList);
    }
}
