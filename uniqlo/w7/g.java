package w7;

import android.app.Application;
import android.content.Context;
import com.fastretailing.data.coupon.entity.CouponItem_;
import com.fastretailing.data.history.entity.SearchHistory_;
import io.objectbox.BoxStore;
import io.objectbox.d;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function0;

/* compiled from: DefaultLocalFactory.kt */
/* loaded from: classes.dex */
public final class g extends ms.j implements Function0<BoxStore> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f34078a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Application application) {
        super(0);
        this.f34078a = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final BoxStore invoke() {
        io.objectbox.d dVar = new io.objectbox.d();
        dVar.f17336c = 14;
        dVar.f17337d = 4860217469636643408L;
        dVar.f17338e = 6;
        dVar.f17339f = 852543643658216113L;
        dVar.f17340g = 1;
        dVar.h = 5108367890383060336L;
        d.a aVar = new d.a("BodyGramRecommendedSizeCache");
        aVar.d(14, 4860217469636643408L);
        aVar.e(4, 6473630020569667357L);
        aVar.f17346f = 1;
        d.b f10 = aVar.f("id", 6, null, null);
        f10.c(1, 7056453919576611453L);
        f10.b(1);
        aVar.f("productId", 9, null, null).c(4, 6473630020569667357L);
        aVar.f("recommendedSize", 9, null, null).c(3, 1071591089222014608L);
        aVar.c();
        d.a aVar2 = new d.a("CouponItem");
        aVar2.d(10, 7143850272308502761L);
        aVar2.e(20, 6498340317321498534L);
        aVar2.f17346f = 1;
        d.b f11 = aVar2.f("rowId", 6, null, null);
        f11.c(19, 6583986755604244332L);
        f11.b(129);
        d.b f12 = aVar2.f("activeTime", 5, null, null);
        f12.c(2, 153409725864713120L);
        f12.b(2);
        aVar2.f("name", 9, null, null).c(3, 1067331333618411180L);
        aVar2.f("couponId", 9, null, null).c(4, 7003663267061780556L);
        aVar2.f("commentAvailableStores", 9, null, null).c(5, 2612869648524159008L);
        aVar2.f("commentCaution", 9, null, null).c(6, 9141217236404576027L);
        aVar2.f("commentDetailedDescription", 9, null, null).c(7, 1195108285486619133L);
        aVar2.f("currency", 9, null, null).c(8, 2504722285849455347L);
        d.b f13 = aVar2.f("endTime", 6, null, null);
        f13.c(9, 4532995730982241787L);
        f13.b(2);
        d.b f14 = aVar2.f("environments", 9, null, null);
        f14.c(10, 2173269228870214543L);
        f14.b(2);
        d.b f15 = aVar2.f("image", 9, null, null);
        f15.c(13, 811041638311785701L);
        f15.b(2);
        d.b f16 = aVar2.f("inTest", 5, null, null);
        f16.c(11, 2036228998450591837L);
        f16.b(2);
        d.b f17 = aVar2.f("lowestPrice", 7, null, null);
        f17.c(12, 394408428135178408L);
        f17.b(2);
        d.b f18 = aVar2.f("maxUsagePerCustomer", 9, null, null);
        f18.c(14, 1954967899521017202L);
        f18.b(2);
        d.b f19 = aVar2.f("read", 1, null, null);
        f19.c(16, 3255338058782981797L);
        f19.b(2);
        d.b f20 = aVar2.f("used", 1, null, null);
        f20.c(17, 5482160956119161698L);
        f20.b(2);
        d.b f21 = aVar2.f("isSynced", 1, null, null);
        f21.c(20, 6498340317321498534L);
        f21.b(2);
        d.b f22 = aVar2.f("memberCouponId", 9, null, null);
        f22.c(18, 1813560655630238706L);
        f22.a();
        f22.f17356f = 2080;
        f22.a();
        f22.f17358i = 3;
        f22.f17359j = 8859726064446844002L;
        aVar2.c();
        d.a aVar3 = new d.a("OrderStatusCache");
        aVar3.d(13, 798102220718200092L);
        aVar3.e(2, 6123995504994894754L);
        d.b f23 = aVar3.f("id", 6, null, null);
        f23.c(1, 8284492856772948786L);
        f23.b(1);
        d.b f24 = aVar3.f("orders", 9, null, null);
        f24.c(2, 6123995504994894754L);
        f24.b(2);
        aVar3.c();
        d.a aVar4 = new d.a("ProductCache");
        aVar4.d(9, 433967901422689484L);
        aVar4.e(58, 5048080440986096314L);
        aVar4.f17346f = 1;
        d.b f25 = aVar4.f("id", 6, null, null);
        f25.c(9, 1679212358487853133L);
        f25.b(1);
        d.b f26 = aVar4.f("subImages", 9, null, null);
        f26.c(24, 2227720125778525347L);
        f26.b(2);
        aVar4.f("catchCopy", 9, null, null).c(10, 8921855406565467902L);
        aVar4.f("shortDescription", 9, null, null).c(11, 2084642709985814043L);
        aVar4.f("longDescription", 9, null, null).c(12, 1257654790323060015L);
        aVar4.f("customerServiceInformation", 9, null, null).c(43, 4207130930006539468L);
        d.b f27 = aVar4.f("rating", 9, null, null);
        f27.c(25, 5576161396091896555L);
        f27.b(2);
        aVar4.f("sizeInformation", 9, null, null).c(13, 4811030129922034388L);
        aVar4.f("sizeChartUrl", 9, null, null).c(14, 8756619672196032399L);
        d.b f28 = aVar4.f("multiBuy", 9, null, null);
        f28.c(36, 2760095741086016084L);
        f28.b(2);
        d.b f29 = aVar4.f("kingPromotion", 9, null, null);
        f29.c(37, 6671502903168770709L);
        f29.b(2);
        d.b f30 = aVar4.f("flags", 9, null, null);
        f30.c(26, 6478625455722604035L);
        f30.b(2);
        d.b f31 = aVar4.f("material", 9, null, null);
        f31.c(27, 8959152177922339206L);
        f31.b(2);
        d.b f32 = aVar4.f("alterations", 9, null, null);
        f32.c(34, 8254218254924115387L);
        f32.b(2);
        d.b f33 = aVar4.f("l1Ids", 9, null, null);
        f33.c(39, 2475936087091682784L);
        f33.b(2);
        aVar4.f("writeReviewAvailable", 1, null, null).c(44, 5136399930524745274L);
        aVar4.f("promoConditionText", 9, null, null).c(52, 245383869478989558L);
        d.b f34 = aVar4.f("prices", 9, null, null);
        f34.c(29, 6907539649805320554L);
        f34.b(2);
        d.b f35 = aVar4.f("selectedSize", 9, null, null);
        f35.c(31, 5193436638395867232L);
        f35.b(2);
        d.b f36 = aVar4.f("selectedPld", 9, null, null);
        f36.c(32, 8247657813886554727L);
        f36.b(2);
        aVar4.f("l2Id", 9, null, null).c(40, 7569306971758581252L);
        aVar4.f("isValid", 1, null, null).c(19, 7467805931908772383L);
        aVar4.f("refreshTimeStamp", 6, null, null).c(33, 5742660123823048866L);
        aVar4.f("productId", 9, null, null).c(1, 6653048653328241045L);
        aVar4.f("productType", 9, null, null).c(47, 5277484770690575061L);
        aVar4.f("priceGroupSequence", 9, null, null).c(38, 8331560744743971626L);
        aVar4.f("l1Id", 9, null, null).c(2, 7012965557713069688L);
        aVar4.f("name", 9, null, null).c(3, 2450842878512063166L);
        aVar4.f("genderName", 9, null, null).c(4, 6420570288734845947L);
        d.b f37 = aVar4.f("topCategories", 9, null, null);
        f37.c(53, 8255530572922981409L);
        f37.b(2);
        aVar4.f("repColorDisplayCode", 9, null, null).c(5, 9121987347403124498L);
        d.b f38 = aVar4.f("repSku", 9, null, null);
        f38.c(35, 2575331532623415098L);
        f38.b(2);
        d.b f39 = aVar4.f("listImages", 9, null, null);
        f39.c(20, 4501115271645855578L);
        f39.b(2);
        aVar4.f("salesAvailable", 1, null, null).c(8, 6944800251169973103L);
        aVar4.f("displayAvailable", 1, null, null).c(16, 4199879570742714027L);
        d.b f40 = aVar4.f("sizes", 9, null, null);
        f40.c(22, 785566005759663506L);
        f40.b(2);
        d.b f41 = aVar4.f("plds", 9, null, null);
        f41.c(23, 4559476707389519900L);
        f41.b(2);
        d.b f42 = aVar4.f("nextModelProduct", 9, null, null);
        f42.c(46, 5602611254199910232L);
        f42.b(2);
        d.b f43 = aVar4.f("collectionModelProduct", 9, null, null);
        f43.c(51, 4838116735539653204L);
        f43.b(2);
        d.b f44 = aVar4.f("viewingProductTags", 9, null, null);
        f44.c(48, 7353105524185158586L);
        f44.b(2);
        d.b f45 = aVar4.f("similarProducts", 9, null, null);
        f45.c(49, 2311703593907925731L);
        f45.b(2);
        d.b f46 = aVar4.f("breadcrumbs", 9, null, null);
        f46.c(50, 2604037850131158185L);
        f46.b(2);
        aVar4.f("promoId", 9, null, null).c(54, 5086351588347482284L);
        d.b f47 = aVar4.f("cmsPromotionalMessage", 9, null, null);
        f47.c(57, 3149123761474206482L);
        f47.b(2);
        aVar4.f("designDetail", 9, null, null).c(58, 5048080440986096314L);
        aVar4.c();
        d.a aVar5 = new d.a("ProductColorCache");
        aVar5.d(11, 3431085390642865332L);
        aVar5.e(12, 3405016459075422268L);
        aVar5.f17346f = 1;
        d.b f48 = aVar5.f("id", 6, null, null);
        f48.c(1, 1496510948406369041L);
        f48.b(1);
        aVar5.f("code", 9, null, null).c(2, 2075701106052330114L);
        aVar5.f("displayCode", 9, null, null).c(3, 2710837438418679160L);
        aVar5.f("filterCode", 9, null, null).c(12, 3405016459075422268L);
        aVar5.f("name", 9, null, null).c(4, 8153985787855504600L);
        d.b f49 = aVar5.f("hidden", 1, null, null);
        f49.c(5, 3239435454365867099L);
        f49.b(2);
        d.b f50 = aVar5.f("isFavorite", 1, null, null);
        f50.c(6, 2569081588310037122L);
        f50.b(2);
        d.b f51 = aVar5.f("isSynced", 1, null, null);
        f51.c(7, 8981809825498936264L);
        f51.b(2);
        d.b f52 = aVar5.f("unsyncedCount", 5, null, null);
        f52.c(11, 4818521493340795279L);
        f52.b(2);
        d.b f53 = aVar5.f("sortIndex", 5, null, null);
        f53.c(8, 3862848388862806786L);
        f53.b(2);
        d.b f54 = aVar5.f("productId", 11, "ProductCache", "product");
        f54.c(9, 8021599152744895464L);
        f54.a();
        f54.f17356f = 1544;
        f54.a();
        f54.f17358i = 4;
        f54.f17359j = 3450498910032252672L;
        aVar5.c();
        d.a aVar6 = new d.a("ProductSkuCache");
        aVar6.d(12, 3609548076256157814L);
        aVar6.e(31, 7131273538564265413L);
        aVar6.f17346f = 1;
        d.b f55 = aVar6.f("id", 6, null, null);
        f55.c(1, 7841487640794716843L);
        f55.b(1);
        aVar6.f("l2Id", 9, null, null).c(2, 3183831568199306001L);
        aVar6.f("alterationGroupId", 9, null, null).c(25, 1270432303894519429L);
        aVar6.f("skuCode", 9, null, null).c(4, 7098781355574041797L);
        d.b f56 = aVar6.f("backInStockAvailable", 1, null, null);
        f56.c(20, 358550372182943409L);
        f56.b(2);
        d.b f57 = aVar6.f("searchInOtherStoresAvailable", 1, null, null);
        f57.c(24, 1038515601082741715L);
        f57.b(2);
        d.b f58 = aVar6.f("prices", 9, null, null);
        f58.c(5, 977447531360784506L);
        f58.b(2);
        d.b f59 = aVar6.f("color", 9, null, null);
        f59.c(8, 2011917211773881499L);
        f59.b(2);
        d.b f60 = aVar6.f("size", 9, null, null);
        f60.c(9, 6730125724644020744L);
        f60.b(2);
        d.b f61 = aVar6.f("pld", 9, null, null);
        f61.c(10, 117065651529518152L);
        f61.b(2);
        d.b f62 = aVar6.f("flags", 9, null, null);
        f62.c(11, 2214371959813438407L);
        f62.b(2);
        aVar6.f("salesAvailable", 1, null, null).c(12, 8400895428784221292L);
        aVar6.f("displayAvailable", 1, null, null).c(13, 4293017776689076949L);
        aVar6.f("isFavorite", 1, null, null).c(14, 1947865625520773325L);
        d.b f63 = aVar6.f("isSynced", 1, null, null);
        f63.c(15, 7944210405228476872L);
        f63.b(2);
        d.b f64 = aVar6.f("unsyncedCount", 5, null, null);
        f64.c(16, 5913264846892748612L);
        f64.b(2);
        d.b f65 = aVar6.f("sortIndex", 5, null, null);
        f65.c(17, 1988262974985242666L);
        f65.b(2);
        d.b f66 = aVar6.f("limitedPurchase", 9, null, null);
        f66.c(22, 3339697225991034317L);
        f66.b(2);
        aVar6.f("isRepresentative", 1, null, null).c(21, 1163983847604867543L);
        d.b f67 = aVar6.f("onlineStockStatus", 5, null, null);
        f67.c(23, 1733064438322132086L);
        f67.b(2);
        aVar6.f("arrivalDescription", 9, null, null).c(28, 7099561240762643852L);
        d.b f68 = aVar6.f("earliestArrivalDate", 6, null, null);
        f68.c(29, 5237817585622437688L);
        f68.b(2);
        d.b f69 = aVar6.f("quantity", 5, null, null);
        f69.c(30, 5618680733612565899L);
        f69.b(2);
        d.b f70 = aVar6.f("isPreOrder", 1, null, null);
        f70.c(31, 7131273538564265413L);
        f70.b(2);
        d.b f71 = aVar6.f("productId", 11, "ProductCache", "product");
        f71.c(19, 2910335431616429589L);
        f71.a();
        f71.f17356f = 1544;
        f71.a();
        f71.f17358i = 5;
        f71.f17359j = 4615537261121564285L;
        aVar6.c();
        d.a aVar7 = new d.a("SearchHistory");
        aVar7.d(6, 7202653909299182921L);
        aVar7.e(23, 8546799636234918559L);
        d.b f72 = aVar7.f("id", 6, null, null);
        f72.c(1, 892996773071795079L);
        f72.b(1);
        d.b f73 = aVar7.f("type", 5, null, null);
        f73.c(2, 3540954139565368479L);
        f73.b(2);
        aVar7.f("keyword", 9, null, null).c(8, 2516811761801345736L);
        aVar7.f("url", 9, null, null).c(20, 3460000083184592849L);
        aVar7.f("timestamp", 6, null, null).c(5, 617905393010732599L);
        d.b f74 = aVar7.f("genderId", 5, null, null);
        f74.c(15, 4548401946811530996L);
        f74.b(2);
        aVar7.f("genderName", 9, null, null).c(11, 955471528622022318L);
        d.b f75 = aVar7.f("classId", 5, null, null);
        f75.c(16, 456831938256504763L);
        f75.b(2);
        aVar7.f("className", 9, null, null).c(13, 8052122487658200050L);
        d.b f76 = aVar7.f("categoryId", 5, null, null);
        f76.c(17, 8998577610638777732L);
        f76.b(2);
        aVar7.f("categoryName", 9, null, null).c(14, 7820390971829599003L);
        aVar7.f("depth", 5, null, null).c(7, 2042897377648571205L);
        aVar7.f("genderKey", 9, null, null).c(21, 3034908139509405722L);
        aVar7.f("classKey", 9, null, null).c(22, 5676067460014020858L);
        aVar7.c();
        d.a aVar8 = new d.a("StoreCache");
        aVar8.d(8, 6637666855836124124L);
        aVar8.e(2, 8321764323385612507L);
        d.b f77 = aVar8.f("id", 6, null, null);
        f77.c(1, 5386009668310404741L);
        f77.b(129);
        aVar8.f("data", 9, null, null).c(2, 8321764323385612507L);
        aVar8.c();
        up.b bVar = dVar.f17334a;
        int e10 = bVar.e("default");
        int a10 = dVar.a(dVar.f17335b);
        bVar.k(9);
        bVar.b(1, e10);
        bVar.a(0, (int) 2);
        up.b bVar2 = dVar.f17334a;
        boolean z10 = bVar2.f32780l;
        bVar2.h(8, 0);
        ByteBuffer byteBuffer = bVar2.f32770a;
        int i10 = bVar2.f32771b - 8;
        bVar2.f32771b = i10;
        byteBuffer.putLong(i10, 1L);
        bVar2.j(2);
        bVar.b(3, a10);
        if (dVar.f17336c != null) {
            bVar.d(4, ac.g.l(bVar, r3.intValue(), dVar.f17337d.longValue()));
        }
        if (dVar.f17338e != null) {
            bVar.d(5, ac.g.l(bVar, r3.intValue(), dVar.f17339f.longValue()));
        }
        if (dVar.f17340g != null) {
            bVar.d(7, ac.g.l(bVar, r3.intValue(), dVar.h.longValue()));
        }
        int f78 = bVar.f();
        bVar.h(bVar.f32772c, 4);
        bVar.h(4, 0);
        int g4 = (bVar.g() - f78) + 4;
        ByteBuffer byteBuffer2 = bVar.f32770a;
        int i11 = bVar.f32771b - 4;
        bVar.f32771b = i11;
        byteBuffer2.putInt(i11, g4);
        bVar.f32770a.position(bVar.f32771b);
        bVar.f32776g = true;
        io.objectbox.b bVar3 = new io.objectbox.b(bVar.i());
        bVar3.a(com.fastretailing.data.bodygram.entity.local.a.f7970c);
        bVar3.a(CouponItem_.__INSTANCE);
        bVar3.a(com.fastretailing.data.order.entity.local.a.f7998c);
        bVar3.a(com.fastretailing.data.product.entity.local.h.f8102c);
        bVar3.a(com.fastretailing.data.product.entity.local.i.f8113c);
        bVar3.a(com.fastretailing.data.product.entity.local.l.f8125c);
        bVar3.a(SearchHistory_.__INSTANCE);
        bVar3.a(com.fastretailing.data.store.entity.local.a.f8166c);
        bVar3.f17332e = 12;
        Context applicationContext = this.f34078a.getApplicationContext();
        if (applicationContext != null) {
            try {
                bVar3.f17331d = applicationContext.getClass().getMethod("getApplicationContext", new Class[0]).invoke(applicationContext, new Object[0]);
                try {
                    Method method = applicationContext.getClass().getMethod("getFilesDir", new Class[0]);
                    File file = (File) method.invoke(applicationContext, new Object[0]);
                    if (file == null) {
                        System.err.println("getFilesDir() returned null - retrying once...");
                        file = (File) method.invoke(applicationContext, new Object[0]);
                    }
                    if (file != null) {
                        if (file.exists()) {
                            File file2 = new File(file, "objectbox");
                            if (!file2.exists()) {
                                file2.mkdir();
                                if (!file2.exists()) {
                                    throw new RuntimeException("Could not init Android base dir at " + file2.getAbsolutePath());
                                }
                            }
                            if (file2.isDirectory()) {
                                if (bVar3.f17329b == null) {
                                    String str = bVar3.f17330c;
                                    if (str == null) {
                                        str = "objectbox";
                                    }
                                    bVar3.f17330c = str;
                                    bVar3.f17329b = new File(file2, str);
                                }
                                return new BoxStore(bVar3);
                            }
                            throw new RuntimeException("Android base dir is not a dir: " + file2.getAbsolutePath());
                        }
                        throw new IllegalStateException("Android files dir does not exist");
                    }
                    throw new IllegalStateException("Android files dir is null");
                } catch (Exception e11) {
                    throw new RuntimeException("Could not init with given Android context (must be sub class of android.content.Context)", e11);
                }
            } catch (Exception e12) {
                throw new RuntimeException("context must be a valid Android Context", e12);
            }
        }
        throw new NullPointerException("Context may not be null");
    }
}
