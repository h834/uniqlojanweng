package po;

import ag.x;
import android.content.Context;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import ij.dd;
import ij.de;
import ij.fe;
import ij.sw;
import ij.vc;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po.i;
import zl.g0;
import zl.m1;
import zl.m3;
import zr.z;

/* compiled from: QueryRelaxationProductListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class i implements d9.g<m3> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final zl.n f27781a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final dm.q f27782b;

    /* renamed from: c, reason: collision with root package name */
    public final int f27783c;

    /* compiled from: QueryRelaxationProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<dd> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final zl.n f27784d;

        public a(@NotNull zl.n viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f27784d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_search_failure;
        }

        @Override // hp.a
        public final void w(dd ddVar, int i10) {
            dd viewBinding = ddVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f27784d);
        }
    }

    /* compiled from: QueryRelaxationProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<vc> {

        /* renamed from: d, reason: collision with root package name */
        public final int f27785d = R.drawable.placeholder_grey_rectangle;

        /* renamed from: e, reason: collision with root package name */
        public final int f27786e;

        public b(int i10) {
            this.f27786e = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_placeholder;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f27786e;
        }

        @Override // hp.a
        public final void w(vc vcVar, int i10) {
            vc viewBinding = vcVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.E.setImageResource(this.f27785d);
            viewBinding.H();
        }
    }

    /* compiled from: QueryRelaxationProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<de> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m3 f27787d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final zl.n f27788e;

        /* renamed from: f, reason: collision with root package name */
        public int f27789f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final a f27790g;

        /* compiled from: QueryRelaxationProductListPagingItemFactory.kt */
        /* loaded from: classes2.dex */
        public static final class a extends RecyclerView.s {
            public a() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.s
            public final void a(int i10, @NotNull RecyclerView recyclerView) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                int measuredHeight = recyclerView.getMeasuredHeight();
                if (measuredHeight != 0) {
                    c cVar = c.this;
                    if (cVar.f27789f < measuredHeight) {
                        cVar.f27789f = measuredHeight;
                        recyclerView.setMinimumHeight(measuredHeight);
                    }
                }
            }
        }

        public c(@NotNull m3 content, @NotNull zl.n productListViewModel, @NotNull dm.q searchContentsViewModel) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
            Intrinsics.checkNotNullParameter(searchContentsViewModel, "searchContentsViewModel");
            this.f27787d = content;
            this.f27788e = productListViewModel;
            this.f27790g = new a();
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_query_relaxation_content;
        }

        @Override // gp.i
        public final Object o(@NotNull gp.i<?> newItem) {
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return ((c) newItem).f27787d.f38810b;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof c) {
                if (Intrinsics.a(this.f27787d, ((c) other).f27787d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof c) && Intrinsics.a(this.f27787d.f38809a, ((c) other).f27787d.f38809a)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(de deVar, final int i10) {
            String str;
            Parcelable parcelable;
            boolean z10;
            String str2;
            boolean z11;
            de viewBinding = deVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            m3 m3Var = this.f27787d;
            int min = Math.min(m3Var.f38810b.size(), 10);
            String string = viewBinding.f15082e.getContext().getString(R.string.text_search_query);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i11 = 0;
            String str3 = m3Var.f38809a;
            viewBinding.F.setText(a0.f.n(new Object[]{str3}, 1, string, "format(...)"));
            List<String> list = this.f27788e.r1;
            if (str3 == null) {
                str = "";
            } else {
                str = str3;
            }
            CharSequence charSequence = "";
            for (String str4 : list) {
                if (!Intrinsics.a(str4, str)) {
                    SpannableString spannableString = new SpannableString(str4);
                    spannableString.setSpan(new StrikethroughSpan(), 0, str4.length(), 0);
                    charSequence = TextUtils.concat(charSequence, " ", spannableString);
                    Intrinsics.checkNotNullExpressionValue(charSequence, "concat(...)");
                }
            }
            viewBinding.E.setText(charSequence);
            gp.e eVar = new gp.e();
            RecyclerView recyclerView = viewBinding.D;
            RecyclerView.n layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                parcelable = layoutManager.q0();
            } else {
                parcelable = null;
            }
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(0));
            recyclerView.setItemViewCacheSize(min);
            recyclerView.setAdapter(eVar);
            RecyclerView.n layoutManager2 = recyclerView.getLayoutManager();
            if (layoutManager2 != null) {
                layoutManager2.p0(parcelable);
            }
            recyclerView.i(this.f27790g);
            List<g0> list2 = m3Var.f38810b;
            List I = z.I(list2, min);
            ArrayList arrayList = new ArrayList(zr.q.i(I));
            boolean z12 = false;
            for (Object obj : I) {
                int i12 = i11 + 1;
                if (i11 >= 0) {
                    g0 g0Var = (g0) obj;
                    if (str3 == null) {
                        str2 = "";
                    } else {
                        str2 = str3;
                    }
                    zl.n nVar = this.f27788e;
                    if (i11 == 0) {
                        z12 = true;
                    }
                    boolean z13 = z12;
                    if (i11 == min - 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    arrayList.add(new e(g0Var, str2, nVar, z13, z11, i10));
                    z12 = false;
                    i11 = i12;
                } else {
                    zr.p.h();
                    throw null;
                }
            }
            eVar.E(arrayList);
            if (list2.size() >= 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            viewBinding.n0(Boolean.valueOf(z10));
            viewBinding.C.setOnClickListener(new View.OnClickListener() { // from class: po.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.c this$0 = i.c.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    zl.n nVar2 = this$0.f27788e;
                    String query = this$0.f27787d.f38809a;
                    if (query == null) {
                        query = "";
                    }
                    nVar2.getClass();
                    Intrinsics.checkNotNullParameter(query, "query");
                    nVar2.A0.c(query);
                    zl.n nVar3 = this$0.f27788e;
                    hj.j.t(nVar3.u, "queryrelaxation", "click_view_more", null, null, null, null, null, null, null, null, null, null, null, x.f("row_", i10 + 1), null, nVar3.f38763i0, null, null, null, 966652);
                }
            });
            viewBinding.H();
        }
    }

    /* compiled from: QueryRelaxationProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class d extends hp.a<fe> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final zl.n f27792d;

        public d(@NotNull zl.n productListViewModel) {
            Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
            this.f27792d = productListViewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_query_relaxation_search_by_other;
        }

        @Override // hp.a
        public final void w(fe feVar, int i10) {
            fe viewBinding = feVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f27792d);
        }
    }

    /* compiled from: QueryRelaxationProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class e extends hp.a<sw> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final g0 f27793d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f27794e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final m1 f27795f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f27796g;
        public final boolean h;

        /* renamed from: i, reason: collision with root package name */
        public final int f27797i;

        public e(@NotNull g0 product, @NotNull String query, @NotNull zl.n vm2, boolean z10, boolean z11, int i10) {
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(query, "query");
            Intrinsics.checkNotNullParameter(vm2, "vm");
            this.f27793d = product;
            this.f27794e = query;
            this.f27795f = vm2;
            this.f27796g = z10;
            this.h = z11;
            this.f27797i = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.view_query_relaxation_item;
        }

        @Override // gp.i
        public final Object o(@NotNull gp.i<?> newItem) {
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Boolean.valueOf(((e) newItem).f27793d.f38627z);
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof e) {
                if (Intrinsics.a(this.f27793d, ((e) other).f27793d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof e) && Intrinsics.a(this.f27793d.f38616f, ((e) other).f27793d.f38616f)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(sw swVar, int i10) {
            sw viewBinding = swVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            g0 g0Var = this.f27793d;
            h1.n nVar = new h1.n(g0Var.f38627z);
            Intrinsics.checkNotNullParameter(nVar, "<set-?>");
            g0Var.E = nVar;
            viewBinding.o0(this.f27795f);
            viewBinding.n0(g0Var);
            viewBinding.p0(this.f27794e);
            viewBinding.q0(Integer.valueOf(this.f27797i));
            View view = viewBinding.f15082e;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int c10 = y9.c.c(context);
            float f10 = 0.0f;
            boolean z10 = this.h;
            boolean z11 = this.f27796g;
            if ((z11 && z10) || z11) {
                lj.b.q(view, lj.k.b(20));
                lj.b.o(view, 0.0f);
            } else {
                if (z10) {
                    f10 = lj.k.b(20);
                }
                lj.b.o(view, f10);
                lj.b.q(view, c10 * 0.032f);
            }
            float f11 = c10;
            view.getLayoutParams().width = (int) ((f11 - ((0.032f * f11) * 5)) / 2.5f);
            viewBinding.H();
        }
    }

    public i(@NotNull zl.n productListViewModel, @NotNull dm.q searchContentsViewModel) {
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(searchContentsViewModel, "searchContentsViewModel");
        this.f27781a = productListViewModel;
        this.f27782b = searchContentsViewModel;
        this.f27783c = 1;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new d(this.f27781a);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> b() {
        return new d(this.f27781a);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Integer num = status.f11807a;
        int value = o.a.OFFLINE.getValue();
        zl.n nVar = this.f27781a;
        if (num != null && num.intValue() == value) {
            return new ep.i(nVar);
        }
        return new a(nVar);
    }

    @Override // d9.g
    public final int d() {
        return this.f27783c;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new b(this.f27783c);
    }

    @Override // d9.g
    public final gp.i g(m3 m3Var) {
        m3 content = m3Var;
        Intrinsics.checkNotNullParameter(content, "content");
        return new c(content, this.f27781a, this.f27782b);
    }
}
