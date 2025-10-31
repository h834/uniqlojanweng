package po;

import com.uniqlo.sg.catalogue.R;
import em.e;
import ij.g1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategorySuggestionItem.kt */
/* loaded from: classes2.dex */
public final class a extends hp.a<g1> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final dm.q f27748d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final e.a f27749e;

    public a(@NotNull dm.q viewModel, @NotNull e.a categorySuggestion) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(categorySuggestion, "categorySuggestion");
        this.f27748d = viewModel;
        this.f27749e = categorySuggestion;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_category_suggestion;
    }

    @Override // hp.a
    public final void w(g1 g1Var, int i10) {
        g1 viewBinding = g1Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f27749e);
        viewBinding.o0(this.f27748d);
        viewBinding.H();
    }
}
