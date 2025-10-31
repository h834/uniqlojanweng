package po;

import com.uniqlo.sg.catalogue.R;
import ij.n8;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoSearchSuggestionItem.kt */
/* loaded from: classes2.dex */
public final class e extends hp.a<n8> {
    @Override // gp.i
    public final int e() {
        return R.layout.cell_no_search_suggstion;
    }

    @Override // hp.a
    public final void w(n8 n8Var, int i10) {
        n8 viewBinding = n8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.f15082e.getContext().getString(R.string.text_search_no_suggestion);
    }
}
