package fo;

import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import ij.ja;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class y extends hp.a<ja> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14397d;

    public y(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14397d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_basket;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof y;
    }

    @Override // hp.a
    public final void w(ja jaVar, int i10) {
        ja viewBinding = jaVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14397d);
        Context context = viewBinding.f15082e.getContext();
        gp.e eVar = new gp.e();
        String string = context.getString(R.string.text_flower_not_return_message_01);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        eVar.D(new d(string, null, null, false, this.f14397d, 22));
        String string2 = context.getString(R.string.text_app_flower_delivery_area_message_01);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        eVar.D(new d(string2, null, null, true, this.f14397d, 6));
        String string3 = context.getString(R.string.text_flower_shipping_fee_message_01);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        eVar.D(new d(string3, null, null, false, this.f14397d, 22));
        viewBinding.E.setAdapter(eVar);
    }
}
