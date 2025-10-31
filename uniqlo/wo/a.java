package wo;

import android.widget.ImageView;
import com.uniqlo.sg.catalogue.R;
import f4.o;
import ij.jf;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;
import lj.z;
import org.jetbrains.annotations.NotNull;
import pm.l;
import xl.d0;

/* compiled from: ChangeColorCell.kt */
/* loaded from: classes2.dex */
public final class a extends hp.a<jf> {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f34839g = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f34840d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final d0 f34841e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final l f34842f;

    public a(@NotNull String imageUrl, @NotNull d0 color, @NotNull l changeSkuViewModel) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(changeSkuViewModel, "changeSkuViewModel");
        this.f34840d = imageUrl;
        this.f34841e = color;
        this.f34842f = changeSkuViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_change_sku_color;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof a) {
            if (Intrinsics.a(this.f34841e, ((a) other).f34841e)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof a) && Intrinsics.a(this.f34841e.f35844a, ((a) other).f34841e.f35844a)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(jf jfVar, int i10) {
        jf viewBinding = jfVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ImageView productColorImage = viewBinding.D;
        Intrinsics.checkNotNullExpressionValue(productColorImage, "productColorImage");
        z.d(productColorImage, this.f34840d, null, m0.CHANGE_SKU_CHIP, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 4058);
        viewBinding.n0(this.f34841e);
        viewBinding.o0(this.f34842f);
        viewBinding.f15082e.setOnClickListener(new o(this, 14));
        viewBinding.H();
    }
}
