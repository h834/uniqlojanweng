package po;

import com.uniqlo.sg.catalogue.R;
import em.e;
import ij.s2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureSuggestionItem.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<s2> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final dm.q f27750d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final e.b f27751e;

    public b(@NotNull dm.q viewModel, @NotNull e.b keywordSuggestion) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(keywordSuggestion, "keywordSuggestion");
        this.f27750d = viewModel;
        this.f27751e = keywordSuggestion;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_feature_suggestion;
    }

    @Override // hp.a
    public final void w(s2 s2Var, int i10) {
        s2 viewBinding = s2Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f27751e);
        viewBinding.o0(this.f27750d);
        viewBinding.H();
    }
}
