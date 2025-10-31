package mk;

import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import gk.s;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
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

/* compiled from: FavoriteProductMapperV1.kt */
/* loaded from: classes2.dex */
public final class x implements w7.x<nk.e, com.fastretailing.data.product.entity.local.a> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final an.a0 f23299a;

    public x(@NotNull an.a0 featureFlagsConfiguration) {
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f23299a = featureFlagsConfiguration;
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ca  */
    @Override // w7.x
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nk.e a(@NotNull com.fastretailing.data.product.entity.local.a entity) {
        boolean z10;
        Iterator it;
        Iterator<ProductColorCache> it2;
        nk.c cVar;
        String str;
        String str2;
        SalesPriceSummary z11;
        SalesPriceSummary z12;
        float f10;
        float f11;
        String a10;
        String b9;
        String f12;
        ProductSize K;
        ProductSize K2;
        ProductSize K3;
        ProductSize K4;
        boolean z13;
        ProductPld J;
        ProductPld J2;
        ProductPld J3;
        ProductPld J4;
        boolean z14;
        ProductListImage r10;
        Map map;
        List<ProductFlag> k10;
        ArrayList arrayList;
        List list;
        Boolean i10;
        boolean z15;
        SalesPriceSummary z16;
        boolean z17;
        SalesPriceSummary z18;
        SalesPriceSummary z19;
        String D;
        DualDisplayOriginalPrice dualDisplayOriginPrice;
        String displayedCurrency;
        DualDisplayOriginalPrice dualDisplayOriginPrice2;
        Float displayedPrice;
        List<ProductImage> chip;
        Boolean hidden;
        Boolean hidden2;
        List<ProductImage> main;
        Object obj;
        String url;
        String l2Id;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = entity.f8089c.iterator();
        while (it3.hasNext()) {
            ProductCache productCache = (ProductCache) it3.next();
            ToMany<ProductColorCache> toMany = productCache.colors;
            if (toMany != null) {
                Iterator<ProductColorCache> it4 = toMany.iterator();
                while (it4.hasNext()) {
                    ProductColorCache next = it4.next();
                    if (next != null) {
                        z10 = Intrinsics.a(next.i(), Boolean.TRUE);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        Intrinsics.c(next);
                        if (productCache.A() != null && productCache.o() != null) {
                            String A = productCache.A();
                            Intrinsics.c(A);
                            s.a aVar = gk.s.Companion;
                            String B = productCache.B();
                            aVar.getClass();
                            gk.s a11 = s.a.a(B);
                            String o10 = productCache.o();
                            Intrinsics.c(o10);
                            ProductBaseSku H = productCache.H();
                            if (H == null || (l2Id = H.getL2Id()) == null) {
                                str = "";
                            } else {
                                str = l2Id;
                            }
                            ProductListImage r11 = productCache.r();
                            if (r11 != null && (main = r11.getMain()) != null) {
                                Iterator<T> it5 = main.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        obj = it5.next();
                                        if (Intrinsics.a(((ProductImage) obj).getColorDisplayCode(), next.b())) {
                                            break;
                                        }
                                    } else {
                                        obj = null;
                                        break;
                                    }
                                }
                                ProductImage productImage = (ProductImage) obj;
                                if (productImage != null && (url = productImage.getUrl()) != null) {
                                    str2 = url;
                                    String v4 = productCache.v();
                                    z11 = productCache.z();
                                    it = it3;
                                    an.a0 a0Var = this.f23299a;
                                    if (z11 != null || (r7 = z11.getCurrency()) == null) {
                                        String D2 = a0Var.D();
                                    }
                                    z12 = productCache.z();
                                    f10 = 0.0f;
                                    if (z12 == null) {
                                        f11 = z12.getPrice();
                                    } else {
                                        f11 = 0.0f;
                                    }
                                    gk.r rVar = gk.r.UNKNOWN;
                                    a10 = next.a();
                                    if (a10 == null) {
                                        a10 = "";
                                    }
                                    b9 = next.b();
                                    if (b9 == null) {
                                        b9 = "";
                                    }
                                    f12 = next.f();
                                    if (f12 == null) {
                                        f12 = "";
                                    }
                                    K = productCache.K();
                                    if (K != null || (r24 = K.getDisplayCode()) == null) {
                                        String str3 = "";
                                    }
                                    K2 = productCache.K();
                                    if (K2 != null || (r25 = K2.getCode()) == null) {
                                        String str4 = "";
                                    }
                                    K3 = productCache.K();
                                    if (K3 != null || (r26 = K3.getName()) == null) {
                                        String str5 = "";
                                    }
                                    K4 = productCache.K();
                                    if (K4 == null && (hidden2 = K4.getHidden()) != null) {
                                        z13 = hidden2.booleanValue();
                                    } else {
                                        z13 = false;
                                    }
                                    J = productCache.J();
                                    if (J != null || (r28 = J.getDisplayCode()) == null) {
                                        String str6 = "";
                                    }
                                    J2 = productCache.J();
                                    if (J2 != null || (r29 = J2.getCode()) == null) {
                                        String str7 = "";
                                    }
                                    J3 = productCache.J();
                                    if (J3 != null || (r30 = J3.getName()) == null) {
                                        String str8 = "";
                                    }
                                    J4 = productCache.J();
                                    if (J4 == null && (hidden = J4.getHidden()) != null) {
                                        z14 = hidden.booleanValue();
                                    } else {
                                        z14 = false;
                                    }
                                    r10 = productCache.r();
                                    if (r10 == null && (chip = r10.getChip()) != null) {
                                        List<ProductImage> list2 = chip;
                                        it2 = it4;
                                        ArrayList arrayList3 = new ArrayList(zr.q.i(list2));
                                        for (Iterator it6 = list2.iterator(); it6.hasNext(); it6 = it6) {
                                            ProductImage productImage2 = (ProductImage) it6.next();
                                            arrayList3.add(new Pair(productImage2.getColorDisplayCode(), productImage2.getUrl()));
                                        }
                                        map = l0.i(arrayList3);
                                    } else {
                                        it2 = it4;
                                        map = null;
                                    }
                                    if (map == null) {
                                        map = l0.d();
                                    }
                                    k10 = productCache.k();
                                    if (k10 == null) {
                                        List<ProductFlag> list3 = k10;
                                        arrayList = new ArrayList(zr.q.i(list3));
                                        for (Iterator it7 = list3.iterator(); it7.hasNext(); it7 = it7) {
                                            ProductFlag productFlag = (ProductFlag) it7.next();
                                            int id2 = productFlag.getId();
                                            String code = productFlag.getCode();
                                            String name = productFlag.getName();
                                            String type = productFlag.getType();
                                            q.a aVar2 = sk.q.Companion;
                                            String type2 = productFlag.getType();
                                            aVar2.getClass();
                                            arrayList.add(new g0(id2, code, name, type, q.a.b(type2), productFlag.getDescription(), productFlag.getRepresentative(), 128));
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    if (arrayList != null) {
                                        list = b0.f39229a;
                                    } else {
                                        list = arrayList;
                                    }
                                    boolean j10 = productCache.j();
                                    boolean I = productCache.I();
                                    i10 = next.i();
                                    if (i10 == null) {
                                        z15 = i10.booleanValue();
                                    } else {
                                        z15 = false;
                                    }
                                    z16 = productCache.z();
                                    if (z16 == null) {
                                        z17 = z16.getDiscountFlag();
                                    } else {
                                        z17 = false;
                                    }
                                    Integer g4 = next.g();
                                    z18 = productCache.z();
                                    if (z18 != null && (dualDisplayOriginPrice2 = z18.getDualDisplayOriginPrice()) != null && (displayedPrice = dualDisplayOriginPrice2.displayedPrice()) != null) {
                                        f10 = displayedPrice.floatValue();
                                    }
                                    Float valueOf = Float.valueOf(f10);
                                    z19 = productCache.z();
                                    if (z19 == null && (dualDisplayOriginPrice = z19.getDualDisplayOriginPrice()) != null && (displayedCurrency = dualDisplayOriginPrice.displayedCurrency()) != null) {
                                        D = displayedCurrency;
                                    } else {
                                        D = a0Var.D();
                                    }
                                    cVar = new nk.c(A, a11, o10, str, "", str2, v4, D2, f11, rVar, a10, b9, f12, str3, str4, str5, z13, str6, str7, str8, z14, map, list, j10, I, z15, z17, false, null, null, null, null, g4, false, valueOf, D, null);
                                }
                            }
                            str2 = "";
                            String v42 = productCache.v();
                            z11 = productCache.z();
                            it = it3;
                            an.a0 a0Var2 = this.f23299a;
                            if (z11 != null) {
                            }
                            String D22 = a0Var2.D();
                            z12 = productCache.z();
                            f10 = 0.0f;
                            if (z12 == null) {
                            }
                            gk.r rVar2 = gk.r.UNKNOWN;
                            a10 = next.a();
                            if (a10 == null) {
                            }
                            b9 = next.b();
                            if (b9 == null) {
                            }
                            f12 = next.f();
                            if (f12 == null) {
                            }
                            K = productCache.K();
                            if (K != null) {
                            }
                            String str32 = "";
                            K2 = productCache.K();
                            if (K2 != null) {
                            }
                            String str42 = "";
                            K3 = productCache.K();
                            if (K3 != null) {
                            }
                            String str52 = "";
                            K4 = productCache.K();
                            if (K4 == null) {
                            }
                            z13 = false;
                            J = productCache.J();
                            if (J != null) {
                            }
                            String str62 = "";
                            J2 = productCache.J();
                            if (J2 != null) {
                            }
                            String str72 = "";
                            J3 = productCache.J();
                            if (J3 != null) {
                            }
                            String str82 = "";
                            J4 = productCache.J();
                            if (J4 == null) {
                            }
                            z14 = false;
                            r10 = productCache.r();
                            if (r10 == null) {
                            }
                            it2 = it4;
                            map = null;
                            if (map == null) {
                            }
                            k10 = productCache.k();
                            if (k10 == null) {
                            }
                            if (arrayList != null) {
                            }
                            boolean j102 = productCache.j();
                            boolean I2 = productCache.I();
                            i10 = next.i();
                            if (i10 == null) {
                            }
                            z16 = productCache.z();
                            if (z16 == null) {
                            }
                            Integer g42 = next.g();
                            z18 = productCache.z();
                            if (z18 != null) {
                                f10 = displayedPrice.floatValue();
                            }
                            Float valueOf2 = Float.valueOf(f10);
                            z19 = productCache.z();
                            if (z19 == null) {
                            }
                            D = a0Var2.D();
                            cVar = new nk.c(A, a11, o10, str, "", str2, v42, D22, f11, rVar2, a10, b9, f12, str32, str42, str52, z13, str62, str72, str82, z14, map, list, j102, I2, z15, z17, false, null, null, null, null, g42, false, valueOf2, D, null);
                        } else {
                            it = it3;
                            it2 = it4;
                            cVar = null;
                        }
                        if (cVar != null) {
                            arrayList2.add(cVar);
                        }
                    } else {
                        it = it3;
                        it2 = it4;
                    }
                    it3 = it;
                    it4 = it2;
                }
            }
            it3 = it3;
        }
        return new nk.e(entity.f8087a, entity.f8088b, arrayList2);
    }
}
