package im;

import am.e;
import com.fastretailing.data.product.entity.ProductAggregations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.p;
import zr.q;
import zr.z;

/* compiled from: ProductAggregationsMapper.kt */
/* loaded from: classes2.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f17083a = new b();

    @Override // im.a
    @NotNull
    public final am.e d(ProductAggregations productAggregations) {
        List<ProductAggregations.Size> list;
        List<ProductAggregations.Color> list2;
        List<ProductAggregations.Flag> list3;
        List<ProductAggregations.Price> list4;
        List<ProductAggregations.Tree.TaxonomyItem> list5;
        List<ProductAggregations.Tree.TaxonomyItem> list6;
        int i10;
        ProductAggregations.Tree tree;
        int i11;
        ProductAggregations.Tree tree2;
        int i12;
        ProductAggregations.Tree tree3;
        boolean z10;
        String str;
        boolean z11;
        String str2;
        String str3;
        String str4;
        String str5;
        List<ProductAggregations.Tree.TaxonomyItem> list7 = null;
        if (productAggregations != null) {
            list = productAggregations.getSizes();
        } else {
            list = null;
        }
        if (list == null) {
            list = b0.f39229a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (o0.f(((ProductAggregations.Size) obj).getCode())) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String name = ((ProductAggregations.Size) next).getName();
            Object obj2 = linkedHashMap.get(name);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(name, obj2);
            }
            ((List) obj2).add(next);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            String str6 = "";
            if (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str7 = (String) entry.getKey();
                List list8 = (List) entry.getValue();
                ArrayList arrayList3 = new ArrayList(q.i(list8));
                Iterator it3 = list8.iterator();
                while (it3.hasNext()) {
                    String code = ((ProductAggregations.Size) it3.next()).getCode();
                    if (code != null) {
                        arrayList3.add(code);
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                }
                Set R = z.R(arrayList3);
                if (str7 != null) {
                    str6 = str7;
                }
                arrayList2.add(new e.f(str6, R));
            } else {
                if (productAggregations != null) {
                    list2 = productAggregations.getColors();
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = b0.f39229a;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it4 = list2.iterator();
                while (true) {
                    boolean z12 = true;
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next2 = it4.next();
                    ProductAggregations.Color color = (ProductAggregations.Color) next2;
                    if (!o0.f(color.getFilterCode()) || !color.getDisplay().getShowFlag()) {
                        z12 = false;
                    }
                    if (z12) {
                        arrayList4.add(next2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(q.i(arrayList4));
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    ProductAggregations.Color color2 = (ProductAggregations.Color) it5.next();
                    String filterCode = color2.getFilterCode();
                    if (filterCode == null) {
                        str2 = "";
                    } else {
                        str2 = filterCode;
                    }
                    String name2 = color2.getName();
                    if (name2 == null) {
                        str3 = "";
                    } else {
                        str3 = name2;
                    }
                    String hexBackgroundColor = color2.getHexBackgroundColor();
                    if (hexBackgroundColor == null) {
                        str4 = "";
                    } else {
                        str4 = hexBackgroundColor;
                    }
                    String code2 = color2.getCode();
                    if (code2 == null) {
                        str5 = "";
                    } else {
                        str5 = code2;
                    }
                    arrayList5.add(new e.a(str2, "", str4, str3, str5));
                }
                if (productAggregations != null) {
                    list3 = productAggregations.getFlags();
                } else {
                    list3 = null;
                }
                if (list3 == null) {
                    list3 = b0.f39229a;
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj3 : list3) {
                    if (o0.f(((ProductAggregations.Flag) obj3).getCode())) {
                        arrayList6.add(obj3);
                    }
                }
                ArrayList arrayList7 = new ArrayList(q.i(arrayList6));
                Iterator it6 = arrayList6.iterator();
                while (it6.hasNext()) {
                    ProductAggregations.Flag flag = (ProductAggregations.Flag) it6.next();
                    String code3 = flag.getCode();
                    if (code3 != null) {
                        String name3 = flag.getName();
                        if (name3 == null) {
                            name3 = "";
                        }
                        arrayList7.add(new e.b(code3, name3));
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                }
                ArrayList f10 = p.f(new e.d(0.0f, 0, false));
                if (productAggregations != null) {
                    list4 = productAggregations.getPrices();
                } else {
                    list4 = null;
                }
                if (list4 == null) {
                    list4 = b0.f39229a;
                }
                List<ProductAggregations.Price> list9 = list4;
                ArrayList arrayList8 = new ArrayList(q.i(list9));
                Iterator<T> it7 = list9.iterator();
                int i13 = 0;
                while (true) {
                    float f11 = Float.MAX_VALUE;
                    if (it7.hasNext()) {
                        Object next3 = it7.next();
                        int i14 = i13 + 1;
                        if (i13 >= 0) {
                            ProductAggregations.Price price = (ProductAggregations.Price) next3;
                            Double to2 = price.getTo();
                            if (to2 != null && to2.doubleValue() == 0.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                Double to3 = price.getTo();
                                str = str6;
                                if (to3 != null) {
                                    f11 = (float) to3.doubleValue();
                                } else {
                                    f11 = 0.0f;
                                }
                            } else {
                                str = str6;
                            }
                            Double to4 = price.getTo();
                            if (to4 != null && to4.doubleValue() == 0.0d) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            arrayList8.add(new e.d(f11, i14, z11));
                            i13 = i14;
                            str6 = str;
                        } else {
                            p.h();
                            throw null;
                        }
                    } else {
                        String str8 = str6;
                        if (arrayList8.isEmpty()) {
                            arrayList8 = z.E(new e.d(Float.MAX_VALUE, 1, true), arrayList8);
                        }
                        ArrayList D = z.D(arrayList8, f10);
                        if (productAggregations != null && (tree3 = productAggregations.getTree()) != null) {
                            list5 = tree3.getGenders();
                        } else {
                            list5 = null;
                        }
                        if (list5 == null) {
                            list5 = b0.f39229a;
                        }
                        List<ProductAggregations.Tree.TaxonomyItem> list10 = list5;
                        ArrayList arrayList9 = new ArrayList(q.i(list10));
                        for (ProductAggregations.Tree.TaxonomyItem taxonomyItem : list10) {
                            Long id2 = taxonomyItem.getId();
                            if (id2 != null) {
                                i12 = (int) id2.longValue();
                            } else {
                                i12 = 0;
                            }
                            String name4 = taxonomyItem.getName();
                            if (name4 == null) {
                                name4 = str8;
                            }
                            arrayList9.add(new e.h(i12, name4));
                        }
                        if (productAggregations != null && (tree2 = productAggregations.getTree()) != null) {
                            list6 = tree2.getClasses();
                        } else {
                            list6 = null;
                        }
                        if (list6 == null) {
                            list6 = b0.f39229a;
                        }
                        List<ProductAggregations.Tree.TaxonomyItem> list11 = list6;
                        ArrayList arrayList10 = new ArrayList(q.i(list11));
                        for (ProductAggregations.Tree.TaxonomyItem taxonomyItem2 : list11) {
                            Long id3 = taxonomyItem2.getId();
                            if (id3 != null) {
                                i11 = (int) id3.longValue();
                            } else {
                                i11 = 0;
                            }
                            String name5 = taxonomyItem2.getName();
                            if (name5 == null) {
                                name5 = str8;
                            }
                            arrayList10.add(new e.h(i11, name5));
                        }
                        if (productAggregations != null && (tree = productAggregations.getTree()) != null) {
                            list7 = tree.getCategories();
                        }
                        if (list7 == null) {
                            list7 = b0.f39229a;
                        }
                        List<ProductAggregations.Tree.TaxonomyItem> list12 = list7;
                        ArrayList arrayList11 = new ArrayList(q.i(list12));
                        for (ProductAggregations.Tree.TaxonomyItem taxonomyItem3 : list12) {
                            Long id4 = taxonomyItem3.getId();
                            if (id4 != null) {
                                i10 = (int) id4.longValue();
                            } else {
                                i10 = 0;
                            }
                            String name6 = taxonomyItem3.getName();
                            if (name6 == null) {
                                name6 = str8;
                            }
                            arrayList11.add(new e.h(i10, name6));
                        }
                        return new am.e(null, null, arrayList2, arrayList5, D, arrayList7, arrayList9, arrayList10, arrayList11);
                    }
                }
            }
        }
    }
}
