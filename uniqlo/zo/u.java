package zo;

import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.uniqlo.sg.catalogue.R;
import ij.mg;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterSectionCell.kt */
/* loaded from: classes2.dex */
public abstract class u extends hp.a<mg> {
    public static final /* synthetic */ int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.o f39213d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final pm.s f39214e;

    /* renamed from: f, reason: collision with root package name */
    public final int f39215f;

    /* renamed from: g, reason: collision with root package name */
    public mg f39216g;

    public u(@NotNull pm.o viewModel, @NotNull pm.s filterViewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f39213d = viewModel;
        this.f39214e = filterViewModel;
        this.f39215f = R.layout.view_store_list_filter_group;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_list_filter_group;
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<mg> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<mg> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }

    public final void y(boolean z10) {
        int dimensionPixelOffset;
        int dimensionPixelOffset2;
        CardView cardView = z().C;
        if (z10) {
            dimensionPixelOffset = cardView.getResources().getDimensionPixelOffset(R.dimen.s_spacing);
        } else {
            dimensionPixelOffset = cardView.getResources().getDimensionPixelOffset(R.dimen.m_spacing);
        }
        Intrinsics.c(cardView);
        ViewGroup.MarginLayoutParams c10 = s0.c(cardView);
        if (c10 != null) {
            dimensionPixelOffset2 = c10.bottomMargin;
        } else {
            dimensionPixelOffset2 = cardView.getResources().getDimensionPixelOffset(R.dimen.m_spacing);
        }
        ViewGroup.MarginLayoutParams c11 = s0.c(cardView);
        if (c11 != null) {
            c11.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, dimensionPixelOffset2);
        }
    }

    @NotNull
    public final mg z() {
        mg mgVar = this.f39216g;
        if (mgVar != null) {
            return mgVar;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
