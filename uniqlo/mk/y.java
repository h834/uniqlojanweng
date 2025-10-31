package mk;

import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import com.uniqlo.sg.catalogue.R;
import gk.r;
import gk.s;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;
import xl.g0;
import zr.b0;
import zr.l0;

/* compiled from: FavoriteProductMapperV2.kt */
/* loaded from: classes2.dex */
public final class y implements w7.x<nk.e, com.fastretailing.data.product.entity.local.a> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final an.a0 f23300a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final gk.t f23301b;

    public y(@NotNull an.a0 featureFlagsConfiguration, @NotNull gk.t resourceProvider) {
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.f23300a = featureFlagsConfiguration;
        this.f23301b = resourceProvider;
    }

    @Override // w7.x
    @NotNull
    public final List<nk.e> b(@NotNull List<? extends com.fastretailing.data.product.entity.local.a> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends com.fastretailing.data.product.entity.local.a> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((com.fastretailing.data.product.entity.local.a) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        com.fastretailing.data.product.entity.local.a entity = (com.fastretailing.data.product.entity.local.a) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(a(entity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e5  */
    @Override // w7.x
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nk.e a(@NotNull com.fastretailing.data.product.entity.local.a entity) {
        Iterator it;
        Iterator<ProductSkuCache> it2;
        nk.c cVar;
        String str;
        int i10;
        Integer num;
        gk.r rVar;
        String str2;
        String str3;
        String str4;
        SalesPriceSummary z10;
        SalesPriceSummary z11;
        float f10;
        float f11;
        ProductColor d5;
        ProductColor d10;
        ProductColor d11;
        ProductSize K;
        ProductSize K2;
        ProductSize K3;
        ProductSize K4;
        boolean z12;
        ProductPld J;
        ProductPld J2;
        ProductPld J3;
        ProductPld J4;
        boolean z13;
        ProductListImage r10;
        String str5;
        Map map;
        List<ProductFlag> g4;
        b0 b0Var;
        b0 b0Var2;
        SalesPriceSummary z14;
        boolean z15;
        String l10;
        String str6;
        SalesPriceSummary z16;
        SalesPriceSummary z17;
        DualDisplayOriginalPrice dualDisplayOriginPrice;
        DualDisplayOriginalPrice dualDisplayOriginPrice2;
        Float displayedPrice;
        List<ProductImage> chip;
        Boolean hidden;
        Boolean hidden2;
        List<ProductImage> main;
        Object obj;
        String url;
        String str7;
        String l2Id;
        boolean z18;
        boolean z19;
        String a10;
        y yVar = this;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ArrayList arrayList = new ArrayList();
        Iterator it3 = entity.f8089c.iterator();
        while (it3.hasNext()) {
            ProductCache productCache = (ProductCache) it3.next();
            ToMany<ProductSkuCache> toMany = productCache.skus;
            if (toMany != null) {
                Iterator<ProductSkuCache> it4 = toMany.iterator();
                while (it4.hasNext()) {
                    ProductSkuCache next = it4.next();
                    if (next.u()) {
                        if (productCache.A() != null && productCache.o() != null && next.i() != null) {
                            Long f12 = next.f();
                            if (f12 != null && f12.longValue() > 0) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(f12.longValue());
                                String valueOf = String.valueOf(calendar.get(2) + 1);
                                int i11 = calendar.get(5);
                                if (1 <= i11 && i11 < 10) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                gk.t tVar = yVar.f23301b;
                                if (z18) {
                                    a10 = tVar.a(R.string.text_pre_order_available_date_early, valueOf);
                                } else {
                                    if (10 <= i11 && i11 < 20) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    if (z19) {
                                        a10 = tVar.a(R.string.text_pre_order_available_date_mid, valueOf);
                                    } else {
                                        a10 = tVar.a(R.string.text_pre_order_available_date_late, valueOf);
                                    }
                                }
                                str = a10;
                            } else {
                                str = null;
                            }
                            Integer n10 = next.n();
                            if (n10 != null) {
                                i10 = n10.intValue();
                            } else {
                                i10 = 0;
                            }
                            if (Intrinsics.a(next.v(), Boolean.TRUE) && i10 > 0) {
                                rVar = gk.r.PRE_ORDER;
                            } else {
                                r.a aVar = gk.r.Companion;
                                InventoryStockStatus k10 = next.k();
                                if (k10 != null) {
                                    num = Integer.valueOf(k10.getRawValue());
                                } else {
                                    num = null;
                                }
                                aVar.getClass();
                                if (num == null) {
                                    rVar = gk.r.UNKNOWN;
                                } else {
                                    rVar = gk.r.OUT_OF_STOCK;
                                    if (num.intValue() != rVar.getRawValue()) {
                                        rVar = gk.r.LOW_STOCK;
                                        if (num.intValue() != rVar.getRawValue()) {
                                            rVar = gk.r.IN_STOCK;
                                            if (num.intValue() != rVar.getRawValue()) {
                                                rVar = gk.r.BACK_ORDER_MAY_TRANSIT;
                                                if (num.intValue() != rVar.getRawValue()) {
                                                    rVar = gk.r.BACK_ORDER_WILL_TRANSIT;
                                                    if (num.intValue() != rVar.getRawValue()) {
                                                        rVar = gk.r.PRE_ORDER;
                                                        if (num.intValue() != rVar.getRawValue()) {
                                                            throw new IllegalArgumentException("Unknown value: " + num + ".");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            gk.r rVar2 = rVar;
                            String A = productCache.A();
                            Intrinsics.c(A);
                            s.a aVar2 = gk.s.Companion;
                            String B = productCache.B();
                            aVar2.getClass();
                            gk.s a11 = s.a.a(B);
                            String o10 = productCache.o();
                            Intrinsics.c(o10);
                            ProductBaseSku H = productCache.H();
                            String str8 = "";
                            if (H == null || (l2Id = H.getL2Id()) == null) {
                                str2 = "";
                            } else {
                                str2 = l2Id;
                            }
                            String i12 = next.i();
                            if (i12 == null) {
                                str3 = "";
                            } else {
                                str3 = i12;
                            }
                            ProductListImage r11 = productCache.r();
                            if (r11 != null && (main = r11.getMain()) != null) {
                                Iterator<T> it5 = main.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        obj = it5.next();
                                        String colorDisplayCode = ((ProductImage) obj).getColorDisplayCode();
                                        ProductColor d12 = next.d();
                                        if (d12 != null) {
                                            str7 = d12.getDisplayCode();
                                        } else {
                                            str7 = null;
                                        }
                                        if (Intrinsics.a(colorDisplayCode, str7)) {
                                            break;
                                        }
                                    } else {
                                        obj = null;
                                        break;
                                    }
                                }
                                ProductImage productImage = (ProductImage) obj;
                                if (productImage != null && (url = productImage.getUrl()) != null) {
                                    str4 = url;
                                    String v4 = productCache.v();
                                    z10 = productCache.z();
                                    an.a0 a0Var = yVar.f23300a;
                                    if (z10 != null || (r8 = z10.getCurrency()) == null) {
                                        String D = a0Var.D();
                                    }
                                    z11 = productCache.z();
                                    f10 = 0.0f;
                                    if (z11 == null) {
                                        f11 = z11.getPrice();
                                    } else {
                                        f11 = 0.0f;
                                    }
                                    d5 = next.d();
                                    if (d5 != null || (r22 = d5.getDisplayCode()) == null) {
                                        String str9 = "";
                                    }
                                    d10 = next.d();
                                    if (d10 != null || (r23 = d10.getCode()) == null) {
                                        String str10 = "";
                                    }
                                    d11 = next.d();
                                    if (d11 != null || (r24 = d11.getName()) == null) {
                                        String str11 = "";
                                    }
                                    K = productCache.K();
                                    if (K != null || (r25 = K.getDisplayCode()) == null) {
                                        String str12 = "";
                                    }
                                    K2 = productCache.K();
                                    if (K2 != null || (r26 = K2.getCode()) == null) {
                                        String str13 = "";
                                    }
                                    K3 = productCache.K();
                                    if (K3 != null || (r27 = K3.getName()) == null) {
                                        String str14 = "";
                                    }
                                    K4 = productCache.K();
                                    if (K4 == null && (hidden2 = K4.getHidden()) != null) {
                                        z12 = hidden2.booleanValue();
                                    } else {
                                        z12 = false;
                                    }
                                    J = productCache.J();
                                    if (J != null || (r29 = J.getDisplayCode()) == null) {
                                        String str15 = "";
                                    }
                                    J2 = productCache.J();
                                    if (J2 != null || (r30 = J2.getCode()) == null) {
                                        String str16 = "";
                                    }
                                    J3 = productCache.J();
                                    if (J3 != null || (r31 = J3.getName()) == null) {
                                        String str17 = "";
                                    }
                                    J4 = productCache.J();
                                    if (J4 == null && (hidden = J4.getHidden()) != null) {
                                        z13 = hidden.booleanValue();
                                    } else {
                                        z13 = false;
                                    }
                                    r10 = productCache.r();
                                    if (r10 == null && (chip = r10.getChip()) != null) {
                                        List<ProductImage> list = chip;
                                        it = it3;
                                        ArrayList arrayList2 = new ArrayList(zr.q.i(list));
                                        Iterator it6 = list.iterator();
                                        while (it6.hasNext()) {
                                            ProductImage productImage2 = (ProductImage) it6.next();
                                            arrayList2.add(new Pair(productImage2.getColorDisplayCode(), productImage2.getUrl()));
                                            str8 = str8;
                                            it6 = it6;
                                            it4 = it4;
                                        }
                                        it2 = it4;
                                        str5 = str8;
                                        map = l0.i(arrayList2);
                                    } else {
                                        it = it3;
                                        it2 = it4;
                                        str5 = "";
                                        map = null;
                                    }
                                    if (map == null) {
                                        map = l0.d();
                                    }
                                    g4 = next.g();
                                    if (g4 == null) {
                                        g4 = productCache.k();
                                    }
                                    if (g4 == null) {
                                        List<ProductFlag> list2 = g4;
                                        ArrayList arrayList3 = new ArrayList(zr.q.i(list2));
                                        for (Iterator it7 = list2.iterator(); it7.hasNext(); it7 = it7) {
                                            ProductFlag productFlag = (ProductFlag) it7.next();
                                            int id2 = productFlag.getId();
                                            String code = productFlag.getCode();
                                            String name = productFlag.getName();
                                            String type = productFlag.getType();
                                            q.a aVar3 = sk.q.Companion;
                                            String flagColor = productFlag.getFlagColor();
                                            aVar3.getClass();
                                            arrayList3.add(new g0(id2, code, name, type, q.a.a(flagColor), productFlag.getDescription(), productFlag.getRepresentative(), 128));
                                        }
                                        b0Var = arrayList3;
                                    } else {
                                        b0Var = null;
                                    }
                                    if (b0Var != null) {
                                        b0Var2 = b0.f39229a;
                                    } else {
                                        b0Var2 = b0Var;
                                    }
                                    boolean j10 = productCache.j();
                                    boolean o11 = next.o();
                                    boolean u = next.u();
                                    z14 = productCache.z();
                                    if (z14 == null) {
                                        z15 = z14.getDiscountFlag();
                                    } else {
                                        z15 = false;
                                    }
                                    boolean w10 = next.w();
                                    String a12 = next.a();
                                    Boolean c10 = next.c();
                                    l10 = productCache.l();
                                    if (l10 != null) {
                                        str6 = str5;
                                    } else {
                                        str6 = l10;
                                    }
                                    String y10 = productCache.y();
                                    Integer s10 = next.s();
                                    z16 = productCache.z();
                                    if (z16 != null && (dualDisplayOriginPrice2 = z16.getDualDisplayOriginPrice()) != null && (displayedPrice = dualDisplayOriginPrice2.displayedPrice()) != null) {
                                        f10 = displayedPrice.floatValue();
                                    }
                                    z17 = productCache.z();
                                    if (z17 != null || (dualDisplayOriginPrice = z17.getDualDisplayOriginPrice()) == null || (r5 = dualDisplayOriginPrice.displayedCurrency()) == null) {
                                        String D2 = a0Var.D();
                                    }
                                    cVar = new nk.c(A, a11, o10, str2, str3, str4, v4, D, f11, rVar2, str10, str9, str11, str12, str13, str14, z12, str15, str16, str17, z13, map, b0Var2, j10, o11, u, z15, w10, a12, c10, str6, y10, s10, true, Float.valueOf(f10), D2, str);
                                }
                            }
                            str4 = "";
                            String v42 = productCache.v();
                            z10 = productCache.z();
                            an.a0 a0Var2 = yVar.f23300a;
                            if (z10 != null) {
                            }
                            String D3 = a0Var2.D();
                            z11 = productCache.z();
                            f10 = 0.0f;
                            if (z11 == null) {
                            }
                            d5 = next.d();
                            if (d5 != null) {
                            }
                            String str92 = "";
                            d10 = next.d();
                            if (d10 != null) {
                            }
                            String str102 = "";
                            d11 = next.d();
                            if (d11 != null) {
                            }
                            String str112 = "";
                            K = productCache.K();
                            if (K != null) {
                            }
                            String str122 = "";
                            K2 = productCache.K();
                            if (K2 != null) {
                            }
                            String str132 = "";
                            K3 = productCache.K();
                            if (K3 != null) {
                            }
                            String str142 = "";
                            K4 = productCache.K();
                            if (K4 == null) {
                            }
                            z12 = false;
                            J = productCache.J();
                            if (J != null) {
                            }
                            String str152 = "";
                            J2 = productCache.J();
                            if (J2 != null) {
                            }
                            String str162 = "";
                            J3 = productCache.J();
                            if (J3 != null) {
                            }
                            String str172 = "";
                            J4 = productCache.J();
                            if (J4 == null) {
                            }
                            z13 = false;
                            r10 = productCache.r();
                            if (r10 == null) {
                            }
                            it = it3;
                            it2 = it4;
                            str5 = "";
                            map = null;
                            if (map == null) {
                            }
                            g4 = next.g();
                            if (g4 == null) {
                            }
                            if (g4 == null) {
                            }
                            if (b0Var != null) {
                            }
                            boolean j102 = productCache.j();
                            boolean o112 = next.o();
                            boolean u10 = next.u();
                            z14 = productCache.z();
                            if (z14 == null) {
                            }
                            boolean w102 = next.w();
                            String a122 = next.a();
                            Boolean c102 = next.c();
                            l10 = productCache.l();
                            if (l10 != null) {
                            }
                            String y102 = productCache.y();
                            Integer s102 = next.s();
                            z16 = productCache.z();
                            if (z16 != null) {
                                f10 = displayedPrice.floatValue();
                            }
                            z17 = productCache.z();
                            if (z17 != null) {
                            }
                            String D22 = a0Var2.D();
                            cVar = new nk.c(A, a11, o10, str2, str3, str4, v42, D3, f11, rVar2, str102, str92, str112, str122, str132, str142, z12, str152, str162, str172, z13, map, b0Var2, j102, o112, u10, z15, w102, a122, c102, str6, y102, s102, true, Float.valueOf(f10), D22, str);
                        } else {
                            it = it3;
                            it2 = it4;
                            cVar = null;
                        }
                        if (cVar != null) {
                            arrayList.add(cVar);
                        }
                    } else {
                        it = it3;
                        it2 = it4;
                    }
                    yVar = this;
                    it3 = it;
                    it4 = it2;
                }
            }
            yVar = this;
            it3 = it3;
        }
        return new nk.e(entity.f8087a, entity.f8088b, arrayList);
    }
}
