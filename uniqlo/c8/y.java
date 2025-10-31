package c8;

import com.fastretailing.data.collection.entity.FavoriteWishListItem;
import com.fastretailing.data.collection.entity.FavoritesResult;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.product.entity.Currency;
import com.fastretailing.data.product.entity.DisplayFlag;
import com.fastretailing.data.product.entity.FavoriteItem;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductFlags;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductL2;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductPldSpa;
import com.fastretailing.data.product.entity.ProductRepresentative;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSizeSpa;
import com.fastretailing.data.product.entity.ProductSku;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.SalesPriceSummarySpa;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import com.fastretailing.data.search.entity.StockStatus;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class y<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object> f7296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7297b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7298c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<ProductCache> f7299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7300e;

    public y(t<Object, Object> tVar, int i10, int i11, List<ProductCache> list, boolean z10) {
        this.f7296a = tVar;
        this.f7297b = i10;
        this.f7298c = i11;
        this.f7299d = list;
        this.f7300e = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0832  */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [com.fastretailing.data.product.entity.SalesPriceSummary] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r4v25, types: [com.fastretailing.data.product.entity.local.ProductCache, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v38, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44, types: [com.fastretailing.data.product.entity.ProductFlags$EffectiveTime] */
    /* JADX WARN: Type inference failed for: r5v47, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70 */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        int i10;
        boolean z10;
        ProductSkuCache productSkuCache;
        ProductSkuCache productSkuCache2;
        String str;
        String str2;
        boolean z11;
        boolean z12;
        boolean z13;
        T t7;
        Unit unit;
        boolean z14;
        List<FavoriteWishListItem> wishlist;
        Iterator<T> it;
        Integer num;
        LinkedHashMap linkedHashMap;
        Object obj2;
        String str3;
        String str4;
        String str5;
        SalesPriceSummarySpa.Price base;
        Currency currency;
        Number number;
        SalesPriceSummarySpa.Price base2;
        SalesPriceSummarySpa.Price price;
        boolean z15;
        ArrayList arrayList;
        boolean z16;
        String str6;
        String str7;
        int i11;
        ProductColor productColor;
        ProductSize productSize;
        ProductPld productPld;
        ?? r32;
        int i12;
        InventoryStockStatus inventoryStockStatus;
        ProductL2.Stock stock;
        InventoryStockStatus inventoryStockStatus2;
        List<String> l1Ids;
        String str8;
        String str9;
        ProductRepresentative representative;
        String str10;
        ProductRepresentative representative2;
        String str11;
        ProductRepresentative representative3;
        ProductColor productColor2;
        ProductRepresentative representative4;
        ProductSize productSize2;
        ProductRepresentative representative5;
        ProductPld productPld2;
        ProductRepresentative representative6;
        boolean z17;
        ProductRepresentative representative7;
        boolean z18;
        ProductListImage productListImage;
        ToMany<ProductSkuCache> toMany;
        boolean z19;
        boolean z20;
        boolean z21;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str12;
        ArrayList arrayList4;
        SalesPriceSummarySpa prices;
        ?? r1;
        String str13;
        Currency currency2;
        String code;
        SalesPriceSummarySpa.Price promo;
        SalesPriceSummarySpa.Price base3;
        ?? r52;
        boolean z22;
        long j10;
        T t10;
        ?? r53;
        Long end;
        Currency currency3;
        ProductFlags flags;
        Long l10;
        Integer num2;
        Boolean bool;
        ProductL2.Stock stock2;
        ProductL2.Stock stock3;
        ProductL2.Stock stock4;
        ProductColorSpa color;
        DisplayFlag display;
        ProductPldSpa pld;
        ProductSizeSpa size;
        ProductColorSpa color2;
        ProductColorSpa color3;
        int i13;
        ProductL2.Stock stock5;
        ProductPldSpa pld2;
        ProductSizeSpa size2;
        ProductColorSpa color4;
        ProductL2.Stock stock6;
        Boolean backInStockAvailable;
        ProductFlags flags2;
        SalesPriceSummarySpa.Price promo2;
        SalesPriceSummarySpa.Price promo3;
        Currency currency4;
        List<FavoriteItem> items;
        w7.z pagination;
        Integer d5;
        SPAResponseT serverList = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(serverList, "serverList");
        FavoritesResult favoritesResult = (FavoritesResult) serverList.getResult();
        Integer num3 = 0;
        if (favoritesResult != null && (pagination = favoritesResult.getPagination()) != null && (d5 = pagination.d()) != null) {
            i10 = d5.intValue();
        } else {
            i10 = 0;
        }
        t<Object, Object> tVar = this.f7296a;
        tVar.f7280g = i10;
        Intrinsics.checkNotNullParameter(serverList, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        FavoritesResult favoritesResult2 = (FavoritesResult) serverList.getResult();
        if (favoritesResult2 != null && (items = favoritesResult2.getItems()) != null) {
            for (FavoriteItem favoriteItem : items) {
                List<ProductL2> l2s = favoriteItem.getL2s();
                if (l2s != null) {
                    Iterator<T> it2 = l2s.iterator();
                    while (it2.hasNext()) {
                        linkedHashMap2.put(((ProductL2) it2.next()).getL2Id(), favoriteItem);
                    }
                }
            }
        }
        ArrayList serverList2 = new ArrayList();
        FavoritesResult favoritesResult3 = (FavoritesResult) serverList.getResult();
        if (favoritesResult3 != null && (wishlist = favoritesResult3.getWishlist()) != null) {
            Iterator<T> it3 = wishlist.iterator();
            while (it3.hasNext()) {
                FavoriteWishListItem wishList = (FavoriteWishListItem) it3.next();
                String l2Id = wishList.getL2Id();
                if (linkedHashMap2.containsKey(l2Id)) {
                    FavoriteItem favoriteItem2 = (FavoriteItem) linkedHashMap2.get(l2Id);
                    if (favoriteItem2 != null) {
                        Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                        Intrinsics.checkNotNullParameter(wishList, "wishList");
                        ProductRepresentative representative8 = favoriteItem2.getRepresentative();
                        List<ProductL2> l2s2 = favoriteItem2.getL2s();
                        if (l2s2 != null) {
                            for (ProductL2 productL2 : l2s2) {
                                if (Intrinsics.a(productL2.getL2Id(), wishList.getL2Id())) {
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        productL2 = null;
                        if (productL2 != null) {
                            str3 = productL2.getL2Id();
                        } else {
                            str3 = null;
                        }
                        boolean a10 = Intrinsics.a(str3, wishList.getL2Id());
                        Intrinsics.checkNotNullParameter(wishList, "wishList");
                        if (wishList.isAlterable()) {
                            str4 = "isAlterable";
                        } else {
                            str4 = null;
                        }
                        Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                        Intrinsics.checkNotNullParameter(wishList, "wishList");
                        List<ProductL2> l2s3 = favoriteItem2.getL2s();
                        if (l2s3 != null) {
                            for (ProductL2 productL22 : l2s3) {
                                it = it3;
                                num = num3;
                                if (!Intrinsics.a(productL22.getL2Id(), wishList.getL2Id())) {
                                    it3 = it;
                                    num3 = num;
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        it = it3;
                        num = num3;
                        productL22 = null;
                        Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                        SalesPriceSummarySpa prices2 = favoriteItem2.getPrices();
                        if (prices2 == null || (promo3 = prices2.getPromo()) == null || (currency4 = promo3.getCurrency()) == null || (str5 = currency4.getCode()) == null) {
                            SalesPriceSummarySpa prices3 = favoriteItem2.getPrices();
                            if (prices3 != null && (base = prices3.getBase()) != null && (currency = base.getCurrency()) != null) {
                                str5 = currency.getCode();
                            } else {
                                str5 = null;
                            }
                        }
                        SalesPriceSummarySpa prices4 = favoriteItem2.getPrices();
                        if (prices4 == null || (promo2 = prices4.getPromo()) == null || (number = promo2.getValue()) == null) {
                            SalesPriceSummarySpa prices5 = favoriteItem2.getPrices();
                            if (prices5 != null && (base2 = prices5.getBase()) != null) {
                                number = base2.getValue();
                            } else {
                                number = null;
                            }
                            if (number == null) {
                                number = num;
                            }
                        }
                        SalesPriceSummarySpa prices6 = favoriteItem2.getPrices();
                        if (prices6 != null) {
                            price = prices6.getPromo();
                        } else {
                            price = null;
                        }
                        if (price != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (str5 == null) {
                            str5 = "";
                        }
                        ProductSalesPrice productSalesPrice = new ProductSalesPrice(str5, number.doubleValue(), false, z15, null);
                        if (productL22 != null && (flags2 = productL22.getFlags()) != null) {
                            linkedHashMap = linkedHashMap2;
                            arrayList = com.fastretailing.data.product.entity.local.g.j(flags2, true, null);
                        } else {
                            linkedHashMap = linkedHashMap2;
                            arrayList = null;
                        }
                        if (productL22 != null && (stock6 = productL22.getStock()) != null && (backInStockAvailable = stock6.getBackInStockAvailable()) != null) {
                            z16 = backInStockAvailable.booleanValue();
                        } else {
                            z16 = false;
                        }
                        Boolean bool2 = Boolean.FALSE;
                        boolean isRepresentative = wishList.isRepresentative();
                        if (productL22 != null) {
                            str6 = productL22.getL2Id();
                        } else {
                            str6 = null;
                        }
                        if (productL22 != null) {
                            str7 = productL22.getCommunicationCode();
                        } else {
                            str7 = null;
                        }
                        if (productL22 != null && (color4 = productL22.getColor()) != null) {
                            i11 = 0;
                            productColor = com.fastretailing.data.product.entity.local.g.h(color4, null, false);
                        } else {
                            i11 = 0;
                            productColor = null;
                        }
                        if (productL22 != null && (size2 = productL22.getSize()) != null) {
                            productSize = com.fastretailing.data.product.entity.local.g.m(size2);
                        } else {
                            productSize = null;
                        }
                        if (productL22 != null && (pld2 = productL22.getPld()) != null) {
                            productPld = com.fastretailing.data.product.entity.local.g.k(pld2);
                        } else {
                            productPld = null;
                        }
                        if (productL22 != null) {
                            r32 = productL22.getSales();
                        } else {
                            r32 = i11;
                        }
                        ProductSku productSku = new ProductSku(productSalesPrice, arrayList, z16, null, bool2, isRepresentative, str6, str4, str7, productColor, productSize, productPld, r32, wishList.getDisplay(), a10);
                        if (productL2 != null && (stock5 = productL2.getStock()) != null) {
                            i12 = Intrinsics.a(stock5.isPreOrder(), Boolean.TRUE);
                        } else {
                            i12 = i11;
                        }
                        if (i12 != 0) {
                            Integer quantity = productL2.getStock().getQuantity();
                            if (quantity != null) {
                                i13 = quantity.intValue();
                            } else {
                                i13 = i11;
                            }
                            if (i13 > 0) {
                                inventoryStockStatus2 = InventoryStockStatus.PRE_ORDER;
                                inventoryStockStatus = inventoryStockStatus2;
                                ?? product = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
                                product.s0(favoriteItem2.getProductId());
                                product.t0(favoriteItem2.getProductType());
                                product.q0(favoriteItem2.getPriceGroup());
                                l1Ids = favoriteItem2.getL1Ids();
                                if (l1Ids != null) {
                                    str8 = (String) zr.z.t(l1Ids);
                                } else {
                                    str8 = null;
                                }
                                product.g0(str8);
                                product.n0(favoriteItem2.getName());
                                product.d0(favoriteItem2.getGenderName());
                                if (representative8 == null && (color3 = representative8.getColor()) != null) {
                                    str9 = color3.getDisplayCode();
                                } else {
                                    str9 = null;
                                }
                                product.y0(str9);
                                Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                                Intrinsics.checkNotNullParameter(product, "product");
                                representative = favoriteItem2.getRepresentative();
                                if (representative != null) {
                                    str10 = representative.getL2Id();
                                } else {
                                    str10 = null;
                                }
                                representative2 = favoriteItem2.getRepresentative();
                                if (representative2 != null) {
                                    str11 = representative2.getCommunicationCode();
                                } else {
                                    str11 = null;
                                }
                                representative3 = favoriteItem2.getRepresentative();
                                if (representative3 == null && (color2 = representative3.getColor()) != null) {
                                    productColor2 = com.fastretailing.data.product.entity.local.g.h(color2, product, true);
                                } else {
                                    productColor2 = null;
                                }
                                representative4 = favoriteItem2.getRepresentative();
                                if (representative4 == null && (size = representative4.getSize()) != null) {
                                    productSize2 = com.fastretailing.data.product.entity.local.g.m(size);
                                } else {
                                    productSize2 = null;
                                }
                                representative5 = favoriteItem2.getRepresentative();
                                if (representative5 == null && (pld = representative5.getPld()) != null) {
                                    productPld2 = com.fastretailing.data.product.entity.local.g.k(pld);
                                } else {
                                    productPld2 = null;
                                }
                                representative6 = favoriteItem2.getRepresentative();
                                if (representative6 == null && representative6.getSales()) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                representative7 = favoriteItem2.getRepresentative();
                                if (representative7 == null && (color = representative7.getColor()) != null && (display = color.getDisplay()) != null && display.getShowFlag()) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                product.z0(new ProductBaseSku(str10, str4, str11, productColor2, productSize2, productPld2, z17, z18, a10));
                                Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                                if (favoriteItem2.getImages() == null) {
                                    productListImage = null;
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    Map<String, ProductImageSpa> main = favoriteItem2.getImages().getMain();
                                    ArrayList arrayList6 = new ArrayList(main.size());
                                    for (Map.Entry<String, ProductImageSpa> entry : main.entrySet()) {
                                        arrayList6.add(Boolean.valueOf(arrayList5.add(new ProductImage(entry.getKey(), entry.getValue().getImage(), entry.getValue().getVideo(), null, null, null))));
                                    }
                                    ArrayList arrayList7 = new ArrayList();
                                    Map<String, String> chip = favoriteItem2.getImages().getChip();
                                    ArrayList arrayList8 = new ArrayList(chip.size());
                                    for (Iterator<Map.Entry<String, String>> it4 = chip.entrySet().iterator(); it4.hasNext(); it4 = it4) {
                                        Map.Entry<String, String> next = it4.next();
                                        arrayList8.add(Boolean.valueOf(arrayList7.add(new ProductImage(next.getKey(), next.getValue(), null, null, null, null))));
                                    }
                                    productListImage = new ProductListImage(arrayList5, arrayList7, null);
                                }
                                product.j0(productListImage);
                                toMany = product.skus;
                                if (toMany != null) {
                                    ProductSkuCache g4 = com.fastretailing.data.product.entity.local.g.g(productSku, product, true);
                                    g4.K(wishList.isRepresentative());
                                    g4.G(inventoryStockStatus);
                                    if (productL2 != null && (stock4 = productL2.getStock()) != null) {
                                        l10 = stock4.getEarliestArrivalDate();
                                    } else {
                                        l10 = null;
                                    }
                                    g4.D(l10);
                                    if (productL2 != null && (stock3 = productL2.getStock()) != null) {
                                        num2 = stock3.getQuantity();
                                    } else {
                                        num2 = null;
                                    }
                                    g4.J(num2);
                                    if (productL2 != null && (stock2 = productL2.getStock()) != null) {
                                        bool = stock2.isPreOrder();
                                    } else {
                                        bool = null;
                                    }
                                    g4.H(bool);
                                    toMany.add(g4);
                                }
                                if (productL2 != null) {
                                    z19 = true;
                                    if (productL2.getSales()) {
                                        z20 = true;
                                        product.A0(z20);
                                        if (productL2 == null && productL2.getDisplay() == z19) {
                                            z21 = true;
                                        } else {
                                            z21 = false;
                                        }
                                        product.b0(z21);
                                        Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                                        if (favoriteItem2.getSizes() != null) {
                                            arrayList2 = null;
                                        } else {
                                            arrayList2 = new ArrayList();
                                            List<ProductSizeSpa> sizes = favoriteItem2.getSizes();
                                            ArrayList arrayList9 = new ArrayList(zr.q.i(sizes));
                                            for (ProductSizeSpa productSizeSpa : sizes) {
                                                arrayList9.add(Boolean.valueOf(arrayList2.add(new ProductSize(productSizeSpa.getCode(), productSizeSpa.getDisplayCode(), productSizeSpa.getName(), Boolean.valueOf(!productSizeSpa.getDisplay().getShowFlag())))));
                                            }
                                        }
                                        product.H0(arrayList2);
                                        Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                                        if (favoriteItem2.getPlds() != null) {
                                            arrayList3 = null;
                                        } else {
                                            arrayList3 = new ArrayList();
                                            List<ProductPldSpa> plds = favoriteItem2.getPlds();
                                            ArrayList arrayList10 = new ArrayList(zr.q.i(plds));
                                            for (ProductPldSpa productPldSpa : plds) {
                                                arrayList10.add(Boolean.valueOf(arrayList3.add(new ProductPld(productPldSpa.getCode(), productPldSpa.getDisplayCode(), productPldSpa.getName(), Boolean.valueOf(!productPldSpa.getDisplay().getShowFlag()), null, 16, null))));
                                            }
                                        }
                                        product.p0(arrayList3);
                                        if (productL2 == null && (flags = productL2.getFlags()) != null) {
                                            str12 = null;
                                            arrayList4 = com.fastretailing.data.product.entity.local.g.j(flags, true, null);
                                        } else {
                                            str12 = null;
                                            arrayList4 = null;
                                        }
                                        product.c0(arrayList4);
                                        prices = favoriteItem2.getPrices();
                                        if (prices == null) {
                                            Intrinsics.checkNotNullParameter(prices, "<this>");
                                            SalesPriceSummarySpa.Price promo4 = prices.getPromo();
                                            if (promo4 == null || (currency3 = promo4.getCurrency()) == null || (code = currency3.getCode()) == null) {
                                                SalesPriceSummarySpa.Price base4 = prices.getBase();
                                                if (base4 != null && (currency2 = base4.getCurrency()) != null) {
                                                    code = currency2.getCode();
                                                } else {
                                                    str13 = str12;
                                                    promo = prices.getPromo();
                                                    if (promo != null || (r52 = promo.getValue()) == 0) {
                                                        base3 = prices.getBase();
                                                        if (base3 == null) {
                                                            r52 = base3.getValue();
                                                        } else {
                                                            r52 = str12;
                                                        }
                                                        if (r52 == 0) {
                                                            r52 = num;
                                                        }
                                                    }
                                                    if (prices.getPromo() == null) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    float floatValue = r52.floatValue();
                                                    if (representative8 != null) {
                                                        Intrinsics.checkNotNullParameter(representative8, "<this>");
                                                        Iterator<T> it5 = representative8.getFlags().getPriceFlags().iterator();
                                                        while (true) {
                                                            if (it5.hasNext()) {
                                                                t10 = it5.next();
                                                                if (Intrinsics.a(((ProductFlags.FlagContents) t10).getCode(), "discount")) {
                                                                    break;
                                                                }
                                                            } else {
                                                                t10 = (T) str12;
                                                                break;
                                                            }
                                                        }
                                                        ProductFlags.FlagContents flagContents = t10;
                                                        if (flagContents != null) {
                                                            r53 = flagContents.getEffectiveTime();
                                                        } else {
                                                            r53 = str12;
                                                        }
                                                        if (r53 != 0 && (end = r53.getEnd()) != null) {
                                                            j10 = end.longValue();
                                                            r1 = new SalesPriceSummary(str13, floatValue, z22, j10, null, false, null);
                                                        }
                                                    }
                                                    j10 = 0;
                                                    r1 = new SalesPriceSummary(str13, floatValue, z22, j10, null, false, null);
                                                }
                                            }
                                            str13 = code;
                                            promo = prices.getPromo();
                                            if (promo != null) {
                                            }
                                            base3 = prices.getBase();
                                            if (base3 == null) {
                                            }
                                            if (r52 == 0) {
                                            }
                                            if (prices.getPromo() == null) {
                                            }
                                            float floatValue2 = r52.floatValue();
                                            if (representative8 != null) {
                                            }
                                            j10 = 0;
                                            r1 = new SalesPriceSummary(str13, floatValue2, z22, j10, null, false, null);
                                        } else {
                                            r1 = str12;
                                        }
                                        product.r0(r1);
                                        product.x0(System.currentTimeMillis());
                                        obj2 = product;
                                    }
                                } else {
                                    z19 = true;
                                }
                                z20 = false;
                                product.A0(z20);
                                if (productL2 == null) {
                                }
                                z21 = false;
                                product.b0(z21);
                                Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                                if (favoriteItem2.getSizes() != null) {
                                }
                                product.H0(arrayList2);
                                Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                                if (favoriteItem2.getPlds() != null) {
                                }
                                product.p0(arrayList3);
                                if (productL2 == null) {
                                }
                                str12 = null;
                                arrayList4 = null;
                                product.c0(arrayList4);
                                prices = favoriteItem2.getPrices();
                                if (prices == null) {
                                }
                                product.r0(r1);
                                product.x0(System.currentTimeMillis());
                                obj2 = product;
                            }
                        }
                        if (productL2 != null && (stock = productL2.getStock()) != null) {
                            Intrinsics.checkNotNullParameter(stock, "<this>");
                            StockStatus statusCode = stock.getStatusCode();
                            String transitStatus = stock.getTransitStatus();
                            if (statusCode == StockStatus.IN_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                                inventoryStockStatus2 = InventoryStockStatus.IN_STOCK;
                            } else if (statusCode == StockStatus.OUT_OF_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                                inventoryStockStatus2 = InventoryStockStatus.OUT_OF_STOCK;
                            } else if (statusCode == StockStatus.LOW_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                                inventoryStockStatus2 = InventoryStockStatus.LOW_STOCK;
                            } else if (Intrinsics.a(transitStatus, "MAY_TRANSIT")) {
                                inventoryStockStatus2 = InventoryStockStatus.BACK_ORDER_MAY_TRANSIT;
                            } else if (Intrinsics.a(transitStatus, "WILL_TRANSIT")) {
                                inventoryStockStatus2 = InventoryStockStatus.BACK_ORDER_WILL_TRANSIT;
                            } else {
                                inventoryStockStatus2 = InventoryStockStatus.OUT_OF_STOCK;
                            }
                            inventoryStockStatus = inventoryStockStatus2;
                            ?? product2 = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
                            product2.s0(favoriteItem2.getProductId());
                            product2.t0(favoriteItem2.getProductType());
                            product2.q0(favoriteItem2.getPriceGroup());
                            l1Ids = favoriteItem2.getL1Ids();
                            if (l1Ids != null) {
                            }
                            product2.g0(str8);
                            product2.n0(favoriteItem2.getName());
                            product2.d0(favoriteItem2.getGenderName());
                            if (representative8 == null) {
                            }
                            str9 = null;
                            product2.y0(str9);
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            Intrinsics.checkNotNullParameter(product2, "product");
                            representative = favoriteItem2.getRepresentative();
                            if (representative != null) {
                            }
                            representative2 = favoriteItem2.getRepresentative();
                            if (representative2 != null) {
                            }
                            representative3 = favoriteItem2.getRepresentative();
                            if (representative3 == null) {
                            }
                            productColor2 = null;
                            representative4 = favoriteItem2.getRepresentative();
                            if (representative4 == null) {
                            }
                            productSize2 = null;
                            representative5 = favoriteItem2.getRepresentative();
                            if (representative5 == null) {
                            }
                            productPld2 = null;
                            representative6 = favoriteItem2.getRepresentative();
                            if (representative6 == null) {
                            }
                            z17 = false;
                            representative7 = favoriteItem2.getRepresentative();
                            if (representative7 == null) {
                            }
                            z18 = false;
                            product2.z0(new ProductBaseSku(str10, str4, str11, productColor2, productSize2, productPld2, z17, z18, a10));
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            if (favoriteItem2.getImages() == null) {
                            }
                            product2.j0(productListImage);
                            toMany = product2.skus;
                            if (toMany != null) {
                            }
                            if (productL2 != null) {
                            }
                            z20 = false;
                            product2.A0(z20);
                            if (productL2 == null) {
                            }
                            z21 = false;
                            product2.b0(z21);
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            if (favoriteItem2.getSizes() != null) {
                            }
                            product2.H0(arrayList2);
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            if (favoriteItem2.getPlds() != null) {
                            }
                            product2.p0(arrayList3);
                            if (productL2 == null) {
                            }
                            str12 = null;
                            arrayList4 = null;
                            product2.c0(arrayList4);
                            prices = favoriteItem2.getPrices();
                            if (prices == null) {
                            }
                            product2.r0(r1);
                            product2.x0(System.currentTimeMillis());
                            obj2 = product2;
                        } else {
                            inventoryStockStatus = null;
                            ?? product22 = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
                            product22.s0(favoriteItem2.getProductId());
                            product22.t0(favoriteItem2.getProductType());
                            product22.q0(favoriteItem2.getPriceGroup());
                            l1Ids = favoriteItem2.getL1Ids();
                            if (l1Ids != null) {
                            }
                            product22.g0(str8);
                            product22.n0(favoriteItem2.getName());
                            product22.d0(favoriteItem2.getGenderName());
                            if (representative8 == null) {
                            }
                            str9 = null;
                            product22.y0(str9);
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            Intrinsics.checkNotNullParameter(product22, "product");
                            representative = favoriteItem2.getRepresentative();
                            if (representative != null) {
                            }
                            representative2 = favoriteItem2.getRepresentative();
                            if (representative2 != null) {
                            }
                            representative3 = favoriteItem2.getRepresentative();
                            if (representative3 == null) {
                            }
                            productColor2 = null;
                            representative4 = favoriteItem2.getRepresentative();
                            if (representative4 == null) {
                            }
                            productSize2 = null;
                            representative5 = favoriteItem2.getRepresentative();
                            if (representative5 == null) {
                            }
                            productPld2 = null;
                            representative6 = favoriteItem2.getRepresentative();
                            if (representative6 == null) {
                            }
                            z17 = false;
                            representative7 = favoriteItem2.getRepresentative();
                            if (representative7 == null) {
                            }
                            z18 = false;
                            product22.z0(new ProductBaseSku(str10, str4, str11, productColor2, productSize2, productPld2, z17, z18, a10));
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            if (favoriteItem2.getImages() == null) {
                            }
                            product22.j0(productListImage);
                            toMany = product22.skus;
                            if (toMany != null) {
                            }
                            if (productL2 != null) {
                            }
                            z20 = false;
                            product22.A0(z20);
                            if (productL2 == null) {
                            }
                            z21 = false;
                            product22.b0(z21);
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            if (favoriteItem2.getSizes() != null) {
                            }
                            product22.H0(arrayList2);
                            Intrinsics.checkNotNullParameter(favoriteItem2, "<this>");
                            if (favoriteItem2.getPlds() != null) {
                            }
                            product22.p0(arrayList3);
                            if (productL2 == null) {
                            }
                            str12 = null;
                            arrayList4 = null;
                            product22.c0(arrayList4);
                            prices = favoriteItem2.getPrices();
                            if (prices == null) {
                            }
                            product22.r0(r1);
                            product22.x0(System.currentTimeMillis());
                            obj2 = product22;
                        }
                    } else {
                        it = it3;
                        num = num3;
                        linkedHashMap = linkedHashMap2;
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        serverList2.add(obj2);
                    }
                } else {
                    it = it3;
                    num = num3;
                    linkedHashMap = linkedHashMap2;
                }
                it3 = it;
                num3 = num;
                linkedHashMap2 = linkedHashMap;
            }
        }
        ProductSkuCache productSkuCache3 = null;
        int i14 = this.f7298c;
        if (i14 == 0) {
            i14 = 1;
        }
        int i15 = (this.f7297b / i14) * 999;
        List<ProductCache> localList = this.f7299d;
        Intrinsics.checkNotNullParameter(localList, "localList");
        Intrinsics.checkNotNullParameter(serverList2, "serverList");
        ArrayList arrayList11 = new ArrayList();
        if (this.f7300e) {
            ArrayList arrayList12 = new ArrayList(zr.q.i(serverList2));
            Iterator it6 = serverList2.iterator();
            while (it6.hasNext()) {
                ProductCache productCache = (ProductCache) it6.next();
                Iterator<T> it7 = localList.iterator();
                while (true) {
                    if (it7.hasNext()) {
                        t7 = it7.next();
                        ProductCache productCache2 = (ProductCache) t7;
                        if (Intrinsics.a(productCache2.o(), productCache.o()) && Intrinsics.a(productCache2.q(), productCache.q())) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            break;
                        }
                    } else {
                        t7 = (T) null;
                        break;
                    }
                }
                ProductCache productCache3 = t7;
                if (productCache3 != null) {
                    productCache.E0(productCache3.M());
                    productCache.K0(productCache3.S());
                    unit = Unit.f21786a;
                } else {
                    unit = null;
                }
                arrayList12.add(unit);
            }
        }
        ArrayList d10 = h.d(serverList2);
        ArrayList d11 = h.d(localList);
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (i16 >= 0 && i16 < d10.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i18 = i15 + i17;
                ProductCache productCache4 = (ProductCache) d10.get(i16);
                if (d11.size() <= i17) {
                    h.a(productCache4, arrayList11, i18);
                } else {
                    ProductCache productCache5 = (ProductCache) d11.get(i17);
                    ToMany<ProductSkuCache> toMany2 = productCache5.skus;
                    if (toMany2 != null) {
                        productSkuCache = (ProductSkuCache) zr.z.t(toMany2);
                    } else {
                        productSkuCache = productSkuCache3;
                    }
                    ToMany<ProductSkuCache> toMany3 = productCache4.skus;
                    if (toMany3 != null) {
                        productSkuCache2 = (ProductSkuCache) zr.z.t(toMany3);
                    } else {
                        productSkuCache2 = productSkuCache3;
                    }
                    if (Intrinsics.a(productCache5.o(), productCache4.o())) {
                        if (productSkuCache != null) {
                            str = productSkuCache.i();
                        } else {
                            str = null;
                        }
                        if (productSkuCache2 != null) {
                            str2 = productSkuCache2.i();
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.a(str, str2)) {
                            if (productSkuCache != null) {
                                z11 = true;
                                if (productSkuCache.u()) {
                                    z12 = true;
                                    if (z12) {
                                        if (productSkuCache2 != null && productSkuCache2.u() == z11) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        if (z13) {
                                            h.a(productCache4, arrayList11, i18);
                                        }
                                    }
                                    h.b(productSkuCache, arrayList11, productCache5, productSkuCache2, productCache4, i18);
                                }
                            } else {
                                z11 = true;
                            }
                            z12 = false;
                            if (z12) {
                            }
                            h.b(productSkuCache, arrayList11, productCache5, productSkuCache2, productCache4, i18);
                        }
                    }
                    if (h.b(productSkuCache, arrayList11, productCache5, productSkuCache2, productCache4, i18)) {
                        i16--;
                    }
                }
                i17++;
                i16++;
                productSkuCache3 = null;
            } else {
                return tVar.f7274a.b(localList, arrayList11);
            }
        }
    }
}
