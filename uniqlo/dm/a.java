package dm;

import com.fastretailing.data.product.entity.CategoryResult;
import com.fastretailing.data.product.entity.FeaturesResult;
import com.fastretailing.data.product.entity.KeywordSuggestionResult;
import com.fastretailing.data.product.entity.KeywordsResult;
import com.fastretailing.data.product.entity.ProductTaxonomyCodeItem;
import com.fastretailing.data.product.entity.ProductTaxonomyGenderItem;
import com.fastretailing.data.product.entity.ProductTaxonomyItem;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import em.e;
import gk.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestionMapper.kt */
/* loaded from: classes2.dex */
public final class a implements w7.x<em.e, Pair<? extends ProductTaxonomyResult, ? extends KeywordSuggestionResult>> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [zr.b0] */
    public static em.a d(ProductTaxonomyItem productTaxonomyItem) {
        ArrayList arrayList;
        List list;
        int id2 = productTaxonomyItem.getId();
        String valueOf = String.valueOf(productTaxonomyItem.getName());
        String valueOf2 = String.valueOf(productTaxonomyItem.getKey());
        List<ProductTaxonomyCodeItem> parents = productTaxonomyItem.getParents();
        ArrayList arrayList2 = null;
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
            arrayList2 = new ArrayList(zr.q.i(list3));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ProductTaxonomyCodeItem) it2.next()).getKey());
            }
        }
        if (arrayList2 == null) {
            list = zr.b0.f39229a;
        } else {
            list = arrayList2;
        }
        return new em.a(id2, valueOf, valueOf2, arrayList, list);
    }

    public static ArrayList e(LinkedHashMap linkedHashMap, c0 c0Var, Integer num) {
        boolean z10;
        Iterable iterable = (List) linkedHashMap.get(c0Var);
        if (iterable == null) {
            iterable = zr.b0.f39229a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            em.a aVar = (em.a) obj;
            if (num != null && !aVar.f13287d.contains(num)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0157, code lost:
    
        r10.add(new em.e.c(r13, r6, null, e(r2, gk.c0.CATEGORY, java.lang.Integer.valueOf(r6.f13284a))));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v26, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v28, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final em.e a(Pair<? extends ProductTaxonomyResult, ? extends KeywordSuggestionResult> pair) {
        ?? r62;
        ?? r63;
        ?? r64;
        ?? r42;
        Iterator it;
        Object obj;
        List list;
        List list2;
        boolean z10;
        Object obj2;
        List list3;
        Integer num;
        boolean z11;
        boolean z12;
        String str;
        Pair<? extends ProductTaxonomyResult, ? extends KeywordSuggestionResult> entity = pair;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ProductTaxonomyResult productTaxonomyResult = (ProductTaxonomyResult) entity.f21784a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c0 c0Var = c0.GENDER;
        List<ProductTaxonomyGenderItem> genders = productTaxonomyResult.getGenders();
        if (genders != null) {
            List<ProductTaxonomyGenderItem> list4 = genders;
            r62 = new ArrayList(zr.q.i(list4));
            for (ProductTaxonomyGenderItem productTaxonomyGenderItem : list4) {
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
                r62.add(new em.d(id2, str, genderKey, b0Var, b0Var));
            }
        } else {
            r62 = 0;
        }
        if (r62 == 0) {
            r62 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var, r62);
        c0 c0Var2 = c0.CLASS;
        List<ProductTaxonomyItem> classes = productTaxonomyResult.getClasses();
        if (classes != null) {
            List<ProductTaxonomyItem> list5 = classes;
            r63 = new ArrayList(zr.q.i(list5));
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                r63.add(d((ProductTaxonomyItem) it2.next()));
            }
        } else {
            r63 = 0;
        }
        if (r63 == 0) {
            r63 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var2, r63);
        c0 c0Var3 = c0.CATEGORY;
        List<ProductTaxonomyItem> categories = productTaxonomyResult.getCategories();
        if (categories != null) {
            List<ProductTaxonomyItem> list6 = categories;
            r64 = new ArrayList(zr.q.i(list6));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                r64.add(d((ProductTaxonomyItem) it3.next()));
            }
        } else {
            r64 = 0;
        }
        if (r64 == 0) {
            r64 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var3, r64);
        c0 c0Var4 = c0.SUBCATEGORY;
        List<ProductTaxonomyItem> subcategories = productTaxonomyResult.getSubcategories();
        if (subcategories != null) {
            List<ProductTaxonomyItem> list7 = subcategories;
            r42 = new ArrayList(zr.q.i(list7));
            Iterator it4 = list7.iterator();
            while (it4.hasNext()) {
                r42.add(d((ProductTaxonomyItem) it4.next()));
            }
        } else {
            r42 = 0;
        }
        if (r42 == 0) {
            r42 = zr.b0.f39229a;
        }
        linkedHashMap.put(c0Var4, r42);
        ArrayList e10 = e(linkedHashMap, c0.GENDER, null);
        ArrayList e11 = e(linkedHashMap, c0.CLASS, null);
        ArrayList arrayList = new ArrayList();
        Iterator it5 = e11.iterator();
        while (it5.hasNext()) {
            em.a aVar = (em.a) it5.next();
            List<Integer> list8 = aVar.f13287d;
            ArrayList arrayList2 = new ArrayList(zr.q.i(list8));
            Iterator it6 = list8.iterator();
            while (it6.hasNext()) {
                int intValue = ((Number) it6.next()).intValue();
                Iterator it7 = e10.iterator();
                while (it7.hasNext()) {
                    em.a aVar2 = (em.a) it7.next();
                    if (aVar2.f13284a == intValue) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        break;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            zr.u.l(arrayList2, arrayList);
        }
        ArrayList e12 = e(linkedHashMap, c0.CATEGORY, null);
        ArrayList arrayList3 = new ArrayList();
        Iterator it8 = e12.iterator();
        while (it8.hasNext()) {
            em.a aVar3 = (em.a) it8.next();
            List<Integer> list9 = aVar3.f13287d;
            ArrayList arrayList4 = new ArrayList();
            Iterator it9 = list9.iterator();
            while (it9.hasNext()) {
                int intValue2 = ((Number) it9.next()).intValue();
                ArrayList arrayList5 = new ArrayList();
                Iterator it10 = arrayList.iterator();
                while (it10.hasNext()) {
                    Object next = it10.next();
                    if (((e.c) next).f13309e == intValue2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        arrayList5.add(next);
                    }
                }
                ArrayList arrayList6 = new ArrayList(zr.q.i(arrayList5));
                Iterator it11 = arrayList5.iterator();
                while (it11.hasNext()) {
                    e.c cVar = (e.c) it11.next();
                    arrayList6.add(new e.c(cVar.f13305a, cVar.f13306b, aVar3, e(linkedHashMap, c0.CATEGORY, Integer.valueOf(cVar.f13309e))));
                }
                zr.u.l(arrayList6, arrayList4);
            }
            zr.u.l(arrayList4, arrayList3);
        }
        ArrayList D = zr.z.D(arrayList3, arrayList);
        KeywordSuggestionResult keywordSuggestionResult = (KeywordSuggestionResult) entity.f21785b;
        List<KeywordsResult> keywords = keywordSuggestionResult.getKeywords();
        ArrayList arrayList7 = new ArrayList(zr.q.i(keywords));
        for (KeywordsResult keywordsResult : keywords) {
            arrayList7.add(new e.d(keywordsResult.getTitle(), keywordsResult.getL1CategoryId(), keywordsResult.getL1Category()));
        }
        List<FeaturesResult> features = keywordSuggestionResult.getFeatures();
        ArrayList arrayList8 = new ArrayList(zr.q.i(features));
        for (FeaturesResult featuresResult : features) {
            arrayList8.add(new e.b(featuresResult.getTitle(), featuresResult.getUrl(), featuresResult.getImage()));
        }
        List<CategoryResult> categories2 = keywordSuggestionResult.getCategories();
        ArrayList arrayList9 = new ArrayList(zr.q.i(categories2));
        Iterator it12 = categories2.iterator();
        while (it12.hasNext()) {
            CategoryResult categoryResult = (CategoryResult) it12.next();
            String title = categoryResult.getTitle();
            Integer id3 = categoryResult.getId();
            String l1CategoryName = categoryResult.getL1CategoryName();
            Integer l1CategoryId = categoryResult.getL1CategoryId();
            String l2CategoryName = categoryResult.getL2CategoryName();
            Integer l2CategoryId = categoryResult.getL2CategoryId();
            if (categoryResult.getL2CategoryId() != null) {
                Iterator it13 = arrayList3.iterator();
                while (true) {
                    if (it13.hasNext()) {
                        obj2 = it13.next();
                        em.a aVar4 = ((e.c) obj2).f13307c;
                        if (aVar4 != null) {
                            num = Integer.valueOf(aVar4.f13284a);
                        } else {
                            num = null;
                        }
                        if (Intrinsics.a(num, categoryResult.getId())) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                e.c cVar2 = (e.c) obj2;
                if (cVar2 == null || (list3 = cVar2.f13308d) == null) {
                    list3 = zr.b0.f39229a;
                }
                it = it12;
                list2 = list3;
            } else {
                Iterator it14 = arrayList.iterator();
                while (true) {
                    if (it14.hasNext()) {
                        obj = it14.next();
                        int i10 = ((e.c) obj).f13309e;
                        Integer id4 = categoryResult.getId();
                        it = it12;
                        if (id4 != null && i10 == id4.intValue()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            break;
                        }
                        it12 = it;
                    } else {
                        it = it12;
                        obj = null;
                        break;
                    }
                }
                e.c cVar3 = (e.c) obj;
                if (cVar3 == null || (list = cVar3.f13308d) == null) {
                    list = zr.b0.f39229a;
                }
                list2 = list;
            }
            arrayList9.add(new e.a(title, id3, l1CategoryName, l1CategoryId, l2CategoryName, l2CategoryId, list2, null, null));
            it12 = it;
        }
        return new em.e(D, arrayList7, arrayList8, arrayList9);
    }

    @Override // w7.x
    @NotNull
    public final List<em.e> b(@NotNull List<? extends Pair<? extends ProductTaxonomyResult, ? extends KeywordSuggestionResult>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        throw new yr.g(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Pair entity = (Pair) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new yr.g(null, 1, null);
    }
}
