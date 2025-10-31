package nm;

import com.fastretailing.data.search.entity.BusinessStatus;
import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.StoreCategoryLabel;
import com.fastretailing.data.store.entity.StoreImages;
import gk.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import org.jetbrains.annotations.NotNull;
import v8.a;
import w7.x;
import zr.o;
import zr.q;

/* compiled from: StoreDetailMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<om.b, Store> {
    public static String d(String str) {
        if (str != null) {
            return n.n(str, "<br>", "\n");
        }
        return null;
    }

    @NotNull
    public static om.b e(@NotNull Store entity) {
        b0 b0Var;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        ArrayList arrayList;
        BusinessStatus businessStatus;
        boolean z14;
        boolean z15;
        Intrinsics.checkNotNullParameter(entity, "entity");
        long storeId = entity.getStoreId();
        String g1ImsStoreId6 = entity.getG1ImsStoreId6();
        String storeName = entity.getStoreName();
        int storeTypeCode = entity.getStoreTypeCode();
        if (storeTypeCode == a.f.FLAGSHIP_STORE.getValue()) {
            b0Var = b0.FLAGSHIP_STORE;
        } else if (storeTypeCode == a.f.LARGE_STORE.getValue()) {
            b0Var = b0.LARGE_STORE;
        } else if (storeTypeCode == a.f.NORMAL.getValue()) {
            b0Var = b0.NORMAL;
        } else {
            b0Var = b0.NORMAL;
        }
        b0 b0Var2 = b0Var;
        if (entity.getParkingFlg() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        List<StoreCategoryLabel> categoryLabel = entity.getCategoryLabel();
        if (categoryLabel == null) {
            categoryLabel = zr.b0.f39229a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : categoryLabel) {
            if (((StoreCategoryLabel) obj).getName() != null) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(q.i(arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String name = ((StoreCategoryLabel) it.next()).getName();
            Intrinsics.c(name);
            arrayList3.add(name);
        }
        ArrayList arrayList4 = new ArrayList();
        if (entity.getWomenFlg() == 1) {
            arrayList4.add(gk.q.WOMEN);
        }
        if (entity.getMenFlg() == 1) {
            arrayList4.add(gk.q.MEN);
        }
        if (entity.getKidsFlag() == 1) {
            arrayList4.add(gk.q.KIDS);
        }
        if (entity.getBabyFlag() == 1) {
            arrayList4.add(gk.q.BABY);
        }
        if (entity.getMaternityFlag() == 1) {
            arrayList4.add(gk.q.MATERNITY);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String sunOpenAt = entity.getSunOpenAt();
        if (sunOpenAt != null) {
            linkedHashMap.put(om.a.SUN, sunOpenAt);
        }
        String monOpenAt = entity.getMonOpenAt();
        if (monOpenAt != null) {
            linkedHashMap.put(om.a.MON, monOpenAt);
        }
        String tueOpenAt = entity.getTueOpenAt();
        if (tueOpenAt != null) {
            linkedHashMap.put(om.a.TUE, tueOpenAt);
        }
        String wedOpenAt = entity.getWedOpenAt();
        if (wedOpenAt != null) {
            linkedHashMap.put(om.a.WED, wedOpenAt);
        }
        String thuOpenAt = entity.getThuOpenAt();
        if (thuOpenAt != null) {
            linkedHashMap.put(om.a.THU, thuOpenAt);
        }
        String friOpenAt = entity.getFriOpenAt();
        if (friOpenAt != null) {
            linkedHashMap.put(om.a.FRI, friOpenAt);
        }
        String satOpenAt = entity.getSatOpenAt();
        if (satOpenAt != null) {
            linkedHashMap.put(om.a.SAT, satOpenAt);
        }
        String holOpenAt = entity.getHolOpenAt();
        if (holOpenAt != null) {
            linkedHashMap.put(om.a.HOL, holOpenAt);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String sunCloseAt = entity.getSunCloseAt();
        if (sunCloseAt != null) {
            linkedHashMap2.put(om.a.SUN, sunCloseAt);
        }
        String monCloseAt = entity.getMonCloseAt();
        if (monCloseAt != null) {
            linkedHashMap2.put(om.a.MON, monCloseAt);
        }
        String tueCloseAt = entity.getTueCloseAt();
        if (tueCloseAt != null) {
            linkedHashMap2.put(om.a.TUE, tueCloseAt);
        }
        String wedCloseAt = entity.getWedCloseAt();
        if (wedCloseAt != null) {
            linkedHashMap2.put(om.a.WED, wedCloseAt);
        }
        String thuCloseAt = entity.getThuCloseAt();
        if (thuCloseAt != null) {
            linkedHashMap2.put(om.a.THU, thuCloseAt);
        }
        String friCloseAt = entity.getFriCloseAt();
        if (friCloseAt != null) {
            linkedHashMap2.put(om.a.FRI, friCloseAt);
        }
        String satCloseAt = entity.getSatCloseAt();
        if (satCloseAt != null) {
            linkedHashMap2.put(om.a.SAT, satCloseAt);
        }
        String holCloseAt = entity.getHolCloseAt();
        if (holCloseAt != null) {
            linkedHashMap2.put(om.a.HOL, holCloseAt);
        }
        String openHours = entity.getOpenHours();
        String storeHoliday = entity.getStoreHoliday();
        String d5 = d(entity.getAnnouncement());
        String d10 = d(entity.getComment1());
        String d11 = d(entity.getComment2());
        String d12 = d(entity.getComment3());
        String pickupLocation = entity.getPickupLocation();
        int clickAndCollectFlg = entity.getClickAndCollectFlg();
        String postcode = entity.getPostcode();
        String area1Name = entity.getArea1Name();
        String municipality = entity.getMunicipality();
        String number = entity.getNumber();
        String building = entity.getBuilding();
        String address = entity.getAddress();
        String phone = entity.getPhone();
        String lat = entity.getLat();
        String lon = entity.getLon();
        String d13 = d(entity.getCarAccess());
        String d14 = d(entity.getParkingComment());
        String d15 = d(entity.getBusAccess());
        String d16 = d(entity.getTrainAccess());
        if (entity.getRegionalRecruitFlg() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        String regionalRecruitLinkUrl = entity.getRegionalRecruitLinkUrl();
        if (entity.getRecruitFlg() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        String recruitLinkUrl = entity.getRecruitLinkUrl();
        if (entity.getInventoryFlg() == 1) {
            z13 = true;
        } else {
            z13 = false;
        }
        String storeUrl = entity.getStoreUrl();
        List<StoreImages> storeImages = entity.getStoreImages();
        if (storeImages != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : storeImages) {
                if (((StoreImages) obj2).getUrl() != null) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    arrayList5.add(obj2);
                }
            }
            arrayList = new ArrayList(q.i(arrayList5));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                String url = ((StoreImages) it2.next()).getUrl();
                Intrinsics.c(url);
                arrayList.add(url);
            }
        } else {
            arrayList = null;
        }
        String businessStatus2 = entity.getBusinessStatus();
        if (businessStatus2 == null || (businessStatus = BusinessStatus.Companion.fromValue(businessStatus2)) == null) {
            businessStatus = BusinessStatus.UNDEFINED;
        }
        return new om.b(storeId, g1ImsStoreId6, storeName, b0Var2, z10, arrayList3, arrayList4, linkedHashMap, linkedHashMap2, openHours, storeHoliday, d5, d10, d11, d12, pickupLocation, clickAndCollectFlg, postcode, area1Name, municipality, number, building, address, phone, lat, lon, d13, d14, d15, d16, z11, regionalRecruitLinkUrl, z12, recruitLinkUrl, storeUrl, z13, arrayList, businessStatus, entity.getBusinessStatusShortComment(), entity.getIrregularOpenTimeShortComment(), entity.getPaymentMethods());
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ om.b a(Store store) {
        return e(store);
    }

    @Override // w7.x
    @NotNull
    public final List<om.b> b(@NotNull List<? extends Store> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends Store> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(e((Store) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Store entity = (Store) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(e(entity));
    }
}
