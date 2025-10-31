package yo;

import androidx.recyclerview.widget.LinearLayoutManager;
import h1.v;
import ij.ne;
import ij.ww;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendStoreListSectionCell.kt */
/* loaded from: classes2.dex */
public final class d extends g {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f37629k = 0;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f37630i;

    /* renamed from: j, reason: collision with root package name */
    public ww f37631j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull pm.b viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f37630i = new gp.e<>();
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof d;
    }

    @Override // hp.a
    public final void w(ne neVar, int i10) {
        ne viewBinding = neVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        super.y(viewBinding);
        v vVar = viewBinding.C.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewRecommendStoreListGroupBinding");
        ww wwVar = (ww) vVar;
        this.f37631j = wwVar;
        viewBinding.f15082e.getContext();
        wwVar.C.setLayoutManager(new LinearLayoutManager(1));
        ww wwVar2 = this.f37631j;
        if (wwVar2 != null) {
            wwVar2.C.setAdapter(this.f37630i);
        } else {
            Intrinsics.k("contentBinding");
            throw null;
        }
    }
}
