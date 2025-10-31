package po;

import com.uniqlo.sg.catalogue.R;
import em.e;
import ij.f6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestionItem.kt */
/* loaded from: classes2.dex */
public final class d extends hp.a<f6> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final dm.q f27765d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final e.d f27766e;

    public d(@NotNull dm.q viewModel, @NotNull e.d keywordSuggestion) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(keywordSuggestion, "keywordSuggestion");
        this.f27765d = viewModel;
        this.f27766e = keywordSuggestion;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_keyword_suggestion;
    }

    @Override // hp.a
    public final void w(f6 f6Var, int i10) {
        f6 viewBinding = f6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f27766e);
        viewBinding.o0(this.f27765d);
        viewBinding.H();
    }
}
