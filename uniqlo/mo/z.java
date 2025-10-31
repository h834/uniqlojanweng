package mo;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import ek.b1;
import ij.gt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: MediaWithProductsItemHeader.kt */
/* loaded from: classes2.dex */
public final class z extends ip.a<gt> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final b1 f23467d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23468e;

    public z(@NotNull b1 data, @NotNull zl.c productListViewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        this.f23467d = data;
        this.f23468e = productListViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.plp_media_with_products_item_header;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof z)) {
            if (Intrinsics.a(this.f23467d, ((z) other).f23467d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ip.a
    public final void w(gt gtVar, int i10) {
        gt viewBinding = gtVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f23467d);
        viewBinding.o0(this.f23468e);
    }

    @Override // ip.a
    public final gt x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = gt.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        gt gtVar = (gt) h1.v.s(R.layout.plp_media_with_products_item_header, view, null);
        Intrinsics.checkNotNullExpressionValue(gtVar, "bind(...)");
        return gtVar;
    }
}
