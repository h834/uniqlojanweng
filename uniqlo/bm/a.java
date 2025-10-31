package bm;

import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductMaterial;
import com.fastretailing.data.product.entity.local.ProductCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.z;

/* compiled from: ProductMaterialMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<cm.a, ProductCache> {
    @Override // w7.x
    public final cm.a a(ProductCache productCache) {
        ProductFlag productFlag;
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        List<String> countriesOfOrigin;
        Object obj;
        ProductCache entity = productCache;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<ProductFlag> k10 = entity.k();
        String str36 = null;
        if (k10 != null) {
            Iterator<T> it = k10.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (((ProductFlag) obj).getRepresentative()) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            productFlag = (ProductFlag) obj;
        } else {
            productFlag = null;
        }
        boolean z11 = true;
        if (System.currentTimeMillis() - entity.F() < 3600000) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = !z10;
        String o10 = entity.o();
        if (o10 == null) {
            str = "";
        } else {
            str = o10;
        }
        String v4 = entity.v();
        if (v4 == null) {
            str2 = "";
        } else {
            str2 = v4;
        }
        ProductMaterial t7 = entity.t();
        if (t7 != null) {
            str3 = t7.getCareInstruction();
        } else {
            str3 = null;
        }
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        ProductMaterial t10 = entity.t();
        if (t10 != null) {
            str5 = t10.getComposition();
        } else {
            str5 = null;
        }
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        String l10 = entity.l();
        if (l10 == null) {
            str7 = "";
        } else {
            str7 = l10;
        }
        String A = entity.A();
        if (A == null) {
            str8 = "";
        } else {
            str8 = A;
        }
        String s10 = entity.s();
        if (s10 == null) {
            str9 = "";
        } else {
            str9 = s10;
        }
        String L = entity.L();
        if (L == null) {
            str10 = "";
        } else {
            str10 = L;
        }
        String N = entity.N();
        if (N == null) {
            str11 = "";
        } else {
            str11 = N;
        }
        ProductMaterial t11 = entity.t();
        if (t11 != null) {
            str12 = t11.getSizeInformation();
        } else {
            str12 = null;
        }
        if (str12 == null) {
            str13 = "";
        } else {
            str13 = str12;
        }
        ProductMaterial t12 = entity.t();
        if (t12 != null) {
            str14 = t12.getWashingInformation();
        } else {
            str14 = null;
        }
        if (str14 == null) {
            str15 = "";
        } else {
            str15 = str14;
        }
        String e10 = entity.e();
        if (e10 == null) {
            str16 = "";
        } else {
            str16 = e10;
        }
        String G = entity.G();
        if (G == null) {
            str17 = "";
        } else {
            str17 = G;
        }
        if (productFlag != null) {
            str18 = productFlag.getCode();
        } else {
            str18 = null;
        }
        if (str18 == null) {
            str19 = "";
        } else {
            str19 = str18;
        }
        if (productFlag != null) {
            str20 = Integer.valueOf(productFlag.getId()).toString();
        } else {
            str20 = null;
        }
        if (str20 == null) {
            str21 = "";
        } else {
            str21 = str20;
        }
        if (productFlag != null) {
            str22 = productFlag.getName();
        } else {
            str22 = null;
        }
        if (str22 == null) {
            str23 = "";
        } else {
            str23 = str22;
        }
        List<String> p10 = entity.p();
        if (p10 != null) {
            str24 = z.z(p10, ", ", null, null, null, 62);
        } else {
            str24 = null;
        }
        if (str24 != null && !n.k(str24)) {
            z11 = false;
        }
        if (z11) {
            str24 = entity.o();
        }
        if (str24 == null) {
            str25 = "";
        } else {
            str25 = str24;
        }
        ProductMaterial t13 = entity.t();
        if (t13 != null) {
            str26 = t13.getDesignInformation();
        } else {
            str26 = null;
        }
        if (str26 == null) {
            str27 = "";
        } else {
            str27 = str26;
        }
        ProductMaterial t14 = entity.t();
        if (t14 != null) {
            str28 = t14.getExtraInformation();
        } else {
            str28 = null;
        }
        if (str28 == null) {
            str29 = "";
        } else {
            str29 = str28;
        }
        ProductMaterial t15 = entity.t();
        if (t15 != null && (countriesOfOrigin = t15.getCountriesOfOrigin()) != null) {
            str30 = z.z(countriesOfOrigin, null, null, null, null, 63);
        } else {
            str30 = null;
        }
        ProductMaterial t16 = entity.t();
        if (t16 != null) {
            str31 = t16.getManufacturerInformation();
        } else {
            str31 = null;
        }
        if (str31 == null) {
            str32 = "";
        } else {
            str32 = str31;
        }
        ProductMaterial t17 = entity.t();
        if (t17 != null) {
            str33 = t17.getImporterInformation();
        } else {
            str33 = null;
        }
        if (str33 == null) {
            str34 = "";
        } else {
            str34 = str33;
        }
        ProductMaterial t18 = entity.t();
        if (t18 != null) {
            str36 = t18.getFreeInformation();
        }
        if (str36 == null) {
            str35 = "";
        } else {
            str35 = str36;
        }
        return new cm.a(z12, str, str2, str4, str6, str7, str8, str9, str10, str11, str13, str15, str16, str17, str19, str21, str23, str25, str27, str29, str30, str32, str34, str35);
    }

    @Override // w7.x
    @NotNull
    public final List<cm.a> b(@NotNull List<? extends ProductCache> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ProductCache entity = (ProductCache) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
