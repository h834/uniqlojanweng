package n8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.order.entity.OrderStatusCategoryLabel;
import com.fastretailing.data.order.entity.OrderStatusDelivery;
import com.fastretailing.data.order.entity.OrderStatusOrder;
import com.fastretailing.data.order.entity.OrderStatusPay;
import com.fastretailing.data.order.entity.OrderStatusPayment;
import com.fastretailing.data.order.entity.OrderStatusPaymentPrice;
import com.fastretailing.data.order.entity.OrderStatusPreOrderDeliveryTime;
import com.fastretailing.data.order.entity.OrderStatusResult;
import com.fastretailing.data.order.entity.OrderStatusStore;
import com.fastretailing.data.order.entity.OrderStatusSubtitutions;
import com.fastretailing.data.order.entity.local.OrderStatusCache;
import com.fastretailing.data.storebasket.entity.CurrencyEntity;
import com.fastretailing.data.storebasket.entity.PriceEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import o8.j;
import o8.k;
import zr.o;
import zr.q;
import zr.z;

/* compiled from: OrderStatusDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object> f24282a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24283b;

    public b(f<Object> fVar, int i10) {
        this.f24282a = fVar;
        this.f24283b = i10;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<j> c10;
        ArrayList arrayList;
        o8.d dVar;
        o8.d dVar2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str;
        k kVar;
        String str2;
        o8.c cVar;
        o8.g gVar;
        o8.i iVar;
        Iterator<T> it;
        o8.d dVar3;
        o8.f fVar;
        o8.h hVar;
        ArrayList arrayList4;
        SPAResponseT it2 = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it2, "it");
        OrderStatusResult orderStatusResult = (OrderStatusResult) it2.getResult();
        if (orderStatusResult != null) {
            f<Object> fVar2 = this.f24282a;
            List<OrderStatusCache> M = fVar2.f24290b.f24295a.i().a().M();
            Intrinsics.checkNotNullExpressionValue(M, "find(...)");
            OrderStatusCache orderStatusCache = (OrderStatusCache) z.B(M);
            String str3 = "<this>";
            Intrinsics.checkNotNullParameter(orderStatusResult, "<this>");
            List<OrderStatusOrder> orders = orderStatusResult.getOrders();
            ArrayList arrayList5 = new ArrayList(q.i(orders));
            Iterator<T> it3 = orders.iterator();
            while (it3.hasNext()) {
                OrderStatusOrder orderStatusOrder = (OrderStatusOrder) it3.next();
                String status = orderStatusOrder.getStatus();
                String subStatus = orderStatusOrder.getSubStatus();
                String statusWording = orderStatusOrder.getStatusWording();
                boolean returnableOrderFlag = orderStatusOrder.getReturnableOrderFlag();
                Long returnDueDate = orderStatusOrder.getReturnDueDate();
                String no2 = orderStatusOrder.getNo();
                String eReceiptId = orderStatusOrder.getEReceiptId();
                boolean htmlExistenceFlag = orderStatusOrder.getHtmlExistenceFlag();
                Boolean returnExistenceFlag = orderStatusOrder.getReturnExistenceFlag();
                String integratedOrderNo = orderStatusOrder.getIntegratedOrderNo();
                String splitType = orderStatusOrder.getSplitType();
                List<String> splitOrders = orderStatusOrder.getSplitOrders();
                boolean cancelable = orderStatusOrder.getCancelable();
                long createdDateTime = orderStatusOrder.getCreatedDateTime();
                String image = orderStatusOrder.getImage();
                Boolean active = orderStatusOrder.getActive();
                Long totalItems = orderStatusOrder.getTotalItems();
                PriceEntity totalAmount = orderStatusOrder.getTotalAmount();
                Intrinsics.checkNotNullParameter(totalAmount, str3);
                Iterator<T> it4 = it3;
                OrderStatusResult orderStatusResult2 = orderStatusResult;
                CurrencyEntity currency = totalAmount.getCurrency();
                Intrinsics.checkNotNullParameter(currency, str3);
                f<Object> fVar3 = fVar2;
                OrderStatusCache orderStatusCache2 = orderStatusCache;
                k kVar2 = new k(new o8.a(currency.getCode(), currency.getSymbol()), totalAmount.getValue());
                boolean isProvisionalOrder = orderStatusOrder.isProvisionalOrder();
                OrderStatusPay payAtStore = orderStatusOrder.getPayAtStore();
                if (payAtStore != null) {
                    Intrinsics.checkNotNullParameter(payAtStore, str3);
                    OrderStatusStore store = payAtStore.getStore();
                    if (store != null) {
                        Intrinsics.checkNotNullParameter(store, str3);
                        long id2 = store.getId();
                        String name = store.getName();
                        String g1ImsStoreId4 = store.getG1ImsStoreId4();
                        String g1ImsStoreId6 = store.getG1ImsStoreId6();
                        String g1ImsStoreId13 = store.getG1ImsStoreId13();
                        Long typeCode = store.getTypeCode();
                        String url = store.getUrl();
                        Long deliveryFlg = store.getDeliveryFlg();
                        Long clickAndCollectFlg = store.getClickAndCollectFlg();
                        String announcement = store.getAnnouncement();
                        List<OrderStatusCategoryLabel> categoryLabel = store.getCategoryLabel();
                        if (categoryLabel != null) {
                            List<OrderStatusCategoryLabel> list = categoryLabel;
                            ArrayList arrayList6 = new ArrayList(q.i(list));
                            Iterator<T> it5 = list.iterator();
                            while (it5.hasNext()) {
                                Iterator<T> it6 = it5;
                                OrderStatusCategoryLabel orderStatusCategoryLabel = (OrderStatusCategoryLabel) it5.next();
                                Intrinsics.checkNotNullParameter(orderStatusCategoryLabel, str3);
                                arrayList6.add(new o8.b(orderStatusCategoryLabel.getName()));
                                it5 = it6;
                                arrayList5 = arrayList5;
                            }
                            arrayList = arrayList5;
                            arrayList4 = arrayList6;
                        } else {
                            arrayList = arrayList5;
                            arrayList4 = null;
                        }
                        hVar = new o8.h(id2, name, g1ImsStoreId4, g1ImsStoreId6, g1ImsStoreId13, typeCode, url, deliveryFlg, clickAndCollectFlg, announcement, arrayList4, store.getKidsFlag(), store.getBabyFlag(), store.getInventoryFlg(), store.getMaternityFlg(), store.getOpenDate(), store.getParkingFlg(), store.getWomenFlg(), store.getMenFlg(), store.getPaymentMethods(), store.getBusinessStatus(), store.getOrderAndPickFlag(), store.getLat(), store.getLon(), store.getDistance(), store.getCountryNameShort(), store.getPostcode(), store.getArea0Code(), store.getArea0Name(), store.getArea1Code(), store.getArea1Name(), store.getMunicipality(), store.getNumber(), store.getBuilding(), store.getPhone(), store.getPickupLocation(), store.getWdOpenAt(), store.getWdCloseAt(), store.getWeOpenAt(), store.getWeCloseAt(), store.getOpenHours(), store.getHoliday(), store.getMonOpenAt(), store.getMonCloseAt(), store.getTueOpenAt(), store.getTueCloseAt(), store.getWedOpenAt(), store.getWedCloseAt(), store.getThuOpenAt(), store.getThuCloseAt(), store.getFriOpenAt(), store.getFriCloseAt(), store.getSatOpenAt(), store.getSatCloseAt(), store.getSunOpenAt(), store.getSunCloseAt(), store.getHolOpenAt(), store.getHolCloseAt(), store.getBusinessStatusShortComment(), store.getIrregularOpenTimeShortComment(), store.getTodayOpenTimeRangeStart(), store.getTodayOpenTimeRangeEnd());
                    } else {
                        arrayList = arrayList5;
                        hVar = null;
                    }
                    dVar = new o8.d(hVar, payAtStore.getDeadline());
                } else {
                    arrayList = arrayList5;
                    dVar = null;
                }
                List<OrderStatusPayment> payment = orderStatusOrder.getPayment();
                if (payment != null) {
                    List<OrderStatusPayment> list2 = payment;
                    arrayList2 = new ArrayList(q.i(list2));
                    Iterator<T> it7 = list2.iterator();
                    while (it7.hasNext()) {
                        OrderStatusPayment orderStatusPayment = (OrderStatusPayment) it7.next();
                        Intrinsics.checkNotNullParameter(orderStatusPayment, str3);
                        String type = orderStatusPayment.getType();
                        OrderStatusPaymentPrice authorizationPrice = orderStatusPayment.getAuthorizationPrice();
                        if (authorizationPrice != null) {
                            Intrinsics.checkNotNullParameter(authorizationPrice, str3);
                            it = it7;
                            dVar3 = dVar;
                            fVar = new o8.f(authorizationPrice.getCurrencyCode(), authorizationPrice.getValue());
                        } else {
                            it = it7;
                            dVar3 = dVar;
                            fVar = null;
                        }
                        arrayList2.add(new o8.e(type, fVar, orderStatusPayment.getPaidFlag(), orderStatusPayment.getReceiptFlag(), orderStatusPayment.getExpiryDatetime()));
                        it7 = it;
                        dVar = dVar3;
                    }
                    dVar2 = dVar;
                } else {
                    dVar2 = dVar;
                    arrayList2 = null;
                }
                String preOrderType = orderStatusOrder.getPreOrderType();
                OrderStatusDelivery delivery = orderStatusOrder.getDelivery();
                if (delivery != null) {
                    Intrinsics.checkNotNullParameter(delivery, str3);
                    Long deliveryDateFrom = delivery.getDeliveryDateFrom();
                    Long deliveryDateTo = delivery.getDeliveryDateTo();
                    String userSelected = delivery.getUserSelected();
                    OrderStatusPreOrderDeliveryTime preOrderDeliveryTimeWording = delivery.getPreOrderDeliveryTimeWording();
                    if (preOrderDeliveryTimeWording != null) {
                        Intrinsics.checkNotNullParameter(preOrderDeliveryTimeWording, str3);
                        String fromDate = preOrderDeliveryTimeWording.getFromDate();
                        arrayList3 = arrayList2;
                        String format = preOrderDeliveryTimeWording.getFormat();
                        OrderStatusSubtitutions substitutions = preOrderDeliveryTimeWording.getSubstitutions();
                        if (substitutions != null) {
                            Intrinsics.checkNotNullParameter(substitutions, str3);
                            str = str3;
                            kVar = kVar2;
                            str2 = eReceiptId;
                            iVar = new o8.i(substitutions.getMonth(), substitutions.getMini(), substitutions.getMax());
                        } else {
                            str = str3;
                            kVar = kVar2;
                            str2 = eReceiptId;
                            iVar = null;
                        }
                        gVar = new o8.g(fromDate, format, iVar);
                    } else {
                        arrayList3 = arrayList2;
                        str = str3;
                        kVar = kVar2;
                        str2 = eReceiptId;
                        gVar = null;
                    }
                    cVar = new o8.c(deliveryDateFrom, deliveryDateTo, userSelected, gVar, delivery.getMethodType(), delivery.getOptionType(), delivery.getLocation(), delivery.getUnattendedDeliveryType(), delivery.getDeliveryStoreName(), delivery.getStoreName(), delivery.getShippingCarrier(), delivery.getShippingCarrierWording(), delivery.getVoucherNo(), delivery.getTrackingUrl(), delivery.getTrackingUrls(), delivery.getStoreArrivalDate(), delivery.getShipmentDate());
                } else {
                    arrayList3 = arrayList2;
                    str = str3;
                    kVar = kVar2;
                    str2 = eReceiptId;
                    cVar = null;
                }
                ArrayList arrayList7 = arrayList;
                arrayList7.add(new j(status, subStatus, statusWording, returnableOrderFlag, returnDueDate, no2, str2, htmlExistenceFlag, returnExistenceFlag, integratedOrderNo, splitType, splitOrders, cancelable, createdDateTime, image, active, totalItems, kVar, isProvisionalOrder, dVar2, arrayList3, preOrderType, cVar, orderStatusOrder.getShowDeliveryStatusBar()));
                it3 = it4;
                arrayList5 = arrayList7;
                orderStatusResult = orderStatusResult2;
                fVar2 = fVar3;
                orderStatusCache = orderStatusCache2;
                str3 = str;
            }
            OrderStatusResult orderStatusResult3 = orderStatusResult;
            f<Object> fVar4 = fVar2;
            OrderStatusCache orderStatusCache3 = orderStatusCache;
            OrderStatusCache order = new OrderStatusCache(1L, arrayList5);
            boolean z10 = true;
            if (this.f24283b != 1) {
                if (orderStatusCache3 == null || (c10 = orderStatusCache3.c()) == null || !(!c10.isEmpty())) {
                    z10 = false;
                }
                if (z10) {
                    as.b bVar = new as.b();
                    bVar.addAll(orderStatusCache3.c());
                    bVar.addAll(order.c());
                    order = OrderStatusCache.a(order, o.a(bVar));
                }
            }
            g gVar2 = fVar4.f24290b;
            gVar2.getClass();
            Intrinsics.checkNotNullParameter(order, "order");
            io.objectbox.a<OrderStatusCache> aVar = gVar2.f24295a;
            if (aVar.i().a().M().isEmpty()) {
                order.d(0L);
            }
            aVar.g(order);
            fVar4.f24293e.c(new Pair<>(orderStatusResult3, orderStatusCache3));
        }
    }
}
