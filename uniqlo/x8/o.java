package x8;

import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.StoreCategoryLabel;
import com.fastretailing.data.store.entity.StoreDetail;
import com.fastretailing.data.store.entity.StoreDetailResult;
import com.fastretailing.data.store.entity.StoreDetailV1;
import com.fastretailing.data.store.entity.StoreImages;
import com.fastretailing.data.store.entity.StoreV1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import v8.a;

/* compiled from: StoreRemoteV1.kt */
/* loaded from: classes.dex */
public final class o<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f35206a;

    public o(n nVar) {
        this.f35206a = nVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Store store;
        int value;
        StoreDetailV1 it = (StoreDetailV1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f35206a.getClass();
        StoreV1 result = it.getResult();
        if (result != null) {
            long storeId = result.getStoreId();
            String storeName = result.getStoreName();
            String countryNameShort = result.getCountryNameShort();
            String postcode = result.getPostcode();
            int area0Code = result.getArea0Code();
            String area0Name = result.getArea0Name();
            int area1Code = result.getArea1Code();
            String area1Name = result.getArea1Name();
            String municipality = result.getMunicipality();
            String number = result.getNumber();
            String building = result.getBuilding();
            String address = result.getAddress();
            String phone = result.getPhone();
            String wdOpenAt = result.getWdOpenAt();
            String wdCloseAt = result.getWdCloseAt();
            String weOpenAt = result.getWeOpenAt();
            String weCloseAt = result.getWeCloseAt();
            String storeUrl = result.getStoreUrl();
            String openHours = result.getOpenHours();
            String storeHoliday = result.getStoreHoliday();
            boolean kidsFlag = result.getKidsFlag();
            boolean babyFlag = result.getBabyFlag();
            boolean maternityFlag = result.getMaternityFlag();
            String g1ImsStoreId4 = result.getG1ImsStoreId4();
            String g1ImsStoreId6 = result.getG1ImsStoreId6();
            String g1ImsStoreId13 = result.getG1ImsStoreId13();
            boolean regionalRecruitFlag = result.getRegionalRecruitFlag();
            String regionalRecruitLinkUrl = result.getRegionalRecruitLinkUrl();
            boolean recruitFlag = result.getRecruitFlag();
            String recruitLinkUrl = result.getRecruitLinkUrl();
            String lat = result.getLat();
            String lon = result.getLon();
            a.f.C0475a c0475a = a.f.Companion;
            String storeTypeCode = result.getStoreTypeCode();
            c0475a.getClass();
            if (storeTypeCode != null) {
                int hashCode = storeTypeCode.hashCode();
                if (hashCode != -2044708502) {
                    if (hashCode != -1986416409) {
                        if (hashCode == 1892492957 && storeTypeCode.equals("LARGE_STORE")) {
                            value = a.f.LARGE_STORE.getValue();
                            boolean floorMapFlag = result.getFloorMapFlag();
                            boolean inventoryFlag = result.getInventoryFlag();
                            String distance = result.getDistance();
                            boolean closedFlag = result.getClosedFlag();
                            String openDate = result.getOpenDate();
                            boolean parkingFlag = result.getParkingFlag();
                            String parkingComment = result.getParkingComment();
                            boolean womenFlag = result.getWomenFlag();
                            boolean menFlag = result.getMenFlag();
                            String monOpenAt = result.getMonOpenAt();
                            String monCloseAt = result.getMonCloseAt();
                            String tueOpenAt = result.getTueOpenAt();
                            String tueCloseAt = result.getTueCloseAt();
                            String wedOpenAt = result.getWedOpenAt();
                            String wedCloseAt = result.getWedCloseAt();
                            String thuOpenAt = result.getThuOpenAt();
                            String thuCloseAt = result.getThuCloseAt();
                            String friOpenAt = result.getFriOpenAt();
                            String friCloseAt = result.getFriCloseAt();
                            String satOpenAt = result.getSatOpenAt();
                            String satCloseAt = result.getSatCloseAt();
                            String sunOpenAt = result.getSunOpenAt();
                            String sunCloseAt = result.getSunCloseAt();
                            String holOpenAt = result.getHolOpenAt();
                            String holCloseAt = result.getHolCloseAt();
                            boolean storeDeliveryFlag = result.getStoreDeliveryFlag();
                            boolean clickAndCollectFlag = result.getClickAndCollectFlag();
                            String announcement = result.getAnnouncement();
                            List<StoreImages> storeImages = result.getStoreImages();
                            List<StoreCategoryLabel> categoryLabel = result.getCategoryLabel();
                            boolean myStoreFlag = result.getMyStoreFlag();
                            store = new Store(storeId, storeName, countryNameShort, postcode, area0Code, area0Name, area1Code, area1Name, municipality, number, building, address, phone, wdOpenAt, wdCloseAt, weOpenAt, weCloseAt, storeUrl, openHours, storeHoliday, kidsFlag ? 1 : 0, babyFlag ? 1 : 0, maternityFlag ? 1 : 0, g1ImsStoreId4, g1ImsStoreId6, g1ImsStoreId13, regionalRecruitFlag ? 1 : 0, regionalRecruitLinkUrl, recruitFlag ? 1 : 0, recruitLinkUrl, lat, lon, value, floorMapFlag ? 1 : 0, inventoryFlag ? 1 : 0, distance, closedFlag ? 1 : 0, openDate, parkingFlag ? 1 : 0, parkingComment, womenFlag ? 1 : 0, menFlag ? 1 : 0, monOpenAt, monCloseAt, tueOpenAt, tueCloseAt, wedOpenAt, wedCloseAt, thuOpenAt, thuCloseAt, friOpenAt, friCloseAt, satOpenAt, satCloseAt, sunOpenAt, sunCloseAt, holOpenAt, holCloseAt, storeDeliveryFlag ? 1 : 0, clickAndCollectFlag ? 1 : 0, announcement, storeImages, categoryLabel, myStoreFlag ? 1 : 0, result.getStockStatus(), result.getOrderAndPickFlag(), result.getCarAccess(), result.getBusAccess(), result.getTrainAccess(), result.getBusinessStatusShortComment(), result.getIrregularOpenTimeShortComment(), result.getPickupLocation(), result.getComment1(), result.getComment2(), result.getComment3(), result.getPaymentMethods(), result.getBusinessStatus(), result.getUrl(), Integer.valueOf(result.getDeliveryFlag() ? 1 : 0), result.getTodayOpenTimeRangeStart(), result.getTodayOpenTimeRangeEnd(), result.getAddressPhonogram(), result.getFax(), result.getParkingMax(), Integer.valueOf(result.getParkingCouponFlag() ? 1 : 0), result.getStoreNamePhonogram());
                        }
                    } else if (storeTypeCode.equals("NORMAL")) {
                        value = a.f.NORMAL.getValue();
                        boolean floorMapFlag2 = result.getFloorMapFlag();
                        boolean inventoryFlag2 = result.getInventoryFlag();
                        String distance2 = result.getDistance();
                        boolean closedFlag2 = result.getClosedFlag();
                        String openDate2 = result.getOpenDate();
                        boolean parkingFlag2 = result.getParkingFlag();
                        String parkingComment2 = result.getParkingComment();
                        boolean womenFlag2 = result.getWomenFlag();
                        boolean menFlag2 = result.getMenFlag();
                        String monOpenAt2 = result.getMonOpenAt();
                        String monCloseAt2 = result.getMonCloseAt();
                        String tueOpenAt2 = result.getTueOpenAt();
                        String tueCloseAt2 = result.getTueCloseAt();
                        String wedOpenAt2 = result.getWedOpenAt();
                        String wedCloseAt2 = result.getWedCloseAt();
                        String thuOpenAt2 = result.getThuOpenAt();
                        String thuCloseAt2 = result.getThuCloseAt();
                        String friOpenAt2 = result.getFriOpenAt();
                        String friCloseAt2 = result.getFriCloseAt();
                        String satOpenAt2 = result.getSatOpenAt();
                        String satCloseAt2 = result.getSatCloseAt();
                        String sunOpenAt2 = result.getSunOpenAt();
                        String sunCloseAt2 = result.getSunCloseAt();
                        String holOpenAt2 = result.getHolOpenAt();
                        String holCloseAt2 = result.getHolCloseAt();
                        boolean storeDeliveryFlag2 = result.getStoreDeliveryFlag();
                        boolean clickAndCollectFlag2 = result.getClickAndCollectFlag();
                        String announcement2 = result.getAnnouncement();
                        List<StoreImages> storeImages2 = result.getStoreImages();
                        List<StoreCategoryLabel> categoryLabel2 = result.getCategoryLabel();
                        boolean myStoreFlag2 = result.getMyStoreFlag();
                        store = new Store(storeId, storeName, countryNameShort, postcode, area0Code, area0Name, area1Code, area1Name, municipality, number, building, address, phone, wdOpenAt, wdCloseAt, weOpenAt, weCloseAt, storeUrl, openHours, storeHoliday, kidsFlag ? 1 : 0, babyFlag ? 1 : 0, maternityFlag ? 1 : 0, g1ImsStoreId4, g1ImsStoreId6, g1ImsStoreId13, regionalRecruitFlag ? 1 : 0, regionalRecruitLinkUrl, recruitFlag ? 1 : 0, recruitLinkUrl, lat, lon, value, floorMapFlag2 ? 1 : 0, inventoryFlag2 ? 1 : 0, distance2, closedFlag2 ? 1 : 0, openDate2, parkingFlag2 ? 1 : 0, parkingComment2, womenFlag2 ? 1 : 0, menFlag2 ? 1 : 0, monOpenAt2, monCloseAt2, tueOpenAt2, tueCloseAt2, wedOpenAt2, wedCloseAt2, thuOpenAt2, thuCloseAt2, friOpenAt2, friCloseAt2, satOpenAt2, satCloseAt2, sunOpenAt2, sunCloseAt2, holOpenAt2, holCloseAt2, storeDeliveryFlag2 ? 1 : 0, clickAndCollectFlag2 ? 1 : 0, announcement2, storeImages2, categoryLabel2, myStoreFlag2 ? 1 : 0, result.getStockStatus(), result.getOrderAndPickFlag(), result.getCarAccess(), result.getBusAccess(), result.getTrainAccess(), result.getBusinessStatusShortComment(), result.getIrregularOpenTimeShortComment(), result.getPickupLocation(), result.getComment1(), result.getComment2(), result.getComment3(), result.getPaymentMethods(), result.getBusinessStatus(), result.getUrl(), Integer.valueOf(result.getDeliveryFlag() ? 1 : 0), result.getTodayOpenTimeRangeStart(), result.getTodayOpenTimeRangeEnd(), result.getAddressPhonogram(), result.getFax(), result.getParkingMax(), Integer.valueOf(result.getParkingCouponFlag() ? 1 : 0), result.getStoreNamePhonogram());
                    }
                } else if (storeTypeCode.equals("FLAGSHIP_STORE")) {
                    value = a.f.FLAGSHIP_STORE.getValue();
                    boolean floorMapFlag22 = result.getFloorMapFlag();
                    boolean inventoryFlag22 = result.getInventoryFlag();
                    String distance22 = result.getDistance();
                    boolean closedFlag22 = result.getClosedFlag();
                    String openDate22 = result.getOpenDate();
                    boolean parkingFlag22 = result.getParkingFlag();
                    String parkingComment22 = result.getParkingComment();
                    boolean womenFlag22 = result.getWomenFlag();
                    boolean menFlag22 = result.getMenFlag();
                    String monOpenAt22 = result.getMonOpenAt();
                    String monCloseAt22 = result.getMonCloseAt();
                    String tueOpenAt22 = result.getTueOpenAt();
                    String tueCloseAt22 = result.getTueCloseAt();
                    String wedOpenAt22 = result.getWedOpenAt();
                    String wedCloseAt22 = result.getWedCloseAt();
                    String thuOpenAt22 = result.getThuOpenAt();
                    String thuCloseAt22 = result.getThuCloseAt();
                    String friOpenAt22 = result.getFriOpenAt();
                    String friCloseAt22 = result.getFriCloseAt();
                    String satOpenAt22 = result.getSatOpenAt();
                    String satCloseAt22 = result.getSatCloseAt();
                    String sunOpenAt22 = result.getSunOpenAt();
                    String sunCloseAt22 = result.getSunCloseAt();
                    String holOpenAt22 = result.getHolOpenAt();
                    String holCloseAt22 = result.getHolCloseAt();
                    boolean storeDeliveryFlag22 = result.getStoreDeliveryFlag();
                    boolean clickAndCollectFlag22 = result.getClickAndCollectFlag();
                    String announcement22 = result.getAnnouncement();
                    List<StoreImages> storeImages22 = result.getStoreImages();
                    List<StoreCategoryLabel> categoryLabel22 = result.getCategoryLabel();
                    boolean myStoreFlag22 = result.getMyStoreFlag();
                    store = new Store(storeId, storeName, countryNameShort, postcode, area0Code, area0Name, area1Code, area1Name, municipality, number, building, address, phone, wdOpenAt, wdCloseAt, weOpenAt, weCloseAt, storeUrl, openHours, storeHoliday, kidsFlag ? 1 : 0, babyFlag ? 1 : 0, maternityFlag ? 1 : 0, g1ImsStoreId4, g1ImsStoreId6, g1ImsStoreId13, regionalRecruitFlag ? 1 : 0, regionalRecruitLinkUrl, recruitFlag ? 1 : 0, recruitLinkUrl, lat, lon, value, floorMapFlag22 ? 1 : 0, inventoryFlag22 ? 1 : 0, distance22, closedFlag22 ? 1 : 0, openDate22, parkingFlag22 ? 1 : 0, parkingComment22, womenFlag22 ? 1 : 0, menFlag22 ? 1 : 0, monOpenAt22, monCloseAt22, tueOpenAt22, tueCloseAt22, wedOpenAt22, wedCloseAt22, thuOpenAt22, thuCloseAt22, friOpenAt22, friCloseAt22, satOpenAt22, satCloseAt22, sunOpenAt22, sunCloseAt22, holOpenAt22, holCloseAt22, storeDeliveryFlag22 ? 1 : 0, clickAndCollectFlag22 ? 1 : 0, announcement22, storeImages22, categoryLabel22, myStoreFlag22 ? 1 : 0, result.getStockStatus(), result.getOrderAndPickFlag(), result.getCarAccess(), result.getBusAccess(), result.getTrainAccess(), result.getBusinessStatusShortComment(), result.getIrregularOpenTimeShortComment(), result.getPickupLocation(), result.getComment1(), result.getComment2(), result.getComment3(), result.getPaymentMethods(), result.getBusinessStatus(), result.getUrl(), Integer.valueOf(result.getDeliveryFlag() ? 1 : 0), result.getTodayOpenTimeRangeStart(), result.getTodayOpenTimeRangeEnd(), result.getAddressPhonogram(), result.getFax(), result.getParkingMax(), Integer.valueOf(result.getParkingCouponFlag() ? 1 : 0), result.getStoreNamePhonogram());
                }
            }
            value = a.f.NORMAL.getValue();
            boolean floorMapFlag222 = result.getFloorMapFlag();
            boolean inventoryFlag222 = result.getInventoryFlag();
            String distance222 = result.getDistance();
            boolean closedFlag222 = result.getClosedFlag();
            String openDate222 = result.getOpenDate();
            boolean parkingFlag222 = result.getParkingFlag();
            String parkingComment222 = result.getParkingComment();
            boolean womenFlag222 = result.getWomenFlag();
            boolean menFlag222 = result.getMenFlag();
            String monOpenAt222 = result.getMonOpenAt();
            String monCloseAt222 = result.getMonCloseAt();
            String tueOpenAt222 = result.getTueOpenAt();
            String tueCloseAt222 = result.getTueCloseAt();
            String wedOpenAt222 = result.getWedOpenAt();
            String wedCloseAt222 = result.getWedCloseAt();
            String thuOpenAt222 = result.getThuOpenAt();
            String thuCloseAt222 = result.getThuCloseAt();
            String friOpenAt222 = result.getFriOpenAt();
            String friCloseAt222 = result.getFriCloseAt();
            String satOpenAt222 = result.getSatOpenAt();
            String satCloseAt222 = result.getSatCloseAt();
            String sunOpenAt222 = result.getSunOpenAt();
            String sunCloseAt222 = result.getSunCloseAt();
            String holOpenAt222 = result.getHolOpenAt();
            String holCloseAt222 = result.getHolCloseAt();
            boolean storeDeliveryFlag222 = result.getStoreDeliveryFlag();
            boolean clickAndCollectFlag222 = result.getClickAndCollectFlag();
            String announcement222 = result.getAnnouncement();
            List<StoreImages> storeImages222 = result.getStoreImages();
            List<StoreCategoryLabel> categoryLabel222 = result.getCategoryLabel();
            boolean myStoreFlag222 = result.getMyStoreFlag();
            store = new Store(storeId, storeName, countryNameShort, postcode, area0Code, area0Name, area1Code, area1Name, municipality, number, building, address, phone, wdOpenAt, wdCloseAt, weOpenAt, weCloseAt, storeUrl, openHours, storeHoliday, kidsFlag ? 1 : 0, babyFlag ? 1 : 0, maternityFlag ? 1 : 0, g1ImsStoreId4, g1ImsStoreId6, g1ImsStoreId13, regionalRecruitFlag ? 1 : 0, regionalRecruitLinkUrl, recruitFlag ? 1 : 0, recruitLinkUrl, lat, lon, value, floorMapFlag222 ? 1 : 0, inventoryFlag222 ? 1 : 0, distance222, closedFlag222 ? 1 : 0, openDate222, parkingFlag222 ? 1 : 0, parkingComment222, womenFlag222 ? 1 : 0, menFlag222 ? 1 : 0, monOpenAt222, monCloseAt222, tueOpenAt222, tueCloseAt222, wedOpenAt222, wedCloseAt222, thuOpenAt222, thuCloseAt222, friOpenAt222, friCloseAt222, satOpenAt222, satCloseAt222, sunOpenAt222, sunCloseAt222, holOpenAt222, holCloseAt222, storeDeliveryFlag222 ? 1 : 0, clickAndCollectFlag222 ? 1 : 0, announcement222, storeImages222, categoryLabel222, myStoreFlag222 ? 1 : 0, result.getStockStatus(), result.getOrderAndPickFlag(), result.getCarAccess(), result.getBusAccess(), result.getTrainAccess(), result.getBusinessStatusShortComment(), result.getIrregularOpenTimeShortComment(), result.getPickupLocation(), result.getComment1(), result.getComment2(), result.getComment3(), result.getPaymentMethods(), result.getBusinessStatus(), result.getUrl(), Integer.valueOf(result.getDeliveryFlag() ? 1 : 0), result.getTodayOpenTimeRangeStart(), result.getTodayOpenTimeRangeEnd(), result.getAddressPhonogram(), result.getFax(), result.getParkingMax(), Integer.valueOf(result.getParkingCouponFlag() ? 1 : 0), result.getStoreNamePhonogram());
        } else {
            store = null;
        }
        if (store != null) {
            List b9 = zr.o.b(store);
            String status = it.getStatus();
            if (status == null) {
                status = "";
            }
            return wq.p.f(new StoreDetail(status, new StoreDetailResult(b9)));
        }
        Intrinsics.k("storeData");
        throw null;
    }
}
