package fo;

import android.widget.ImageView;
import com.uniqlo.sg.catalogue.R;
import ij.t9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class k0 extends hp.a<t9> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14114d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f14115e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f14116f;

    public k0(@NotNull wl.i1 productViewModel, @NotNull String imageURL, @NotNull String description) {
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f14114d = productViewModel;
        this.f14115e = imageURL;
        this.f14116f = description;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_feature_item;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof k0;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof v;
    }

    @Override // hp.a
    public final void w(t9 t9Var, int i10) {
        t9 viewBinding = t9Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ImageView image = viewBinding.D;
        Intrinsics.checkNotNullExpressionValue(image, "image");
        lj.z.d(image, this.f14115e, null, null, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 4062);
        viewBinding.o0(this.f14116f);
        viewBinding.p0(this.f14114d);
        viewBinding.n0(Integer.valueOf(i10));
        viewBinding.H();
    }
}
