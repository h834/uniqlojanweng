package dm;

import com.fastretailing.data.product.entity.ProductTaxonomyCodeItem;
import com.fastretailing.data.product.entity.ProductTaxonomyGenderItem;
import com.fastretailing.data.product.entity.ProductTaxonomyItem;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import gk.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTaxonomyMapper.kt */
/* loaded from: classes2.dex */
public final class p implements w7.x<em.j, ProductTaxonomyResult> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [zr.b0] */
    public static em.a d(ProductTaxonomyItem productTaxonomyItem, List list) {
        String str;
        String str2;
        ArrayList arrayList;
        zr.b0 b0Var;
        Object obj;
        String key;
        boolean z10;
        int id2 = productTaxonomyItem.getId();
        String name = productTaxonomyItem.getName();
        if (name == null) {
            str = "";
        } else {
            str = name;
        }
        String key2 = productTaxonomyItem.getKey();
        if (key2 == null) {
            str2 = "";
        } else {
            str2 = key2;
        }
        List<ProductTaxonomyCodeItem> parents = productTaxonomyItem.getParents();
        zr.b0 b0Var2 = null;
        if (parents != null) {
            List<ProductTaxonomyCodeItem> list2 = parents;
            arrayList = new ArrayList(zr.q.i(list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ProductTaxonomyCodeItem) it.next()).getId()));
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = zr.b0.f39229a;
        }
        List<ProductTaxonomyCodeItem> parents2 = productTaxonomyItem.getParents();
        if (parents2 != null) {
            List<ProductTaxonomyCodeItem> list3 = parents2;
            ?? arrayList2 = new ArrayList(zr.q.i(list3));
            for (ProductTaxonomyCodeItem productTaxonomyCodeItem : list3) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        if (((ProductTaxonomyGenderItem) obj).getId() == productTaxonomyCodeItem.getId()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                ProductTaxonomyGenderItem productTaxonomyGenderItem = (ProductTaxonomyGenderItem) obj;
                if (productTaxonomyGenderItem == null || (key = productTaxonomyGenderItem.getGenderKey()) == null) {
                    key = productTaxonomyCodeItem.getKey();
                }
                arrayList2.add(key);
            }
            b0Var2 = arrayList2;
        }
        if (b0Var2 == null) {
            b0Var = zr.b0.f39229a;
        } else {
            b0Var = b0Var2;
        }
        return new em.a(id2, str, str2, arrayList, b0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v16, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v18, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    @Override // w7.x
    public final em.j a(ProductTaxonomyResult productTaxonomyResult) {
        ?? r52;
        ?? r53;
        ?? r54;
        String str;
        ProductTaxonomyResult entity = productTaxonomyResult;
        Intrinsics.checkNotNullParameter(entity, "entity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c0 c0Var = c0.GENDER;
        List<ProductTaxonomyGenderItem> genders = entity.getGenders();
        ?? r42 = 0;
        if (genders != null) {
            List<ProductTaxonomyGenderItem> list = genders;
            r52 = new ArrayList(zr.q.i(list));
            for (ProductTaxonomyGenderItem productTaxonomyGenderItem : list) {
                int id2 = productTaxonomyGenderItem.getId();
                String name = productTaxonomyGenderItem.getName();
                if (name == null) {
                    str = "";
                } else {
                    str = name;
                }
                String genderKey = productTaxonomyGenderItem.getGenderKey();
                if (genderKey == null) {
                    genderKey = "";
                }
                zr.b0 b0Var = zr.b0.f39229a;
                r52.add(new em.d(id2, str, genderKey, b0Var, b0Var));
            }
        } else {
            r52 = 0;
        }
        if (r52 == 0) {
            r52 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var, r52);
        c0 c0Var2 = c0.CLASS;
        List<ProductTaxonomyItem> classes = entity.getClasses();
        if (classes != null) {
            List<ProductTaxonomyItem> list2 = classes;
            r53 = new ArrayList(zr.q.i(list2));
            for (ProductTaxonomyItem productTaxonomyItem : list2) {
                List<ProductTaxonomyGenderItem> genders2 = entity.getGenders();
                if (genders2 == null) {
                    genders2 = zr.b0.f39229a;
                }
                r53.add(d(productTaxonomyItem, genders2));
            }
        } else {
            r53 = 0;
        }
        if (r53 == 0) {
            r53 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var2, r53);
        c0 c0Var3 = c0.CATEGORY;
        List<ProductTaxonomyItem> categories = entity.getCategories();
        if (categories != null) {
            List<ProductTaxonomyItem> list3 = categories;
            r54 = new ArrayList(zr.q.i(list3));
            for (ProductTaxonomyItem productTaxonomyItem2 : list3) {
                List<ProductTaxonomyGenderItem> genders3 = entity.getGenders();
                if (genders3 == null) {
                    genders3 = zr.b0.f39229a;
                }
                r54.add(d(productTaxonomyItem2, genders3));
            }
        } else {
            r54 = 0;
        }
        if (r54 == 0) {
            r54 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var3, r54);
        c0 c0Var4 = c0.SUBCATEGORY;
        List<ProductTaxonomyItem> subcategories = entity.getSubcategories();
        if (subcategories != null) {
            List<ProductTaxonomyItem> list4 = subcategories;
            r42 = new ArrayList(zr.q.i(list4));
            for (ProductTaxonomyItem productTaxonomyItem3 : list4) {
                List<ProductTaxonomyGenderItem> genders4 = entity.getGenders();
                if (genders4 == null) {
                    genders4 = zr.b0.f39229a;
                }
                r42.add(d(productTaxonomyItem3, genders4));
            }
        }
        if (r42 == 0) {
            r42 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var4, r42);
        return new em.j(linkedHashMap);
    }

    @Override // w7.x
    @NotNull
    public final List<em.j> b(@NotNull List<? extends ProductTaxonomyResult> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        throw new yr.g(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ProductTaxonomyResult entity = (ProductTaxonomyResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new yr.g(null, 1, null);
    }
}
