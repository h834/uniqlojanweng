package mo;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import ij.lt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.v;
import zl.m1;

/* compiled from: ProductListingER.kt */
/* loaded from: classes2.dex */
public final class g0 extends hp.a<lt> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final m1 f23381d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Resources f23382e;

    /* renamed from: f, reason: collision with root package name */
    public List<zl.g0> f23383f;

    /* renamed from: g, reason: collision with root package name */
    public final String f23384g;
    public PagingAdapter<? super zl.g0> h;

    /* renamed from: i, reason: collision with root package name */
    public lt f23385i;

    public g0(@NotNull zl.c productListViewModel, @NotNull Resources resources, List list, String str) {
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f23381d = productListViewModel;
        this.f23382e = resources;
        this.f23383f = list;
        this.f23384g = str;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.product_listing;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof g0) && Intrinsics.a(this.f23383f, ((g0) other).f23383f)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(lt ltVar, int i10) {
        PagingAdapter<? super zl.g0> pagingAdapter;
        lt viewBinding = ltVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f23385i = viewBinding;
        v.a aVar = w7.v.Companion;
        m1 m1Var = this.f23381d;
        String E = m1Var.E();
        aVar.getClass();
        PagingAdapter<? super zl.g0> pagingAdapter2 = new PagingAdapter<>(new ko.f(m1Var, this.f23382e, v.a.a(E)), false, 20);
        this.h = pagingAdapter2;
        RecyclerView productRecyclerView = viewBinding.C;
        Intrinsics.checkNotNullExpressionValue(productRecyclerView, "productRecyclerView");
        pagingAdapter2.P(productRecyclerView);
        RecyclerView.n layoutManager = viewBinding.C.getLayoutManager();
        Intrinsics.d(layoutManager, "null cannot be cast to non-null type com.fastretailing.design.paging.PagingAdapter.ScrollControlLayoutManager");
        ((PagingAdapter.ScrollControlLayoutManager) layoutManager).U = false;
        List<zl.g0> list = this.f23383f;
        this.f23383f = list;
        if (list != null && (pagingAdapter = this.h) != null) {
            pagingAdapter.S(list, true);
        }
    }
}
