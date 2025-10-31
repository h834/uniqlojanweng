package po;

import com.uniqlo.sg.catalogue.R;
import em.e;
import ij.rd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSuggestionItem.kt */
/* loaded from: classes2.dex */
public final class h extends hp.a<rd> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final dm.q f27779d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final e.c f27780e;

    public h(@NotNull dm.q viewModel, @NotNull e.c keywordSuggestion) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(keywordSuggestion, "keywordSuggestion");
        this.f27779d = viewModel;
        this.f27780e = keywordSuggestion;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_suggestion;
    }

    @Override // hp.a
    public final void w(rd rdVar, int i10) {
        rd viewBinding = rdVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f27780e);
        viewBinding.o0(this.f27779d);
        viewBinding.H();
    }
}
