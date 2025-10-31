package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.product.entity.Currency;
import com.fastretailing.data.product.entity.DisplayFlag;
import com.fastretailing.data.product.entity.FeatureImage;
import com.fastretailing.data.product.entity.L2;
import com.fastretailing.data.product.entity.L2Alterations;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.fastretailing.data.product.entity.LimitedPurchaseDescriptionKind;
import com.fastretailing.data.product.entity.Model;
import com.fastretailing.data.product.entity.ModelProduct;
import com.fastretailing.data.product.entity.ModelSize;
import com.fastretailing.data.product.entity.NextModelProduct;
import com.fastretailing.data.product.entity.NextModelProductsSpa;
import com.fastretailing.data.product.entity.ProductAlteration;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductFlags;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductImagesSpa;
import com.fastretailing.data.product.entity.ProductItem;
import com.fastretailing.data.product.entity.ProductKingPromotion;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductListImageSpa;
import com.fastretailing.data.product.entity.ProductMaterial;
import com.fastretailing.data.product.entity.ProductMultiBuy;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductPldSpa;
import com.fastretailing.data.product.entity.ProductPriceSpa;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductRepresentative;
import com.fastretailing.data.product.entity.ProductResult;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSizeSpa;
import com.fastretailing.data.product.entity.ProductSku;
import com.fastretailing.data.product.entity.ProductSubImage;
import com.fastretailing.data.product.entity.ProductTag;
import com.fastretailing.data.product.entity.PurchaseLimit;
import com.fastretailing.data.product.entity.RecommendedResponseV1;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.SalesPriceSummarySpa;
import com.fastretailing.data.product.entity.SimilarProductColor;
import com.fastretailing.data.product.entity.SimilarProductItem;
import com.fastretailing.data.product.entity.SimilarProductsResult;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.l0;
import zr.p;
import zr.q;
import zr.z;

/* compiled from: ProductCache.kt */
/* loaded from: classes.dex */
public final class g {
    public static final ArrayList a(List list) {
        Map map;
        ProductImageSpa.ModelProduct modelProduct;
        String str;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ProductImageSpa.Model model = (ProductImageSpa.Model) it.next();
            Map<String, ProductImageSpa.ModelSize> modelSize = model.getModelSize();
            if (modelSize != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry<String, ProductImageSpa.ModelSize> entry : modelSize.entrySet()) {
                    arrayList2.add(new Pair(entry.getKey(), new ModelSize(entry.getValue().getHeight(), entry.getValue().getBustSize(), entry.getValue().getWaistSize(), entry.getValue().getHipSize())));
                }
                map = l0.i(arrayList2);
            } else {
                map = null;
            }
            List<ProductImageSpa.ModelProduct> products = model.getProducts();
            if (products != null) {
                modelProduct = (ProductImageSpa.ModelProduct) z.v(products);
            } else {
                modelProduct = null;
            }
            if (modelProduct != null) {
                str = modelProduct.getSizeCode();
            } else {
                str = null;
            }
            arrayList.add(new Model(map, new ModelProduct(str)));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    @NotNull
    public static final ProductCache b(@NotNull ProductDetailResult responseResult, String str, SimilarProductsResult similarProductsResult) {
        ArrayList arrayList;
        ProductKingPromotion productKingPromotion;
        String str2;
        String str3;
        String str4;
        ProductColor productColor;
        ProductSize productSize;
        ProductPld productPld;
        boolean z10;
        boolean z11;
        ArrayList arrayList2;
        boolean z12;
        String str5;
        ?? r62;
        ArrayList arrayList3;
        String str6;
        ArrayList arrayList4;
        String str7;
        ProductColorSpa color;
        List<SimilarProductItem> items;
        SalesPriceSummary salesPriceSummary;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ProductFlags flags;
        String str8;
        ArrayList arrayList7;
        String str9;
        ProductSalesPrice productSalesPrice;
        ProductColor productColor2;
        ProductSize productSize2;
        ProductPld productPld2;
        boolean z13;
        Integer num;
        Integer num2;
        int min;
        LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind;
        LimitedPurchase limitedPurchase;
        String str10;
        String str11;
        Currency currency;
        Number number;
        String str12;
        boolean z14;
        boolean z15;
        Currency currency2;
        Integer groupId;
        ProductFlags flags2;
        ProductColorSpa color2;
        DisplayFlag display;
        ProductPldSpa pld;
        ProductSizeSpa size;
        ProductColorSpa color3;
        L2 l22;
        L2Alterations alterations;
        Integer groupId2;
        Map<String, String> feature;
        Map<String, String> chip;
        Map<String, ProductImageSpa> main;
        List<ProductImageSpa> sub;
        Intrinsics.checkNotNullParameter(responseResult, "<this>");
        ProductImagesSpa images = responseResult.getImages();
        if (images != null && (sub = images.getSub()) != null) {
            List<ProductImageSpa> list = sub;
            arrayList = new ArrayList(q.i(list));
            for (ProductImageSpa productImageSpa : list) {
                Intrinsics.checkNotNullParameter(productImageSpa, "<this>");
                arrayList.add(new ProductSubImage(productImageSpa.getImage(), productImageSpa.getVideo(), null, null, a(productImageSpa.getModel())));
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayList8 = new ArrayList();
        List<ProductSizeSpa> sizes = responseResult.getSizes();
        if (sizes != null) {
            Iterator<T> it = sizes.iterator();
            while (it.hasNext()) {
                arrayList8.add(m((ProductSizeSpa) it.next()));
            }
            Unit unit = Unit.f21786a;
        }
        ArrayList arrayList9 = new ArrayList();
        List<ProductPldSpa> plds = responseResult.getPlds();
        if (plds != null) {
            Iterator<T> it2 = plds.iterator();
            while (it2.hasNext()) {
                arrayList9.add(k((ProductPldSpa) it2.next()));
            }
            Unit unit2 = Unit.f21786a;
        }
        ArrayList arrayList10 = new ArrayList();
        ProductImagesSpa images2 = responseResult.getImages();
        if (images2 != null && (main = images2.getMain()) != null) {
            for (Map.Entry<String, ProductImageSpa> entry : main.entrySet()) {
                String code = entry.getKey();
                ProductImageSpa value = entry.getValue();
                Intrinsics.checkNotNullParameter(value, "<this>");
                Intrinsics.checkNotNullParameter(code, "code");
                arrayList10.add(new ProductImage(code, value.getImage(), value.getVideo(), "", null, a(value.getModel())));
            }
            Unit unit3 = Unit.f21786a;
        }
        ArrayList arrayList11 = new ArrayList();
        ProductImagesSpa images3 = responseResult.getImages();
        if (images3 != null && (chip = images3.getChip()) != null) {
            for (Map.Entry<String, String> entry2 : chip.entrySet()) {
                arrayList11.add(new ProductImage(entry2.getKey(), entry2.getValue(), null, null, null, null));
            }
            Unit unit4 = Unit.f21786a;
        }
        ArrayList arrayList12 = new ArrayList();
        ProductImagesSpa images4 = responseResult.getImages();
        if (images4 != null && (feature = images4.getFeature()) != null) {
            for (Map.Entry<String, String> entry3 : feature.entrySet()) {
                arrayList12.add(new FeatureImage(entry3.getKey(), entry3.getValue()));
            }
            Unit unit5 = Unit.f21786a;
        }
        ProductMaterial productMaterial = new ProductMaterial(responseResult.getCareInstruction(), responseResult.getComposition(), responseResult.getSizeInformation(), responseResult.getWashingInformation(), responseResult.getDesignDetail(), responseResult.getFreeInformation(), null, null, null, responseResult.getFreeInformation());
        ProductMultiBuy productMultiBuy = new ProductMultiBuy(responseResult.getPromoId(), null, null);
        ProductListImage productListImage = new ProductListImage(arrayList10, arrayList11, arrayList12);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<L2> l2s = responseResult.getL2s();
        if (l2s != null) {
            for (L2 l23 : l2s) {
                L2Alterations alterations2 = l23.getAlterations();
                if (alterations2 != null) {
                    Integer groupId3 = alterations2.getGroupId();
                    if (groupId3 != null) {
                        linkedHashMap.put(String.valueOf(l23.getL2Id()), new ProductAlteration(String.valueOf(groupId3.intValue()), alterations2.getPosition(), alterations2.getUnit(), alterations2.getRequired(), alterations2.getMethods()));
                        Unit unit6 = Unit.f21786a;
                    }
                    Unit unit7 = Unit.f21786a;
                }
            }
            Unit unit8 = Unit.f21786a;
        }
        if (responseResult.getPromoId() == null && responseResult.getPromoConditionText() == null) {
            productKingPromotion = null;
        } else {
            productKingPromotion = new ProductKingPromotion(responseResult.getPromoId(), responseResult.getPromoConditionText());
        }
        ProductRepresentative representative = responseResult.getRepresentative();
        if (representative != null) {
            str2 = representative.getL2Id();
        } else {
            str2 = null;
        }
        List<L2> l2s2 = responseResult.getL2s();
        if (l2s2 != null && (l22 = (L2) z.v(l2s2)) != null && (alterations = l22.getAlterations()) != null && (groupId2 = alterations.getGroupId()) != null) {
            str3 = groupId2.toString();
        } else {
            str3 = null;
        }
        ProductRepresentative representative2 = responseResult.getRepresentative();
        if (representative2 != null) {
            str4 = representative2.getCommunicationCode();
        } else {
            str4 = null;
        }
        ProductRepresentative representative3 = responseResult.getRepresentative();
        if (representative3 != null && (color3 = representative3.getColor()) != null) {
            productColor = h(color3, null, false);
        } else {
            productColor = null;
        }
        ProductRepresentative representative4 = responseResult.getRepresentative();
        if (representative4 != null && (size = representative4.getSize()) != null) {
            productSize = m(size);
        } else {
            productSize = null;
        }
        ProductRepresentative representative5 = responseResult.getRepresentative();
        if (representative5 != null && (pld = representative5.getPld()) != null) {
            productPld = k(pld);
        } else {
            productPld = null;
        }
        ProductRepresentative representative6 = responseResult.getRepresentative();
        if (representative6 != null && (color2 = representative6.getColor()) != null && (display = color2.getDisplay()) != null) {
            z10 = display.getShowFlag();
        } else {
            z10 = false;
        }
        ProductRepresentative representative7 = responseResult.getRepresentative();
        if (representative7 != null) {
            z11 = representative7.getSales();
        } else {
            z11 = false;
        }
        ProductBaseSku productBaseSku = new ProductBaseSku(str2, str3, str4, productColor, productSize, productPld, z11, z10, false);
        ArrayList arrayList13 = new ArrayList();
        List<NextModelProductsSpa> nextModelProducts = responseResult.getNextModelProducts();
        if (nextModelProducts != null) {
            for (NextModelProductsSpa nextModelProductsSpa : nextModelProducts) {
                Intrinsics.checkNotNullParameter(nextModelProductsSpa, "<this>");
                arrayList13.add(new NextModelProduct(nextModelProductsSpa.getId(), nextModelProductsSpa.getPriceGroup()));
            }
            Unit unit9 = Unit.f21786a;
        }
        ProductCache product = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
        product.I0(arrayList);
        product.X(null);
        product.D0(responseResult.getShortDescription());
        product.k0(responseResult.getLongDescription());
        product.Z(null);
        product.w0(responseResult.getRating());
        product.G0(responseResult.getSizeInformation());
        product.F0(responseResult.getSizeChartUrl());
        product.m0(productMultiBuy);
        product.f0(productKingPromotion);
        ProductRepresentative representative8 = responseResult.getRepresentative();
        if (representative8 != null && (flags2 = representative8.getFlags()) != null) {
            arrayList2 = j(flags2, true, responseResult.getPromotionText());
        } else {
            arrayList2 = null;
        }
        product.c0(arrayList2);
        product.l0(productMaterial);
        product.h0(responseResult.getL1Ids());
        Boolean writeReviewAvailable = responseResult.getWriteReviewAvailable();
        if (writeReviewAvailable != null) {
            z12 = writeReviewAvailable.booleanValue();
        } else {
            z12 = false;
        }
        product.L0(z12);
        product.s0(responseResult.getProductId());
        product.t0(responseResult.getProductType());
        product.q0(str);
        List<String> l1Ids = responseResult.getL1Ids();
        if (l1Ids != null) {
            str5 = (String) z.v(l1Ids);
        } else {
            str5 = null;
        }
        product.g0(str5);
        product.n0(responseResult.getName());
        product.d0(responseResult.getGenderName());
        product.z0(productBaseSku);
        product.j0(productListImage);
        product.A0(productBaseSku.getSalesAvailable());
        product.b0(productBaseSku.getDisplayAvailable());
        product.H0(arrayList8);
        product.p0(arrayList9);
        product.V(linkedHashMap);
        product.u0(responseResult.getPromoConditionText());
        List<ProductColorSpa> colors = responseResult.getColors();
        if (colors != null) {
            for (ProductColorSpa productColorSpa : colors) {
                ToMany<ProductColorCache> toMany = product.colors;
                if (toMany != null) {
                    toMany.add(f(h(productColorSpa, null, false), product, false));
                }
            }
            r62 = 0;
            Unit unit10 = Unit.f21786a;
        } else {
            r62 = 0;
        }
        List<L2> l2s3 = responseResult.getL2s();
        if (l2s3 != null) {
            for (L2 l24 : l2s3) {
                ToMany<ProductSkuCache> toMany2 = product.skus;
                if (toMany2 != null) {
                    Intrinsics.checkNotNullParameter(l24, "<this>");
                    Intrinsics.checkNotNullParameter(product, "product");
                    Intrinsics.checkNotNullParameter(responseResult, "responseResult");
                    ProductRepresentative representative9 = responseResult.getRepresentative();
                    PurchaseLimit purchaseLimit = responseResult.getPurchaseLimit();
                    if (representative9 != null) {
                        str8 = representative9.getL2Id();
                    } else {
                        str8 = null;
                    }
                    boolean a10 = Intrinsics.a(str8, l24.getL2Id());
                    ProductFlags flags3 = l24.getFlags();
                    if (flags3 != null) {
                        arrayList7 = j(flags3, a10, responseResult.getPromotionText());
                    } else {
                        arrayList7 = null;
                    }
                    String l2Id = l24.getL2Id();
                    L2Alterations alterations3 = l24.getAlterations();
                    if (alterations3 != null && (groupId = alterations3.getGroupId()) != null) {
                        str9 = groupId.toString();
                    } else {
                        str9 = null;
                    }
                    String communicationCode = l24.getCommunicationCode();
                    Boolean backInStockAvailable = l24.getBackInStockAvailable();
                    SalesPriceSummarySpa prices = l24.getPrices();
                    if (prices != null) {
                        Intrinsics.checkNotNullParameter(prices, "<this>");
                        SalesPriceSummarySpa.Price promo = prices.getPromo();
                        if (promo == null || (currency2 = promo.getCurrency()) == null || (str11 = currency2.getCode()) == null) {
                            SalesPriceSummarySpa.Price base = prices.getBase();
                            if (base != null && (currency = base.getCurrency()) != null) {
                                str11 = currency.getCode();
                            } else {
                                str11 = null;
                            }
                        }
                        SalesPriceSummarySpa.Price promo2 = prices.getPromo();
                        if (promo2 == null || (number = promo2.getValue()) == null) {
                            SalesPriceSummarySpa.Price base2 = prices.getBase();
                            if (base2 != null) {
                                number = base2.getValue();
                            } else {
                                number = null;
                            }
                            if (number == null) {
                                number = Integer.valueOf((int) r62);
                            }
                        }
                        if (str11 == null) {
                            str12 = "";
                        } else {
                            str12 = str11;
                        }
                        double doubleValue = number.doubleValue();
                        if (prices.getPromo() != null) {
                            z14 = true;
                        } else {
                            z14 = r62;
                        }
                        if (prices.getPromo() != null) {
                            z15 = true;
                        } else {
                            z15 = r62;
                        }
                        productSalesPrice = new ProductSalesPrice(str12, doubleValue, z14, z15, null);
                    } else {
                        productSalesPrice = null;
                    }
                    ProductColorSpa color4 = l24.getColor();
                    if (color4 != null) {
                        productColor2 = h(color4, null, r62);
                    } else {
                        productColor2 = null;
                    }
                    ProductSizeSpa size2 = l24.getSize();
                    if (size2 != null) {
                        productSize2 = m(size2);
                    } else {
                        productSize2 = null;
                    }
                    ProductPldSpa pld2 = l24.getPld();
                    if (pld2 != null) {
                        productPld2 = k(pld2);
                    } else {
                        productPld2 = null;
                    }
                    Boolean sales = l24.getSales();
                    if (sales != null) {
                        z13 = sales.booleanValue();
                    } else {
                        z13 = r62;
                    }
                    if (purchaseLimit != null) {
                        num = purchaseLimit.getProductLimit();
                    } else {
                        num = null;
                    }
                    if (purchaseLimit != null) {
                        num2 = purchaseLimit.getColorLimit();
                    } else {
                        num2 = null;
                    }
                    if (num == null && num2 == null) {
                        limitedPurchase = new LimitedPurchase(10, "", null, null, 12, null);
                    } else {
                        ArrayList arrayList14 = new ArrayList();
                        if (num != null && num2 != null) {
                            Integer[] numArr = new Integer[3];
                            numArr[r62] = 10;
                            numArr[1] = num;
                            numArr[2] = num2;
                            int intValue = ((Number) z.t(z.F(p.e(numArr)))).intValue();
                            LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind2 = LimitedPurchaseDescriptionKind.ProductColor;
                            arrayList14.add(String.valueOf(Math.min(num2.intValue(), 10)));
                            arrayList14.add(String.valueOf(Math.min(num.intValue(), 10)));
                            min = intValue;
                            limitedPurchaseDescriptionKind = limitedPurchaseDescriptionKind2;
                        } else if (num != null) {
                            min = Math.min(10, num.intValue());
                            limitedPurchaseDescriptionKind = LimitedPurchaseDescriptionKind.Product;
                            arrayList14.add(String.valueOf(min));
                        } else {
                            Intrinsics.c(num2);
                            min = Math.min(10, num2.intValue());
                            limitedPurchaseDescriptionKind = LimitedPurchaseDescriptionKind.Color;
                            arrayList14.add(String.valueOf(min));
                        }
                        if (min < 0) {
                            min = r62;
                            limitedPurchaseDescriptionKind = null;
                        }
                        limitedPurchase = new LimitedPurchase(min, "", limitedPurchaseDescriptionKind, arrayList14);
                    }
                    if (representative9 != null) {
                        str10 = representative9.getL2Id();
                    } else {
                        str10 = null;
                    }
                    ProductSkuCache productSkuCache = new ProductSkuCache(0L, l2Id, str9, communicationCode, backInStockAvailable, l24.getSearchInStoresAvailable(), productSalesPrice, productColor2, productSize2, productPld2, arrayList7, z13, true, false, null, null, null, limitedPurchase, Intrinsics.a(str10, l24.getL2Id()), null, null, null, null, null, null, 33144833, null);
                    ToOne<ProductCache> toOne = productSkuCache.product;
                    if (toOne != null) {
                        toOne.c(product);
                    }
                    toMany2.add(productSkuCache);
                }
            }
            Unit unit11 = Unit.f21786a;
        }
        product.o0(arrayList13);
        List<ProductTag> tags = responseResult.getTags();
        if (tags != null) {
            List<ProductTag> list2 = tags;
            arrayList3 = new ArrayList(q.i(list2));
            for (ProductTag productTag : list2) {
                Intrinsics.checkNotNullParameter(productTag, "<this>");
                arrayList3.add(new m(productTag.getGroup(), productTag.getTag(), productTag.getGroupName(), productTag.getTagName(), productTag.getDisplay()));
            }
        } else {
            arrayList3 = null;
        }
        product.K0(arrayList3);
        if (similarProductsResult != null && (items = similarProductsResult.getItems()) != null) {
            List<SimilarProductItem> list3 = items;
            arrayList4 = new ArrayList(q.i(list3));
            for (SimilarProductItem similarProductItem : list3) {
                Intrinsics.checkNotNullParameter(similarProductItem, "<this>");
                List<SimilarProductColor> colors2 = similarProductItem.getColors();
                String genderCategory = similarProductItem.getGenderCategory();
                ProductListImageSpa images5 = similarProductItem.getImages();
                String l1Id = similarProductItem.getL1Id();
                String name = similarProductItem.getName();
                List<ProductPld> plds2 = similarProductItem.getPlds();
                ProductPriceSpa prices2 = similarProductItem.getPrices();
                if (prices2 != null) {
                    salesPriceSummary = n(prices2);
                } else {
                    salesPriceSummary = null;
                }
                String productId = similarProductItem.getProductId();
                String productType = similarProductItem.getProductType();
                String priceGroup = similarProductItem.getPriceGroup();
                ProductRating rating = similarProductItem.getRating();
                ProductRepresentative representative10 = similarProductItem.getRepresentative();
                String promotionText = similarProductItem.getPromotionText();
                List<ProductSizeSpa> sizes2 = similarProductItem.getSizes();
                if (sizes2 != null) {
                    List<ProductSizeSpa> list4 = sizes2;
                    ArrayList arrayList15 = new ArrayList(q.i(list4));
                    Iterator<T> it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList15.add(m((ProductSizeSpa) it3.next()));
                    }
                    arrayList5 = arrayList15;
                } else {
                    arrayList5 = null;
                }
                ProductRepresentative representative11 = similarProductItem.getRepresentative();
                if (representative11 != null && (flags = representative11.getFlags()) != null) {
                    arrayList6 = j(flags, true, null);
                } else {
                    arrayList6 = null;
                }
                arrayList4.add(new n(colors2, genderCategory, images5, l1Id, name, plds2, salesPriceSummary, productId, productType, priceGroup, rating, representative10, promotionText, arrayList5, arrayList6, similarProductItem.getStoreStockOnly(), similarProductItem.getTags()));
            }
            str6 = null;
        } else {
            str6 = null;
            arrayList4 = null;
        }
        product.E0(arrayList4);
        product.W(responseResult.getBreadcrumbs());
        ProductRepresentative representative12 = responseResult.getRepresentative();
        if (representative12 != null && (color = representative12.getColor()) != null) {
            str7 = color.getDisplayCode();
        } else {
            str7 = str6;
        }
        product.y0(str7);
        product.v0(responseResult.getPromoId());
        product.Y(responseResult.getCmsPromotionalMessage());
        product.a0(responseResult.getDesignDetail());
        return product;
    }

    @NotNull
    public static final ProductCache c(@NotNull ProductItem productItem) {
        List<ProductSubImage> list;
        ArrayList arrayList;
        boolean z10;
        boolean z11;
        ProductSize productSize;
        ProductPld productPld;
        DisplayFlag display;
        ProductImageSpa.Model model;
        List<ProductImageSpa.ModelProduct> products;
        ProductImageSpa.ModelProduct modelProduct;
        ProductImageSpa.Model model2;
        Map<String, ProductImageSpa.ModelSize> modelSize;
        ProductImageSpa.ModelSize modelSize2;
        ProductImageSpa.Model model3;
        ProductImageSpa.ModelProduct modelProduct2;
        String str;
        String str2;
        Map<String, ProductImageSpa.ModelSize> modelSize3;
        Set<String> keySet;
        List<ProductImageSpa.ModelProduct> products2;
        ProductImageSpa.ModelProduct modelProduct3;
        Map<String, ProductImageSpa.ModelSize> modelSize4;
        ProductImageSpa.ModelSize modelSize5;
        List<ProductImageSpa.ModelProduct> products3;
        Intrinsics.checkNotNullParameter(productItem, "<this>");
        ProductCache product = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
        List<ProductImageSpa> sub = productItem.getImages().getSub();
        if (sub != null) {
            List<ProductImageSpa> list2 = sub;
            ArrayList arrayList2 = new ArrayList(q.i(list2));
            for (ProductImageSpa productImageSpa : list2) {
                List<ProductImageSpa.Model> model4 = productImageSpa.getModel();
                if (model4 != null) {
                    model3 = (ProductImageSpa.Model) z.v(model4);
                } else {
                    model3 = null;
                }
                if (model3 != null && (products3 = model3.getProducts()) != null) {
                    modelProduct2 = (ProductImageSpa.ModelProduct) z.v(products3);
                } else {
                    modelProduct2 = null;
                }
                if (model3 != null && (modelSize4 = model3.getModelSize()) != null && (modelSize5 = modelSize4.get("universal")) != null) {
                    modelSize5.getHeight();
                }
                if (model3 != null && (products2 = model3.getProducts()) != null && (modelProduct3 = products2.get(0)) != null) {
                    modelProduct3.getSizeCode();
                }
                String image = productImageSpa.getImage();
                String video = productImageSpa.getVideo();
                if (model3 != null && (modelSize3 = model3.getModelSize()) != null && (keySet = modelSize3.keySet()) != null) {
                    str = (String) z.u(keySet);
                } else {
                    str = null;
                }
                if (modelProduct2 != null) {
                    str2 = modelProduct2.getSizeCode();
                } else {
                    str2 = null;
                }
                arrayList2.add(new ProductSubImage(image, video, str, str2, null));
            }
            list = z.M(arrayList2);
        } else {
            list = null;
        }
        product.I0(list);
        product.w0(new ProductRating((float) productItem.getRating().getAverage(), Integer.valueOf(productItem.getRating().getCount()), 0.0f, null));
        product.m0(new ProductMultiBuy(null, null, productItem.getPromotionText()));
        product.f0(new ProductKingPromotion(null, productItem.getPromotionText()));
        ProductFlags flags = productItem.getRepresentative().getFlags();
        if (flags != null) {
            arrayList = j(flags, true, productItem.getPromotionText());
        } else {
            arrayList = null;
        }
        product.c0(arrayList);
        product.h0(zr.o.b(productItem.getL1Id()));
        product.r0(n(productItem.getPrices()));
        product.s0(productItem.getProductId());
        product.q0(productItem.getPriceGroup());
        product.g0(productItem.getL1Id());
        product.n0(productItem.getName());
        product.d0(productItem.getGenderName());
        Map<String, ProductImageSpa> main = productItem.getImages().getMain();
        ArrayList arrayList3 = new ArrayList(main.size());
        for (Map.Entry<String, ProductImageSpa> entry : main.entrySet()) {
            List<ProductImageSpa.Model> model5 = entry.getValue().getModel();
            if (model5 != null && (model2 = (ProductImageSpa.Model) z.v(model5)) != null && (modelSize = model2.getModelSize()) != null && (modelSize2 = modelSize.get("universal")) != null) {
                modelSize2.getHeight();
            }
            List<ProductImageSpa.Model> model6 = entry.getValue().getModel();
            if (model6 != null && (model = (ProductImageSpa.Model) z.v(model6)) != null && (products = model.getProducts()) != null && (modelProduct = products.get(0)) != null) {
                modelProduct.getSizeCode();
            }
            arrayList3.add(new ProductImage(entry.getKey(), entry.getValue().getImage(), entry.getValue().getVideo(), null, null, null));
        }
        List M = z.M(arrayList3);
        Map<String, String> chip = productItem.getImages().getChip();
        ArrayList arrayList4 = new ArrayList(chip.size());
        for (Map.Entry<String, String> entry2 : chip.entrySet()) {
            arrayList4.add(new ProductImage(entry2.getKey(), entry2.getValue(), null, null, null, null));
        }
        List M2 = z.M(arrayList4);
        Map<String, String> features = productItem.getImages().getFeatures();
        ArrayList arrayList5 = new ArrayList(features.size());
        for (Map.Entry<String, String> entry3 : features.entrySet()) {
            arrayList5.add(new FeatureImage(entry3.getKey(), entry3.getValue()));
        }
        product.j0(new ProductListImage(M, M2, z.M(arrayList5)));
        if (productItem.getRepresentative().getSales()) {
            z10 = true;
        } else {
            z10 = false;
        }
        product.A0(z10);
        ProductColorSpa color = productItem.getRepresentative().getColor();
        if (color != null && (display = color.getDisplay()) != null && display.getShowFlag()) {
            z11 = true;
        } else {
            z11 = false;
        }
        product.b0(z11);
        List<ProductSizeSpa> sizes = productItem.getSizes();
        ArrayList arrayList6 = new ArrayList(q.i(sizes));
        for (ProductSizeSpa productSizeSpa : sizes) {
            arrayList6.add(new ProductSize(productSizeSpa.getCode(), productSizeSpa.getDisplayCode(), productSizeSpa.getName(), Boolean.valueOf(!productSizeSpa.getDisplay().getShowFlag())));
        }
        product.H0(z.M(arrayList6));
        List<ProductPldSpa> plds = productItem.getPlds();
        ArrayList arrayList7 = new ArrayList(q.i(plds));
        for (ProductPldSpa productPldSpa : plds) {
            arrayList7.add(new ProductPld(productPldSpa.getCode(), productPldSpa.getDisplayCode(), productPldSpa.getName(), Boolean.valueOf(!productPldSpa.getDisplay().getShowFlag()), null, 16, null));
        }
        product.p0(z.M(arrayList7));
        ToMany<ProductColorCache> toMany = product.colors;
        if (toMany != null) {
            List<ProductColorSpa> colors = productItem.getColors();
            ArrayList arrayList8 = new ArrayList(q.i(colors));
            for (ProductColorSpa productColorSpa : colors) {
                arrayList8.add(new ProductColorCache(0L, productColorSpa.getCode(), productColorSpa.getDisplayCode(), productColorSpa.getFilterCode(), productColorSpa.getName(), Boolean.valueOf(!productColorSpa.getDisplay().getShowFlag()), null, null, null, null, null, 1985, null));
            }
            toMany.addAll(arrayList8);
        }
        ProductRepresentative representative = productItem.getRepresentative();
        ToMany<ProductSkuCache> toMany2 = product.skus;
        if (toMany2 != null) {
            Intrinsics.checkNotNullParameter(representative, "<this>");
            Intrinsics.checkNotNullParameter(product, "product");
            String l2Id = representative.getL2Id();
            String communicationCode = representative.getCommunicationCode();
            boolean sales = representative.getSales();
            ProductColor h = h(representative.getColor(), product, false);
            ProductSizeSpa size = representative.getSize();
            if (size != null) {
                productSize = m(size);
            } else {
                productSize = null;
            }
            ProductPldSpa pld = representative.getPld();
            if (pld != null) {
                productPld = k(pld);
            } else {
                productPld = null;
            }
            ProductSkuCache productSkuCache = new ProductSkuCache(0L, l2Id, null, communicationCode, null, null, null, h, productSize, productPld, null, sales, representative.getColor().getDisplay().getShowFlag(), false, null, null, null, null, false, null, null, null, null, null, null, 33539185, null);
            ToOne<ProductCache> toOne = productSkuCache.product;
            if (toOne != null) {
                toOne.c(product);
            }
            toMany2.add(productSkuCache);
        }
        Unit unit = Unit.f21786a;
        return product;
    }

    @NotNull
    public static final ProductCache d(@NotNull ProductResult productResult) {
        Intrinsics.checkNotNullParameter(productResult, "<this>");
        ProductCache productCache = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
        productCache.I0(productResult.getSubImages());
        productCache.X(productResult.getCatchCopy());
        productCache.D0(productResult.getShortDescription());
        productCache.k0(productResult.getLongDescription());
        productCache.Z(productResult.getCustomerServiceInformation());
        productCache.w0(productResult.getRating());
        productCache.G0(productResult.getSizeInformation());
        productCache.F0(productResult.getSizeChartUrl());
        productCache.m0(productResult.getMultiBuy());
        productCache.f0(productResult.getKingPromotion());
        productCache.c0(productResult.getFlags());
        productCache.l0(productResult.getMaterial());
        productCache.h0(productResult.getL1Ids());
        productCache.L0(productResult.getWriteReviewAvailable());
        productCache.s0(productResult.getProductId());
        productCache.q0(productResult.getPriceGroupSequence());
        productCache.g0(productResult.getL1Id());
        productCache.n0(productResult.getName());
        productCache.d0(productResult.getGenderName());
        productCache.J0(productResult.getTopCategories());
        productCache.y0(productResult.getRepColorDisplayCode());
        productCache.z0(productResult.getRepSku());
        productCache.j0(productResult.getListImages());
        List<ProductColor> colors = productResult.getColors();
        if (colors != null) {
            for (ProductColor productColor : colors) {
                ToMany<ProductColorCache> toMany = productCache.colors;
                if (toMany != null) {
                    toMany.add(f(productColor, productCache, false));
                }
            }
        }
        List<ProductSku> skus = productResult.getSkus();
        if (skus != null) {
            for (ProductSku productSku : skus) {
                ToMany<ProductSkuCache> toMany2 = productCache.skus;
                if (toMany2 != null) {
                    toMany2.add(g(productSku, productCache, false));
                }
            }
        }
        productCache.A0(productResult.getSalesAvailable());
        productCache.b0(productResult.getDisplayAvailable());
        productCache.H0(productResult.getSizes());
        productCache.p0(productResult.getPlds());
        productCache.V(productResult.getAlterations());
        productCache.v0(productResult.getPromoId());
        productCache.u0(productResult.getPromoConditionText());
        productCache.Y(productResult.getCmsPromotionalMessage());
        productCache.a0(productResult.getDesignDetail());
        return productCache;
    }

    @NotNull
    public static final ProductCache e(@NotNull RecommendedResponseV1 recommendedResponseV1) {
        boolean z10;
        Intrinsics.checkNotNullParameter(recommendedResponseV1, "<this>");
        ProductCache productCache = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
        productCache.c0(recommendedResponseV1.getFlags());
        productCache.r0(recommendedResponseV1.getPrices());
        productCache.s0(recommendedResponseV1.getProductId());
        productCache.q0(recommendedResponseV1.getPriceGroupSequence());
        productCache.g0(recommendedResponseV1.getL1Id());
        productCache.n0(recommendedResponseV1.getName());
        productCache.d0(recommendedResponseV1.getGenderName());
        productCache.y0(recommendedResponseV1.getRepColorDisplayCode());
        productCache.j0(recommendedResponseV1.getListImages());
        List<ProductColor> colors = recommendedResponseV1.getColors();
        boolean z11 = false;
        if (colors != null) {
            for (ProductColor productColor : colors) {
                ToMany<ProductColorCache> toMany = productCache.colors;
                if (toMany != null) {
                    toMany.add(f(productColor, productCache, false));
                }
            }
        }
        Boolean salesAvailable = recommendedResponseV1.getSalesAvailable();
        if (salesAvailable != null) {
            z10 = salesAvailable.booleanValue();
        } else {
            z10 = false;
        }
        productCache.A0(z10);
        Boolean displayAvailable = recommendedResponseV1.getDisplayAvailable();
        if (displayAvailable != null) {
            z11 = displayAvailable.booleanValue();
        }
        productCache.b0(z11);
        productCache.H0(recommendedResponseV1.getSizes());
        productCache.p0(recommendedResponseV1.getPlds());
        return productCache;
    }

    @NotNull
    public static final ProductColorCache f(@NotNull ProductColor productColor, @NotNull ProductCache product, boolean z10) {
        Boolean isFavorite;
        Intrinsics.checkNotNullParameter(productColor, "<this>");
        Intrinsics.checkNotNullParameter(product, "product");
        if (z10 && Intrinsics.a(product.G(), productColor.getDisplayCode())) {
            isFavorite = Boolean.TRUE;
        } else {
            isFavorite = productColor.isFavorite();
        }
        String code = productColor.getCode();
        Boolean hidden = productColor.getHidden();
        ProductColorCache productColorCache = new ProductColorCache(0L, code, productColor.getDisplayCode(), productColor.getFilterCode(), productColor.getName(), hidden, isFavorite, null, null, null, null, 1921, null);
        ToOne<ProductCache> toOne = productColorCache.product;
        if (toOne != null) {
            toOne.c(product);
        }
        return productColorCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008e  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ProductSkuCache g(@NotNull ProductSku productSku, @NotNull ProductCache product, boolean z10) {
        boolean isFavorite;
        ToOne<ProductCache> toOne;
        String str;
        Intrinsics.checkNotNullParameter(productSku, "<this>");
        Intrinsics.checkNotNullParameter(product, "product");
        if (z10) {
            ProductBaseSku H = product.H();
            if (H != null) {
                str = H.getL2Id();
            } else {
                str = null;
            }
            if (Intrinsics.a(str, productSku.getL2Id())) {
                isFavorite = true;
                boolean z11 = isFavorite;
                String l2Id = productSku.getL2Id();
                String alterationGroupId = productSku.getAlterationGroupId();
                String skuCode = productSku.getSkuCode();
                boolean backInStockAvailable = productSku.getBackInStockAvailable();
                ProductSalesPrice prices = productSku.getPrices();
                ProductColor color = productSku.getColor();
                ProductSize size = productSku.getSize();
                ProductPld pld = productSku.getPld();
                List<ProductFlag> flags = productSku.getFlags();
                boolean salesAvailable = productSku.getSalesAvailable();
                boolean displayAvailable = productSku.getDisplayAvailable();
                LimitedPurchase limitedPurchase = productSku.getLimitedPurchase();
                boolean isRepresentative = productSku.isRepresentative();
                ProductSkuCache productSkuCache = new ProductSkuCache(0L, l2Id, alterationGroupId, skuCode, Boolean.valueOf(backInStockAvailable), productSku.getSearchInOtherStoresAvailable(), prices, color, size, pld, flags, salesAvailable, displayAvailable, z11, null, null, null, limitedPurchase, isRepresentative, null, null, null, null, null, null, 33144833, null);
                toOne = productSkuCache.product;
                if (toOne != null) {
                    toOne.c(product);
                }
                return productSkuCache;
            }
        }
        isFavorite = productSku.isFavorite();
        boolean z112 = isFavorite;
        String l2Id2 = productSku.getL2Id();
        String alterationGroupId2 = productSku.getAlterationGroupId();
        String skuCode2 = productSku.getSkuCode();
        boolean backInStockAvailable2 = productSku.getBackInStockAvailable();
        ProductSalesPrice prices2 = productSku.getPrices();
        ProductColor color2 = productSku.getColor();
        ProductSize size2 = productSku.getSize();
        ProductPld pld2 = productSku.getPld();
        List<ProductFlag> flags2 = productSku.getFlags();
        boolean salesAvailable2 = productSku.getSalesAvailable();
        boolean displayAvailable2 = productSku.getDisplayAvailable();
        LimitedPurchase limitedPurchase2 = productSku.getLimitedPurchase();
        boolean isRepresentative2 = productSku.isRepresentative();
        ProductSkuCache productSkuCache2 = new ProductSkuCache(0L, l2Id2, alterationGroupId2, skuCode2, Boolean.valueOf(backInStockAvailable2), productSku.getSearchInOtherStoresAvailable(), prices2, color2, size2, pld2, flags2, salesAvailable2, displayAvailable2, z112, null, null, null, limitedPurchase2, isRepresentative2, null, null, null, null, null, null, 33144833, null);
        toOne = productSkuCache2.product;
        if (toOne != null) {
        }
        return productSkuCache2;
    }

    @NotNull
    public static final ProductColor h(@NotNull ProductColorSpa productColorSpa, ProductCache productCache, boolean z10) {
        boolean z11;
        Intrinsics.checkNotNullParameter(productColorSpa, "<this>");
        if (z10 && productCache != null && Intrinsics.a(productCache.G(), productColorSpa.getDisplayCode())) {
            z11 = true;
        } else {
            z11 = false;
        }
        return new ProductColor(productColorSpa.getCode(), productColorSpa.getDisplayCode(), productColorSpa.getFilterCode(), productColorSpa.getName(), Boolean.valueOf(!productColorSpa.getDisplay().getShowFlag()), Boolean.valueOf(z11), null, 64, null);
    }

    @NotNull
    public static final ArrayList j(@NotNull ProductFlags productFlags, boolean z10, String str) {
        String str2;
        boolean z11;
        String name;
        c cVar;
        Intrinsics.checkNotNullParameter(productFlags, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(productFlags.getProductFlags());
        arrayList2.addAll(productFlags.getPriceFlags());
        ArrayList arrayList3 = new ArrayList(q.i(arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ProductFlags.FlagContents flagContents = (ProductFlags.FlagContents) it.next();
            String flagColor = flagContents.getFlagColor();
            if (flagColor == null) {
                String code = flagContents.getCode();
                if (Intrinsics.a(code, b.GenderName.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.SalesStart.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.NewSku.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.ExtraLargeStoreOnly.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.LargeStoreOnly.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.OnlineOnly.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.PreSales.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.ComingSoon.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.MemberOnly.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.DailyLimited.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.OnlineLimited.getCode())) {
                    cVar = c.DiscountFlagColor;
                } else if (Intrinsics.a(code, b.LimitedOffer.getCode())) {
                    cVar = c.DiscountFlagColor;
                } else if (Intrinsics.a(code, b.Discount.getCode())) {
                    cVar = c.DiscountFlagColor;
                } else if (Intrinsics.a(code, b.MultiBuy.getCode())) {
                    cVar = c.DiscountFlagColor;
                } else if (Intrinsics.a(code, b.SpecialPrice.getCode())) {
                    cVar = c.DiscountFlagColor;
                } else if (Intrinsics.a(code, b.NewPrice.getCode())) {
                    cVar = c.NormalFlagColor;
                } else if (Intrinsics.a(code, b.AppmemberLimited.getCode())) {
                    cVar = c.DiscountFlagColor;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    flagColor = cVar.getColor();
                } else {
                    str2 = null;
                    String code2 = flagContents.getCode();
                    int id2 = flagContents.getId();
                    if (str == null && str.length() != 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11 && Intrinsics.a(flagContents.getType(), "price_flag")) {
                        name = str;
                    } else {
                        name = flagContents.getName();
                    }
                    arrayList3.add(Boolean.valueOf(arrayList.add(new ProductFlag(code2, id2, name, flagContents.getType(), str2, flagContents.getDetail(), z10, flagContents.getNameWording()))));
                }
            }
            str2 = flagColor;
            String code22 = flagContents.getCode();
            int id22 = flagContents.getId();
            if (str == null) {
            }
            z11 = true;
            if (z11) {
            }
            name = flagContents.getName();
            arrayList3.add(Boolean.valueOf(arrayList.add(new ProductFlag(code22, id22, name, flagContents.getType(), str2, flagContents.getDetail(), z10, flagContents.getNameWording()))));
        }
        return arrayList;
    }

    @NotNull
    public static final ProductPld k(@NotNull ProductPldSpa productPldSpa) {
        Intrinsics.checkNotNullParameter(productPldSpa, "<this>");
        return new ProductPld(productPldSpa.getCode(), productPldSpa.getDisplayCode(), productPldSpa.getName(), Boolean.valueOf(!productPldSpa.getDisplay().getShowFlag()), null, 16, null);
    }

    @NotNull
    public static final ProductResult l(@NotNull ProductCache productCache) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z10;
        Intrinsics.checkNotNullParameter(productCache, "<this>");
        List<ProductSubImage> Q = productCache.Q();
        String e10 = productCache.e();
        String L = productCache.L();
        String s10 = productCache.s();
        String h = productCache.h();
        ProductRating E = productCache.E();
        String O = productCache.O();
        String N = productCache.N();
        ProductMultiBuy u = productCache.u();
        ProductKingPromotion n10 = productCache.n();
        List<ProductFlag> k10 = productCache.k();
        ProductMaterial t7 = productCache.t();
        ToMany<ProductSkuCache> toMany = productCache.skus;
        if (toMany != null) {
            ArrayList arrayList3 = new ArrayList(q.i(toMany));
            for (ProductSkuCache productSkuCache : toMany) {
                Intrinsics.c(productSkuCache);
                Intrinsics.checkNotNullParameter(productSkuCache, "<this>");
                String i10 = productSkuCache.i();
                String a10 = productSkuCache.a();
                String r10 = productSkuCache.r();
                ProductSalesPrice m4 = productSkuCache.m();
                ProductColor d5 = productSkuCache.d();
                ProductSize q10 = productSkuCache.q();
                ProductPld l10 = productSkuCache.l();
                List<ProductFlag> g4 = productSkuCache.g();
                boolean o10 = productSkuCache.o();
                boolean e11 = productSkuCache.e();
                boolean u10 = productSkuCache.u();
                boolean w10 = productSkuCache.w();
                LimitedPurchase j10 = productSkuCache.j();
                Boolean c10 = productSkuCache.c();
                if (c10 != null) {
                    z10 = c10.booleanValue();
                } else {
                    z10 = false;
                }
                arrayList3.add(new ProductSku(m4, g4, z10, j10, productSkuCache.p(), w10, i10, a10, r10, d5, q10, l10, o10, e11, u10));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        Map<String, ProductAlteration> c11 = productCache.c();
        List<String> p10 = productCache.p();
        boolean T = productCache.T();
        String A = productCache.A();
        String y10 = productCache.y();
        String o11 = productCache.o();
        String v4 = productCache.v();
        String l11 = productCache.l();
        List<String> R = productCache.R();
        String G = productCache.G();
        ProductBaseSku H = productCache.H();
        ProductListImage r11 = productCache.r();
        ToMany<ProductColorCache> toMany2 = productCache.colors;
        if (toMany2 != null) {
            ArrayList arrayList4 = new ArrayList(q.i(toMany2));
            for (ProductColorCache productColorCache : toMany2) {
                Intrinsics.c(productColorCache);
                Intrinsics.checkNotNullParameter(productColorCache, "<this>");
                String a11 = productColorCache.a();
                Boolean i11 = productColorCache.i();
                arrayList4.add(new ProductColor(a11, productColorCache.b(), productColorCache.c(), productColorCache.f(), productColorCache.d(), i11, null, 64, null));
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        return new ProductResult(Q, e10, L, s10, h, E, O, N, productCache.D(), productCache.C(), u, n10, k10, t7, arrayList, c11, p10, T, productCache.f(), A, y10, o11, v4, l11, R, G, H, r11, arrayList2, productCache.I(), productCache.j(), productCache.P(), productCache.x(), productCache.i());
    }

    @NotNull
    public static final ProductSize m(@NotNull ProductSizeSpa productSizeSpa) {
        Intrinsics.checkNotNullParameter(productSizeSpa, "<this>");
        return new ProductSize(productSizeSpa.getCode(), productSizeSpa.getDisplayCode(), productSizeSpa.getName(), Boolean.valueOf(!productSizeSpa.getDisplay().getShowFlag()));
    }

    @NotNull
    public static final SalesPriceSummary n(@NotNull ProductPriceSpa productPriceSpa) {
        String str;
        float f10;
        boolean z10;
        Intrinsics.checkNotNullParameter(productPriceSpa, "<this>");
        ProductPriceSpa.Currency currency = productPriceSpa.getCurrency();
        if (currency != null) {
            str = currency.getCode();
        } else {
            str = null;
        }
        String str2 = str;
        Double price = productPriceSpa.getPrice();
        if (price != null) {
            f10 = (float) price.doubleValue();
        } else {
            f10 = 0.0f;
        }
        float f11 = f10;
        if (productPriceSpa.getPromo() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new SalesPriceSummary(str2, f11, z10, 0L, null, false, null);
    }
}
