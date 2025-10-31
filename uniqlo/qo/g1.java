package qo;

import am.e;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.uniqlo.sg.catalogue.R;
import ij.kx;
import ij.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterTaxonomySectionCell.kt */
/* loaded from: classes2.dex */
public final class g1 extends c0 {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f28664x = 0;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final dm.w f28665i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final dm.y f28666j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final em.c f28667k;

    /* renamed from: l, reason: collision with root package name */
    public kx f28668l;

    /* renamed from: m, reason: collision with root package name */
    public String f28669m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f28670n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayAdapter<String> f28671o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final ArrayList f28672p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final ArrayList f28673q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayAdapter<String> f28674r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final ArrayList f28675s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final ArrayList f28676t;
    public ArrayAdapter<String> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final ArrayList f28677v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final ArrayList f28678w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(@NotNull dm.w viewModel, @NotNull dm.y searchFilterViewModel, @NotNull em.c tag, boolean z10) {
        super(viewModel, R.layout.view_search_filter_taxonomy, em.b.TAXONOMY, z10);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(searchFilterViewModel, "searchFilterViewModel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f28665i = viewModel;
        this.f28666j = searchFilterViewModel;
        this.f28667k = tag;
        this.f28672p = new ArrayList();
        this.f28673q = new ArrayList();
        this.f28675s = new ArrayList();
        this.f28676t = new ArrayList();
        this.f28677v = new ArrayList();
        this.f28678w = new ArrayList();
    }

    public final void A(boolean z10) {
        int i10;
        kx kxVar = this.f28668l;
        if (kxVar != null) {
            kxVar.D.setEnabled(z10);
            kx kxVar2 = this.f28668l;
            if (kxVar2 != null) {
                kxVar2.G.setEnabled(z10);
                kx kxVar3 = this.f28668l;
                if (kxVar3 != null) {
                    kxVar3.E.setEnabled(z10);
                    kx kxVar4 = this.f28668l;
                    if (kxVar4 != null) {
                        kxVar4.C.setEnabled(z10);
                        kx kxVar5 = this.f28668l;
                        if (kxVar5 != null) {
                            kxVar5.F.setEnabled(z10);
                            kx kxVar6 = this.f28668l;
                            if (kxVar6 != null) {
                                int i11 = 0;
                                if (!z10) {
                                    i10 = 0;
                                } else {
                                    i10 = 8;
                                }
                                kxVar6.F.setVisibility(i10);
                                kx kxVar7 = this.f28668l;
                                if (kxVar7 != null) {
                                    if (!z10) {
                                        i11 = 8;
                                    }
                                    kxVar7.G.setVisibility(i11);
                                    return;
                                }
                                Intrinsics.k("contentBinding");
                                throw null;
                            }
                            Intrinsics.k("contentBinding");
                            throw null;
                        }
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                    Intrinsics.k("contentBinding");
                    throw null;
                }
                Intrinsics.k("contentBinding");
                throw null;
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
        Intrinsics.k("contentBinding");
        throw null;
    }

    public final void B(Integer num, @NotNull List contents) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(contents, "contents");
        kx kxVar = this.f28668l;
        if (kxVar != null) {
            if (!kxVar.F.isEnabled()) {
                return;
            }
            Integer b9 = lj.h.b(contents, new d1(num));
            if (b9 != null) {
                i10 = b9.intValue() + 1;
            } else {
                i10 = 0;
            }
            String str = this.f28669m;
            if (str != null) {
                List b10 = zr.o.b(str);
                List list = contents;
                ArrayList arrayList = new ArrayList(zr.q.i(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e.h) it.next()).f1257b);
                }
                ArrayList D = zr.z.D(arrayList, b10);
                List b11 = zr.o.b(null);
                ArrayList arrayList2 = new ArrayList(zr.q.i(list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(((e.h) it2.next()).f1256a));
                }
                ArrayList D2 = zr.z.D(arrayList2, b11);
                ArrayList arrayList3 = this.f28675s;
                arrayList3.clear();
                ArrayList arrayList4 = this.f28676t;
                arrayList4.clear();
                arrayList3.addAll(D);
                arrayList4.addAll(D2);
                ArrayAdapter<String> arrayAdapter = this.f28674r;
                if (arrayAdapter == null) {
                    kx kxVar2 = this.f28668l;
                    if (kxVar2 != null) {
                        ArrayAdapter<String> arrayAdapter2 = new ArrayAdapter<>(kxVar2.D.getContext(), R.layout.taxonomy_spinner_item, arrayList3);
                        this.f28674r = arrayAdapter2;
                        kx kxVar3 = this.f28668l;
                        if (kxVar3 != null) {
                            kxVar3.D.setAdapter((SpinnerAdapter) arrayAdapter2);
                            kx kxVar4 = this.f28668l;
                            if (kxVar4 != null) {
                                kxVar4.D.setSelection(i10);
                                kx kxVar5 = this.f28668l;
                                if (kxVar5 != null) {
                                    if (i10 != 0) {
                                        i11 = 0;
                                    } else {
                                        i11 = 8;
                                    }
                                    kxVar5.I.setVisibility(i11);
                                    kx kxVar6 = this.f28668l;
                                    if (kxVar6 != null) {
                                        kxVar6.D.setOnItemSelectedListener(new y0(this));
                                    } else {
                                        Intrinsics.k("contentBinding");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("contentBinding");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("contentBinding");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("contentBinding");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                } else {
                    arrayAdapter.notifyDataSetChanged();
                }
                if (num == null) {
                    kx kxVar7 = this.f28668l;
                    if (kxVar7 != null) {
                        kxVar7.D.setSelection(0);
                        return;
                    } else {
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                }
                return;
            }
            Intrinsics.k("allString");
            throw null;
        }
        Intrinsics.k("contentBinding");
        throw null;
    }

    public final void C(Integer num, @NotNull List contents) {
        int i10;
        Intrinsics.checkNotNullParameter(contents, "contents");
        Integer b9 = lj.h.b(contents, new e1(num));
        if (b9 != null) {
            i10 = b9.intValue() + 1;
        } else {
            i10 = 0;
        }
        String str = this.f28669m;
        if (str != null) {
            List b10 = zr.o.b(str);
            List list = contents;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((e.h) it.next()).f1257b);
            }
            ArrayList D = zr.z.D(arrayList, b10);
            List b11 = zr.o.b(null);
            ArrayList arrayList2 = new ArrayList(zr.q.i(list));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((e.h) it2.next()).f1256a));
            }
            ArrayList D2 = zr.z.D(arrayList2, b11);
            ArrayList arrayList3 = this.f28672p;
            arrayList3.clear();
            ArrayList arrayList4 = this.f28673q;
            arrayList4.clear();
            arrayList3.addAll(D);
            arrayList4.addAll(D2);
            ArrayAdapter<String> arrayAdapter = this.f28671o;
            if (arrayAdapter == null) {
                kx kxVar = this.f28668l;
                if (kxVar != null) {
                    ArrayAdapter<String> arrayAdapter2 = new ArrayAdapter<>(kxVar.H.getContext(), R.layout.taxonomy_spinner_item, arrayList3);
                    this.f28671o = arrayAdapter2;
                    kx kxVar2 = this.f28668l;
                    if (kxVar2 != null) {
                        kxVar2.H.setAdapter((SpinnerAdapter) arrayAdapter2);
                        kx kxVar3 = this.f28668l;
                        if (kxVar3 != null) {
                            kxVar3.H.setSelection(i10);
                            kx kxVar4 = this.f28668l;
                            if (kxVar4 != null) {
                                kxVar4.H.setOnItemSelectedListener(new z0(this));
                            } else {
                                Intrinsics.k("contentBinding");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("contentBinding");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            } else {
                arrayAdapter.notifyDataSetChanged();
            }
            if (num == null) {
                kx kxVar5 = this.f28668l;
                if (kxVar5 != null) {
                    kxVar5.H.setSelection(0);
                    return;
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            }
            return;
        }
        Intrinsics.k("allString");
        throw null;
    }

    public final void D(Integer num, @NotNull List contents) {
        int i10;
        Intrinsics.checkNotNullParameter(contents, "contents");
        Integer b9 = lj.h.b(contents, new f1(num));
        if (b9 != null) {
            i10 = b9.intValue() + 1;
        } else {
            i10 = 0;
        }
        String str = this.f28669m;
        if (str != null) {
            List b10 = zr.o.b(str);
            List list = contents;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((e.h) it.next()).f1257b);
            }
            ArrayList D = zr.z.D(arrayList, b10);
            List b11 = zr.o.b(null);
            ArrayList arrayList2 = new ArrayList(zr.q.i(list));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((e.h) it2.next()).f1256a));
            }
            ArrayList D2 = zr.z.D(arrayList2, b11);
            ArrayList arrayList3 = this.f28677v;
            arrayList3.clear();
            ArrayList arrayList4 = this.f28678w;
            arrayList4.clear();
            arrayList3.addAll(D);
            arrayList4.addAll(D2);
            if (this.u == null) {
                kx kxVar = this.f28668l;
                if (kxVar != null) {
                    ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(kxVar.J.getContext(), R.layout.taxonomy_spinner_item, arrayList3);
                    this.u = arrayAdapter;
                    kx kxVar2 = this.f28668l;
                    if (kxVar2 != null) {
                        kxVar2.J.setAdapter((SpinnerAdapter) arrayAdapter);
                        kx kxVar3 = this.f28668l;
                        if (kxVar3 != null) {
                            kxVar3.J.setSelection(i10);
                            kx kxVar4 = this.f28668l;
                            if (kxVar4 != null) {
                                kxVar4.J.setOnItemSelectedListener(new c1(this));
                            } else {
                                Intrinsics.k("contentBinding");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("contentBinding");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            }
            if (num == null) {
                kx kxVar5 = this.f28668l;
                if (kxVar5 != null) {
                    kxVar5.J.setSelection(0);
                    return;
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            }
            return;
        }
        Intrinsics.k("allString");
        throw null;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        g1 g1Var;
        Intrinsics.checkNotNullParameter(other, "other");
        em.c cVar = null;
        if (other instanceof g1) {
            g1Var = (g1) other;
        } else {
            g1Var = null;
        }
        if (g1Var != null) {
            cVar = g1Var.f28667k;
        }
        if (cVar == this.f28667k) {
            return true;
        }
        return false;
    }

    @Override // qo.c0, hp.a
    /* renamed from: y */
    public final void w(@NotNull y2 viewBinding, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        super.w(viewBinding, i10);
        h1.v vVar = z().C.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewSearchFilterTaxonomyBinding");
        this.f28668l = (kx) vVar;
        String string = z().f15082e.getContext().getString(R.string.text_all);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f28669m = string;
        Intrinsics.checkNotNullExpressionValue(z().f15082e.getContext().getString(R.string.text_search_filter_select_category_message_01), "getString(...)");
        em.c cVar = em.c.CATEGORY;
        dm.w wVar = this.f28665i;
        h1.n u = wVar.u(cVar);
        u.h(new a1(u, this));
        A(u.f15069b);
        h1.n u10 = wVar.u(em.c.SUBCATEGORY);
        u10.h(new b1(u10, this));
        kx kxVar = this.f28668l;
        if (kxVar != null) {
            if (u10.f15069b) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            kxVar.I.setVisibility(i11);
            kx kxVar2 = this.f28668l;
            if (kxVar2 != null) {
                Spinner spinnerGender = kxVar2.H;
                Intrinsics.checkNotNullExpressionValue(spinnerGender, "spinnerGender");
                spinnerGender.setOnTouchListener(new jd.h(this, 1));
                kx kxVar3 = this.f28668l;
                if (kxVar3 != null) {
                    Spinner spinnerCategory = kxVar3.D;
                    Intrinsics.checkNotNullExpressionValue(spinnerCategory, "spinnerCategory");
                    spinnerCategory.setOnTouchListener(new jd.h(this, 1));
                    kx kxVar4 = this.f28668l;
                    if (kxVar4 != null) {
                        Spinner spinnerSubcategory = kxVar4.J;
                        Intrinsics.checkNotNullExpressionValue(spinnerSubcategory, "spinnerSubcategory");
                        spinnerSubcategory.setOnTouchListener(new jd.h(this, 1));
                        viewBinding.H();
                        return;
                    }
                    Intrinsics.k("contentBinding");
                    throw null;
                }
                Intrinsics.k("contentBinding");
                throw null;
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
        Intrinsics.k("contentBinding");
        throw null;
    }
}
