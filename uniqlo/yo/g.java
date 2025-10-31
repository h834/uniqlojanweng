package yo;

import an.o1;
import android.view.View;
import android.view.ViewStub;
import com.uniqlo.sg.catalogue.R;
import h1.x;
import ij.ne;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;
import qo.i0;

/* compiled from: RecommendStoreListSectionCell.kt */
/* loaded from: classes2.dex */
public abstract class g extends hp.a<ne> {
    public static final /* synthetic */ int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.b f37636d;

    /* renamed from: e, reason: collision with root package name */
    public final int f37637e;

    /* renamed from: f, reason: collision with root package name */
    public ne f37638f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f37639g;

    public g(@NotNull pm.b viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f37636d = viewModel;
        this.f37637e = R.layout.view_recommend_store_list_group;
        this.f37639g = true;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_recommend_store_header;
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<ne> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<ne> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }

    public void y(@NotNull ne viewBinding) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f37638f = viewBinding;
        if (viewBinding != null) {
            x content = viewBinding.C;
            Intrinsics.checkNotNullExpressionValue(content, "content");
            Intrinsics.checkNotNullParameter(content, "<this>");
            ViewStub viewStub = content.f15100a;
            if (viewStub != null) {
                viewStub.setLayoutResource(this.f37637e);
                viewStub.inflate();
            }
            viewBinding.n0(Boolean.valueOf(this.f37639g));
            viewBinding.E.setOnClickListener(new ao.f(2, viewBinding, this));
            ExpandableLayout expandableLayout = viewBinding.D;
            expandableLayout.post(new i0(expandableLayout, 1));
            if (this.f37639g) {
                expandableLayout.post(new e(expandableLayout, 0));
            }
            viewBinding.n0(Boolean.valueOf(this.f37639g));
        }
        this.f37636d.f27598d.c(o1.f1589a);
    }
}
