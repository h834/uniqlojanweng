package qn;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import d9.g;
import gp.i;
import ij.m2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pk.k;
import pk.p;

/* compiled from: FavoriteSelectionPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class c implements g<pk.c> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f28609a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f28610b;

    /* renamed from: c, reason: collision with root package name */
    public final int f28611c;

    /* compiled from: FavoriteSelectionPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<m2> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final pk.c f28612d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final k f28613e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f28614f;

        public a(@NotNull pk.c item, @NotNull k viewModel, @NotNull Resources resources) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f28612d = item;
            this.f28613e = viewModel;
            this.f28614f = resources;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_favorite_selection;
        }

        public final boolean equals(Object obj) {
            a aVar;
            pk.c cVar;
            List<p> list = null;
            if (obj instanceof a) {
                aVar = (a) obj;
            } else {
                aVar = null;
            }
            if (aVar != null && (cVar = aVar.f28612d) != null) {
                list = cVar.f27551b;
            }
            return Intrinsics.a(list, this.f28612d.f27551b);
        }

        public final int hashCode() {
            return this.f28614f.hashCode() + ((this.f28613e.hashCode() + (this.f28612d.hashCode() * 31)) * 31);
        }

        @Override // hp.a
        public final void w(m2 m2Var, int i10) {
            boolean z10;
            m2 viewBinding = m2Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            pk.c cVar = this.f28612d;
            viewBinding.n0(cVar);
            k kVar = this.f28613e;
            viewBinding.o0(kVar);
            if (cVar.f27551b.size() <= 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            RecyclerView sizeList = viewBinding.E;
            Intrinsics.checkNotNullExpressionValue(sizeList, "sizeList");
            sizeList.h(new b(sizeList));
            PagingAdapter pagingAdapter = new PagingAdapter(new d(kVar, this.f28614f, cVar.f27550a, z10), false, 20);
            Intrinsics.checkNotNullExpressionValue(sizeList, "sizeList");
            pagingAdapter.P(sizeList);
            pagingAdapter.S(cVar.f27551b, true);
            viewBinding.H();
        }
    }

    public c(@NotNull k viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f28609a = viewModel;
        this.f28610b = resources;
        this.f28611c = resources.getInteger(R.integer.favorite_selection_column_num);
    }

    @Override // d9.g
    @NotNull
    public final i<?> a() {
        return new d9.b(R.layout.cell_empty, 1);
    }

    @Override // d9.g
    public final i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ep.i(this.f28609a);
    }

    @Override // d9.g
    public final int d() {
        return this.f28611c;
    }

    @Override // d9.g
    @NotNull
    public final i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final i<?> f() {
        return new d9.a(R.layout.cell_favorite_product_placeholder, this.f28611c);
    }

    @Override // d9.g
    public final i g(pk.c cVar) {
        pk.c content = cVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f28609a, this.f28610b);
    }
}
