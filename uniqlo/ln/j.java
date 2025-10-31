package ln;

import ag.x;
import ak.m;
import an.a0;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import bk.a;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.sm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ln.l;
import ms.y;
import org.jetbrains.annotations.NotNull;
import sk.k2;
import zr.p;
import zr.q;

/* compiled from: NewCategoryContentFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class j extends Fragment implements ie0 {

    /* renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f22667o0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public sm f22668f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public fn.a f22669h0;

    /* renamed from: i0, reason: collision with root package name */
    public a0 f22670i0;

    /* renamed from: j0, reason: collision with root package name */
    public k7.b f22671j0;

    /* renamed from: k0, reason: collision with root package name */
    public hj.j f22672k0;

    /* renamed from: l0, reason: collision with root package name */
    public ak.m f22673l0;

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final xq.a f22674m0 = new xq.a();

    /* renamed from: n0, reason: collision with root package name */
    public androidx.appcompat.app.b f22675n0;

    /* compiled from: NewCategoryContentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<gk.n, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f22676a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y<PagingAdapter<l.a>> f22677b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<a.C0076a> f22678c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PagingAdapter pagingAdapter, j jVar, y yVar) {
            super(1);
            this.f22676a = jVar;
            this.f22677b = yVar;
            this.f22678c = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            j jVar = this.f22676a;
            androidx.appcompat.app.b bVar = jVar.f22675n0;
            if (bVar == null) {
                String h = a0.f.h(jVar.g0().getString(R.string.text_app_error_general), "\nOS: Offline");
                b.a aVar = new b.a(jVar.g0(), R.style.CustomDialog);
                aVar.b(R.string.text_system_error);
                aVar.f2134a.f2115f = h;
                bVar = aVar.setPositiveButton(R.string.text_retry, new o9.c(jVar, 3)).setNegativeButton(R.string.text_ok, new jn.b(1)).create();
                bVar.setOnShowListener(new in.k(1));
                Intrinsics.checkNotNullExpressionValue(bVar, "apply(...)");
                jVar.f22675n0 = bVar;
            }
            bVar.show();
            this.f22677b.f23716a.N(new d9.k(0), true);
            this.f22678c.N(new d9.k(0), true);
            return Unit.f21786a;
        }
    }

    /* compiled from: NewCategoryContentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<m.c, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f22679a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y<PagingAdapter<l.a>> f22680b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<a.C0076a> f22681c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PagingAdapter pagingAdapter, j jVar, y yVar) {
            super(1);
            this.f22679a = jVar;
            this.f22680b = yVar;
            this.f22681c = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(m.c cVar) {
            m.c cVar2 = cVar;
            String str = cVar2.f1182a;
            int i10 = j.f22667o0;
            boolean a10 = Intrinsics.a(str, this.f22679a.s0());
            PagingAdapter pagingAdapter = this.f22680b.f23716a;
            List<a.c> list = cVar2.f1184c;
            List<a.c> list2 = list;
            ArrayList arrayList = new ArrayList(q.i(list2));
            Iterator<T> it = list2.iterator();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                boolean hasNext = it.hasNext();
                boolean z10 = true;
                int i13 = cVar2.f1183b;
                if (hasNext) {
                    Object next = it.next();
                    int i14 = i12 + 1;
                    if (i12 >= 0) {
                        a.c cVar3 = (a.c) next;
                        if (a10) {
                            if (i12 == i13) {
                                arrayList.add(new l.a(z10, cVar3));
                                i12 = i14;
                            }
                            z10 = false;
                            arrayList.add(new l.a(z10, cVar3));
                            i12 = i14;
                        } else {
                            if (i12 == 0) {
                                arrayList.add(new l.a(z10, cVar3));
                                i12 = i14;
                            }
                            z10 = false;
                            arrayList.add(new l.a(z10, cVar3));
                            i12 = i14;
                        }
                    } else {
                        p.h();
                        throw null;
                    }
                } else {
                    pagingAdapter.S(arrayList, true);
                    if (a10) {
                        i11 = i13;
                    }
                    this.f22681c.S(list.get(i11).f6847c, true);
                    return Unit.f21786a;
                }
            }
        }
    }

    /* compiled from: NewCategoryContentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<m.d, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f22682a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<a.C0076a> f22683b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ y<PagingAdapter<l.a>> f22684c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PagingAdapter pagingAdapter, j jVar, y yVar) {
            super(1);
            this.f22682a = jVar;
            this.f22683b = pagingAdapter;
            this.f22684c = yVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(m.d dVar) {
            String str;
            String str2;
            m.d dVar2 = dVar;
            boolean z10 = !dVar2.f1185a.f6847c.isEmpty();
            j jVar = this.f22682a;
            a.c cVar = dVar2.f1185a;
            if (z10) {
                sm smVar = jVar.f22668f0;
                if (smVar != null) {
                    RecyclerView.f adapter = smVar.C.getAdapter();
                    if (adapter != null) {
                        PagingAdapter<l.a> pagingAdapter = this.f22684c.f23716a;
                        int m4 = pagingAdapter.m();
                        ArrayList arrayList = new ArrayList(m4);
                        for (int i10 = 0; i10 < m4; i10++) {
                            arrayList.add(pagingAdapter.I(i10));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (next instanceof l.b) {
                                arrayList2.add(next);
                            }
                        }
                        int i11 = dVar2.f1186b;
                        ((l.b) arrayList2.get(i11)).f22690d.f22688a = false;
                        adapter.q(i11);
                    }
                    this.f22683b.S(cVar.f6847c, true);
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            } else {
                sk.m mVar = cVar.f6848d;
                if (mVar instanceof k2) {
                    fn.a aVar = jVar.f22669h0;
                    if (aVar != null) {
                        k2 k2Var = (k2) mVar;
                        fn.a.S(aVar, k2Var.f31003e, k2Var.f31002d, null, null, null, 124);
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                }
            }
            hj.j jVar2 = jVar.f22672k0;
            if (jVar2 != null) {
                String upperCase = jVar.s0().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                sk.m mVar2 = cVar.f6848d;
                if (mVar2 != null) {
                    str = mVar2.f31004a;
                } else {
                    str = null;
                }
                if (mVar2 != null) {
                    str2 = mVar2.f31005b;
                } else {
                    str2 = null;
                }
                hj.j.t(jVar2, "cms", "click_cms_content", x.h(str, "_", str2), null, upperCase, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
                hj.j jVar3 = jVar.f22672k0;
                if (jVar3 != null) {
                    hj.j.t(jVar3, "search_by_category", "click_category", cVar.f6845a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "search_by_category", null, 786424);
                    return Unit.f21786a;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            Intrinsics.k("firebaseAnalyticsManager");
            throw null;
        }
    }

    /* compiled from: NewCategoryContentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Pair<? extends String, ? extends sk.m>, Unit> {
        public d() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends sk.m> pair) {
            Pair<? extends String, ? extends sk.m> pair2 = pair;
            String str = (String) pair2.f21784a;
            sk.m mVar = (sk.m) pair2.f21785b;
            if (mVar instanceof sk.h) {
                j jVar = j.this;
                hj.j jVar2 = jVar.f22672k0;
                if (jVar2 != null) {
                    String upperCase = jVar.s0().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    StringBuilder m4 = a2.p.m(mVar.f31004a, "_");
                    m4.append(mVar.f31005b);
                    hj.j.t(jVar2, "cms", "click_cms_content", m4.toString(), null, upperCase, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
                    fn.a aVar = jVar.f22669h0;
                    if (aVar != null) {
                        v f02 = jVar.f0();
                        Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                        a0 a0Var = jVar.f22670i0;
                        if (a0Var != null) {
                            k7.b bVar = jVar.f22671j0;
                            if (bVar != null) {
                                sk.h hVar = (sk.h) mVar;
                                an.m mVar2 = new an.m(new sn.n(aVar, f02, a0Var, bVar, hVar.f30945e));
                                Uri parse = Uri.parse(hVar.f30946f);
                                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                                mVar2.a(parse);
                                hj.j jVar3 = jVar.f22672k0;
                                if (jVar3 != null) {
                                    hj.j.t(jVar3, "search_by_category", "click_category", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "search_by_category", null, 786424);
                                } else {
                                    Intrinsics.k("firebaseAnalyticsManager");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("endpoint");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("featureFlagsConfiguration");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                } else {
                    Intrinsics.k("firebaseAnalyticsManager");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            this.f22673l0 = (ak.m) new r0(this, bVar).a(ak.m.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = sm.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        sm smVar = (sm) h1.v.Y(inflater, R.layout.fragment_new_category_content, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(smVar, "inflate(...)");
        this.f22668f0 = smVar;
        if (smVar != null) {
            View view = smVar.f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f22674m0.d();
        this.M = true;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, com.fastretailing.design.paging.PagingAdapter] */
    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Resources x10 = x();
        Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
        ak.m mVar = this.f22673l0;
        if (mVar != null) {
            PagingAdapter pagingAdapter = new PagingAdapter(new n(x10, mVar), false, 20);
            pagingAdapter.f8187v = 8;
            pagingAdapter.N(new d9.m(), true);
            sm smVar = this.f22668f0;
            if (smVar != null) {
                RecyclerView listSubCategory = smVar.D;
                Intrinsics.checkNotNullExpressionValue(listSubCategory, "listSubCategory");
                pagingAdapter.P(listSubCategory);
                y yVar = new y();
                int integer = x().getInteger(R.integer.product_search_category_list_column_num);
                ak.m mVar2 = this.f22673l0;
                if (mVar2 != null) {
                    ?? pagingAdapter2 = new PagingAdapter(new l(integer, mVar2), false, 20);
                    pagingAdapter2.f8187v = 16;
                    pagingAdapter2.N(new d9.m(), true);
                    sm smVar2 = this.f22668f0;
                    if (smVar2 != null) {
                        RecyclerView listCategory = smVar2.C;
                        Intrinsics.checkNotNullExpressionValue(listCategory, "listCategory");
                        pagingAdapter2.P(listCategory);
                        yVar.f23716a = pagingAdapter2;
                        sm smVar3 = this.f22668f0;
                        if (smVar3 != null) {
                            DisplayMetrics displayMetrics = x().getDisplayMetrics();
                            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
                            smVar3.D.h(new bp.a((int) lj.k.a(8, displayMetrics)));
                            ak.m mVar3 = this.f22673l0;
                            if (mVar3 != null) {
                                cr.k h = or.c.h(a0.a.h(mVar3.s(), "observeOn(...)"), null, null, new a(pagingAdapter, this, yVar), 3);
                                xq.a aVar = this.f22674m0;
                                or.a.a(h, aVar);
                                ak.m mVar4 = this.f22673l0;
                                if (mVar4 != null) {
                                    mVar4.x(s0());
                                    ak.m mVar5 = this.f22673l0;
                                    if (mVar5 != null) {
                                        h0 r10 = mVar5.f1175r.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                        or.a.a(or.c.h(r10, null, null, new b(pagingAdapter, this, yVar), 3), aVar);
                                        ak.m mVar6 = this.f22673l0;
                                        if (mVar6 != null) {
                                            h0 r11 = mVar6.f1177t.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                            or.a.a(or.c.h(r11, null, null, new c(pagingAdapter, this, yVar), 3), aVar);
                                            ak.m mVar7 = this.f22673l0;
                                            if (mVar7 != null) {
                                                h0 r12 = mVar7.u.r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                or.a.a(or.c.h(r12, null, null, new d(), 3), aVar);
                                                return;
                                            }
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    public final String s0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("args_gender");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
