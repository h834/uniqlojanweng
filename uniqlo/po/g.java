package po;

import an.s1;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.fi;
import ij.ze;
import kotlin.jvm.internal.Intrinsics;
import lj.l0;
import org.jetbrains.annotations.NotNull;
import q8.a1;

/* compiled from: ProductSearchHistoryListHelper.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f27767a = new gp.e<>();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f27768b = new gp.e<>();

    /* renamed from: c, reason: collision with root package name */
    public gp.l f27769c;

    /* renamed from: d, reason: collision with root package name */
    public gp.l f27770d;

    /* renamed from: e, reason: collision with root package name */
    public gp.l f27771e;

    /* compiled from: ProductSearchHistoryListHelper.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<ze> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final em.g f27772d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final dm.q f27773e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f27774f;

        public a(@NotNull em.g query, @NotNull dm.q viewModel) {
            Intrinsics.checkNotNullParameter(query, "query");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f27772d = query;
            this.f27773e = viewModel;
            this.f27774f = false;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_search_history;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f27772d, ((a) other).f27772d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && this.f27772d.f13321a == ((a) other).f27772d.f13321a) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(ze zeVar, int i10) {
            ze viewBinding = zeVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f27772d);
            viewBinding.p0(this.f27773e);
            viewBinding.o0(Boolean.valueOf(this.f27774f));
            viewBinding.H();
        }
    }

    /* compiled from: ProductSearchHistoryListHelper.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<fi> {
        public static final /* synthetic */ int h = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final com.fastretailing.data.product.entity.local.d f27775d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final zl.n f27776e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final androidx.fragment.app.v f27777f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final dm.q f27778g;

        public b(@NotNull com.fastretailing.data.product.entity.local.d items, @NotNull zl.n keywordProductListViewModel, @NotNull androidx.fragment.app.v requireActivity, @NotNull dm.q searchContentsViewModel) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(keywordProductListViewModel, "keywordProductListViewModel");
            Intrinsics.checkNotNullParameter(requireActivity, "requireActivity");
            Intrinsics.checkNotNullParameter(searchContentsViewModel, "searchContentsViewModel");
            this.f27775d = items;
            this.f27776e = keywordProductListViewModel;
            this.f27777f = requireActivity;
            this.f27778g = searchContentsViewModel;
        }

        @NotNull
        public static String y(int i10, @NotNull String originalString) {
            Intrinsics.checkNotNullParameter(originalString, "originalString");
            if (originalString.length() > i10) {
                String substring = originalString.substring(0, i10);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                return substring + "...";
            }
            return originalString;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_trending_words;
        }

        @Override // hp.a
        public final void w(fi fiVar, int i10) {
            fi viewBinding = fiVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            a1 a1Var = ac.g.f451b;
            if (a1Var != null) {
                s1 a10 = l0.a(a1Var);
                s1 s1Var = s1.JP;
                String str = "";
                com.fastretailing.data.product.entity.local.d dVar = this.f27775d;
                if (a10 == s1Var) {
                    TextView textView = viewBinding.C;
                    String g4 = dVar.g();
                    if (g4 != null) {
                        str = g4;
                    }
                    textView.setText(y(15, str));
                } else {
                    TextView textView2 = viewBinding.C;
                    String g10 = dVar.g();
                    if (g10 != null) {
                        str = g10;
                    }
                    textView2.setText(y(25, str));
                }
                viewBinding.C.setOnClickListener(new f4.o(this, 12));
                viewBinding.H();
                return;
            }
            Intrinsics.k("regionPreferences");
            throw null;
        }
    }

    public final void a(@NotNull RecyclerView recyclerViewTrendingWords, @NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerViewTrendingWords, "recyclerViewTrendingWords");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        gp.e<gp.h> eVar = this.f27767a;
        recyclerView.setAdapter(eVar);
        recyclerView.getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getResources().getInteger(R.integer.coupon_list_column_num));
        recyclerView.setLayoutManager(gridLayoutManager);
        gridLayoutManager.S = eVar.f14959i;
        gp.e<gp.h> eVar2 = this.f27768b;
        recyclerViewTrendingWords.setAdapter(eVar2);
        recyclerViewTrendingWords.getContext();
        recyclerViewTrendingWords.setLayoutManager(new LinearLayoutManager(0));
        if (recyclerViewTrendingWords.getAdapter() != null) {
            RecyclerView.f adapter = recyclerViewTrendingWords.getAdapter();
            Intrinsics.c(adapter);
            adapter.f5552c = RecyclerView.f.a.PREVENT_WHEN_EMPTY;
            adapter.f5550a.g();
        }
        this.f27769c = new gp.l();
        this.f27771e = new gp.l();
        gp.l lVar = new gp.l();
        this.f27770d = lVar;
        gp.l[] lVarArr = new gp.l[2];
        gp.l lVar2 = this.f27769c;
        if (lVar2 != null) {
            lVarArr[0] = lVar2;
            lVarArr[1] = lVar;
            eVar.E(zr.p.e(lVarArr));
            gp.l lVar3 = this.f27771e;
            if (lVar3 != null) {
                eVar2.D(lVar3);
                return;
            } else {
                Intrinsics.k("trendingWordsSection");
                throw null;
            }
        }
        Intrinsics.k("historySection");
        throw null;
    }
}
