package zl;

import com.fastretailing.data.product.entity.ProductTaxonomyGenderItem;
import com.fastretailing.data.product.entity.ProductTaxonomyItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCategoryDataMapper.kt */
/* loaded from: classes2.dex */
public final class c0 implements w7.x<em.f, yr.l<? extends ProductTaxonomyGenderItem, ? extends ProductTaxonomyItem, ? extends ProductTaxonomyItem>> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final em.f a(yr.l<? extends ProductTaxonomyGenderItem, ? extends ProductTaxonomyItem, ? extends ProductTaxonomyItem> lVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String name;
        String key;
        String name2;
        String key2;
        String name3;
        String genderKey;
        yr.l<? extends ProductTaxonomyGenderItem, ? extends ProductTaxonomyItem, ? extends ProductTaxonomyItem> entity = lVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ProductTaxonomyGenderItem productTaxonomyGenderItem = (ProductTaxonomyGenderItem) entity.f37747a;
        ProductTaxonomyItem productTaxonomyItem = (ProductTaxonomyItem) entity.f37748b;
        ProductTaxonomyItem productTaxonomyItem2 = (ProductTaxonomyItem) entity.f37749c;
        if (productTaxonomyGenderItem == null || (genderKey = productTaxonomyGenderItem.getGenderKey()) == null) {
            str = "";
        } else {
            str = genderKey;
        }
        if (productTaxonomyGenderItem == null || (name3 = productTaxonomyGenderItem.getName()) == null) {
            str2 = "";
        } else {
            str2 = name3;
        }
        if (productTaxonomyItem == null || (key2 = productTaxonomyItem.getKey()) == null) {
            str3 = "";
        } else {
            str3 = key2;
        }
        if (productTaxonomyItem == null || (name2 = productTaxonomyItem.getName()) == null) {
            str4 = "";
        } else {
            str4 = name2;
        }
        if (productTaxonomyItem2 == null || (key = productTaxonomyItem2.getKey()) == null) {
            str5 = "";
        } else {
            str5 = key;
        }
        if (productTaxonomyItem2 == null || (name = productTaxonomyItem2.getName()) == null) {
            str6 = "";
        } else {
            str6 = name;
        }
        return new em.f(str2, str, str4, str3, str6, str5);
    }

    @Override // w7.x
    @NotNull
    public final List<em.f> b(@NotNull List<? extends yr.l<? extends ProductTaxonomyGenderItem, ? extends ProductTaxonomyItem, ? extends ProductTaxonomyItem>> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        yr.l entity = (yr.l) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
