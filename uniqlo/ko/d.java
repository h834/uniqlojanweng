package ko;

import an.h2;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.ku;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ProductListBannerAdapter.kt */
/* loaded from: classes2.dex */
public final class d extends RecyclerView.f<a> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final m1 f21512d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<zl.a> f21513e;

    /* compiled from: ProductListBannerAdapter.kt */
    /* loaded from: classes2.dex */
    public final class a extends RecyclerView.d0 {

        @NotNull
        public final ku u;

        /* renamed from: v, reason: collision with root package name */
        public final /* synthetic */ d f21514v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull d dVar, ku binding) {
            super(binding.f15082e);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.f21514v = dVar;
            this.u = binding;
        }
    }

    public d(@NotNull m1 productListViewModel, @NotNull List<zl.a> items) {
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(items, "items");
        this.f21512d = productListViewModel;
        this.f21513e = items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return this.f21513e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long n(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(a aVar, int i10) {
        String str;
        a holder = aVar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<zl.a> list = this.f21513e;
        if (!list.isEmpty()) {
            zl.a item = list.get(i10);
            Intrinsics.checkNotNullParameter(item, "item");
            d dVar = holder.f21514v;
            m1 m1Var = dVar.f21512d;
            ku kuVar = holder.u;
            kuVar.p0(m1Var);
            kuVar.o0(item);
            List<zl.a> list2 = dVar.f21513e;
            kuVar.n0(Integer.valueOf(list2.size()));
            ImageView bannerImageview = kuVar.C;
            Intrinsics.checkNotNullExpressionValue(bannerImageview, "bannerImageview");
            lj.z.d(bannerImageview, item.f38518a, null, null, Integer.valueOf(R.drawable.placeholder_white_rectangle), Integer.valueOf(R.drawable.ic_noimage_gray), false, false, false, new c(kuVar), 1998);
            FrameLayout indicatorLayout = kuVar.D;
            Intrinsics.checkNotNullExpressionValue(indicatorLayout, "indicatorLayout");
            if (list2.size() > 1) {
                str = "h,3:0.2";
            } else {
                str = "h,3:1";
            }
            h2.a(indicatorLayout, str);
            kuVar.H();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.d0 u(RecyclerView parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        int i11 = ku.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ku kuVar = (ku) h1.v.Y(from, R.layout.view_category_banner, parent, false, null);
        Intrinsics.checkNotNullExpressionValue(kuVar, "inflate(...)");
        return new a(this, kuVar);
    }
}
