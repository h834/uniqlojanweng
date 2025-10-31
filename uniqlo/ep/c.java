package ep;

import com.uniqlo.sg.catalogue.R;
import ij.h6;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmptyItem.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<h6> {

    /* renamed from: d, reason: collision with root package name */
    public final int f13346d = R.string.text_no_product_search_result;

    @Override // gp.i
    public final int e() {
        return R.layout.cell_list_empty;
    }

    @Override // hp.a
    public final void w(h6 h6Var, int i10) {
        h6 viewBinding = h6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f13346d);
    }
}
