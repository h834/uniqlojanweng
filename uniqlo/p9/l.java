package p9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardItems.kt */
/* loaded from: classes.dex */
public final class l extends hp.a<i9.e0> {

    /* renamed from: d, reason: collision with root package name */
    public final int f27274d;

    public /* synthetic */ l() {
        this(R.dimen.lib_payment_m_spacing);
    }

    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_cell_card_list_item_margin;
    }

    @Override // hp.a
    public final void w(i9.e0 e0Var, int i10) {
        i9.e0 viewBinding = e0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.C.getLayoutParams().height = viewBinding.f15082e.getResources().getDimensionPixelOffset(this.f27274d);
    }

    public l(int i10) {
        this.f27274d = i10;
    }
}
