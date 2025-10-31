package im;

import com.fastretailing.data.search.entity.SearchStoreItem;
import com.fastretailing.data.search.entity.SearchStoreResult;
import com.fastretailing.data.search.entity.StockStatus;
import gk.b0;
import gk.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import w7.z;
import zr.q;

/* compiled from: SearchStoreMapper.kt */
/* loaded from: classes2.dex */
public final class h implements x<jm.c, SearchStoreResult> {
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0198  */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jm.c a(SearchStoreResult searchStoreResult) {
        int total;
        b0 b0Var;
        String sunOpenAt;
        String monOpenAt;
        String tueOpenAt;
        String wedOpenAt;
        String thuOpenAt;
        String friOpenAt;
        String satOpenAt;
        String sunCloseAt;
        String monCloseAt;
        String tueCloseAt;
        String wedCloseAt;
        String thuCloseAt;
        String friCloseAt;
        String satCloseAt;
        StockStatus stockStatus;
        Integer num;
        Boolean storeInvPurchaseAvailable;
        boolean z10;
        Integer d5;
        SearchStoreResult entity = searchStoreResult;
        Intrinsics.checkNotNullParameter(entity, "entity");
        z pagination = entity.getPagination();
        if (pagination != null && (d5 = pagination.d()) != null) {
            total = d5.intValue();
        } else {
            total = entity.getTotal();
        }
        List<SearchStoreItem> items = entity.getItems();
        if (items == null) {
            items = zr.b0.f39229a;
        }
        List<SearchStoreItem> list = items;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SearchStoreItem searchStoreItem = (SearchStoreItem) it.next();
            int storeId = (int) searchStoreItem.getStoreId();
            String storeName = searchStoreItem.getStoreName();
            ArrayList arrayList2 = new ArrayList();
            if (searchStoreItem.getWomenFlg()) {
                arrayList2.add(gk.q.WOMEN);
            }
            if (searchStoreItem.getMenFlg()) {
                arrayList2.add(gk.q.MEN);
            }
            if (searchStoreItem.getKidsFlag()) {
                arrayList2.add(gk.q.KIDS);
            }
            if (searchStoreItem.getBabyFlag()) {
                arrayList2.add(gk.q.BABY);
            }
            if (searchStoreItem.getMaternityFlag()) {
                arrayList2.add(gk.q.MATERNITY);
            }
            String g1ImsStoreId6 = searchStoreItem.getG1ImsStoreId6();
            String lat = searchStoreItem.getLat();
            String lon = searchStoreItem.getLon();
            b0.a aVar = b0.Companion;
            String storeTypeCode = searchStoreItem.getStoreTypeCode();
            aVar.getClass();
            if (storeTypeCode != null) {
                int hashCode = storeTypeCode.hashCode();
                if (hashCode != -2044708502) {
                    if (hashCode != -1986416409) {
                        if (hashCode == 1892492957 && storeTypeCode.equals("LARGE_STORE")) {
                            b0Var = b0.LARGE_STORE;
                        }
                    } else if (storeTypeCode.equals("NORMAL")) {
                        b0Var = b0.NORMAL;
                    }
                } else if (storeTypeCode.equals("FLAGSHIP_STORE")) {
                    b0Var = b0.FLAGSHIP_STORE;
                }
                b0 b0Var2 = b0Var;
                String distance = searchStoreItem.getDistance();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                sunOpenAt = searchStoreItem.getSunOpenAt();
                Iterator it2 = it;
                if (sunOpenAt != null) {
                    linkedHashMap.put(om.a.SUN, sunOpenAt);
                }
                monOpenAt = searchStoreItem.getMonOpenAt();
                if (monOpenAt != null) {
                    linkedHashMap.put(om.a.MON, monOpenAt);
                }
                tueOpenAt = searchStoreItem.getTueOpenAt();
                if (tueOpenAt != null) {
                    linkedHashMap.put(om.a.TUE, tueOpenAt);
                }
                wedOpenAt = searchStoreItem.getWedOpenAt();
                if (wedOpenAt != null) {
                    linkedHashMap.put(om.a.WED, wedOpenAt);
                }
                thuOpenAt = searchStoreItem.getThuOpenAt();
                if (thuOpenAt != null) {
                    linkedHashMap.put(om.a.THU, thuOpenAt);
                }
                friOpenAt = searchStoreItem.getFriOpenAt();
                if (friOpenAt != null) {
                    linkedHashMap.put(om.a.FRI, friOpenAt);
                }
                satOpenAt = searchStoreItem.getSatOpenAt();
                if (satOpenAt != null) {
                    linkedHashMap.put(om.a.SAT, satOpenAt);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                sunCloseAt = searchStoreItem.getSunCloseAt();
                int i10 = total;
                if (sunCloseAt != null) {
                    linkedHashMap2.put(om.a.SUN, sunCloseAt);
                }
                monCloseAt = searchStoreItem.getMonCloseAt();
                if (monCloseAt != null) {
                    linkedHashMap2.put(om.a.MON, monCloseAt);
                }
                tueCloseAt = searchStoreItem.getTueCloseAt();
                if (tueCloseAt != null) {
                    linkedHashMap2.put(om.a.TUE, tueCloseAt);
                }
                wedCloseAt = searchStoreItem.getWedCloseAt();
                if (wedCloseAt != null) {
                    linkedHashMap2.put(om.a.WED, wedCloseAt);
                }
                thuCloseAt = searchStoreItem.getThuCloseAt();
                if (thuCloseAt != null) {
                    linkedHashMap2.put(om.a.THU, thuCloseAt);
                }
                friCloseAt = searchStoreItem.getFriCloseAt();
                if (friCloseAt != null) {
                    linkedHashMap2.put(om.a.FRI, friCloseAt);
                }
                satCloseAt = searchStoreItem.getSatCloseAt();
                if (satCloseAt != null) {
                    linkedHashMap2.put(om.a.SAT, satCloseAt);
                }
                x.a aVar2 = gk.x.Companion;
                stockStatus = searchStoreItem.getStockStatus();
                if (stockStatus == null) {
                    num = Integer.valueOf(stockStatus.getRawValue());
                } else {
                    num = null;
                }
                aVar2.getClass();
                gk.x a10 = x.a.a(num);
                storeInvPurchaseAvailable = searchStoreItem.getStoreInvPurchaseAvailable();
                if (storeInvPurchaseAvailable == null) {
                    z10 = storeInvPurchaseAvailable.booleanValue();
                } else {
                    z10 = false;
                }
                arrayList.add(new jm.d(storeId, storeName, arrayList2, g1ImsStoreId6, lat, lon, b0Var2, distance, linkedHashMap, linkedHashMap2, a10, z10, searchStoreItem.getBusinessStatusShortComment(), searchStoreItem.getIrregularOpenTimeShortComment()));
                it = it2;
                total = i10;
            }
            b0Var = b0.NORMAL;
            b0 b0Var22 = b0Var;
            String distance2 = searchStoreItem.getDistance();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            sunOpenAt = searchStoreItem.getSunOpenAt();
            Iterator it22 = it;
            if (sunOpenAt != null) {
            }
            monOpenAt = searchStoreItem.getMonOpenAt();
            if (monOpenAt != null) {
            }
            tueOpenAt = searchStoreItem.getTueOpenAt();
            if (tueOpenAt != null) {
            }
            wedOpenAt = searchStoreItem.getWedOpenAt();
            if (wedOpenAt != null) {
            }
            thuOpenAt = searchStoreItem.getThuOpenAt();
            if (thuOpenAt != null) {
            }
            friOpenAt = searchStoreItem.getFriOpenAt();
            if (friOpenAt != null) {
            }
            satOpenAt = searchStoreItem.getSatOpenAt();
            if (satOpenAt != null) {
            }
            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
            sunCloseAt = searchStoreItem.getSunCloseAt();
            int i102 = total;
            if (sunCloseAt != null) {
            }
            monCloseAt = searchStoreItem.getMonCloseAt();
            if (monCloseAt != null) {
            }
            tueCloseAt = searchStoreItem.getTueCloseAt();
            if (tueCloseAt != null) {
            }
            wedCloseAt = searchStoreItem.getWedCloseAt();
            if (wedCloseAt != null) {
            }
            thuCloseAt = searchStoreItem.getThuCloseAt();
            if (thuCloseAt != null) {
            }
            friCloseAt = searchStoreItem.getFriCloseAt();
            if (friCloseAt != null) {
            }
            satCloseAt = searchStoreItem.getSatCloseAt();
            if (satCloseAt != null) {
            }
            x.a aVar22 = gk.x.Companion;
            stockStatus = searchStoreItem.getStockStatus();
            if (stockStatus == null) {
            }
            aVar22.getClass();
            gk.x a102 = x.a.a(num);
            storeInvPurchaseAvailable = searchStoreItem.getStoreInvPurchaseAvailable();
            if (storeInvPurchaseAvailable == null) {
            }
            arrayList.add(new jm.d(storeId, storeName, arrayList2, g1ImsStoreId6, lat, lon, b0Var22, distance2, linkedHashMap3, linkedHashMap22, a102, z10, searchStoreItem.getBusinessStatusShortComment(), searchStoreItem.getIrregularOpenTimeShortComment()));
            it = it22;
            total = i102;
        }
        return new jm.c(total, arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<jm.c> b(@NotNull List<? extends SearchStoreResult> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SearchStoreResult entity = (SearchStoreResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }
}
