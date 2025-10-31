package fo;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.j8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class d2 extends hp.a<j8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14057d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f14058e;

    /* renamed from: f, reason: collision with root package name */
    public j8 f14059f;

    public d2(@NotNull wl.i1 viewModel, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f14057d = viewModel;
        this.f14058e = imageRatio;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_next_model_product_header_item;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof d2) && Intrinsics.a(((d2) other).f14057d.i0(), this.f14057d.i0())) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof d2;
    }

    @Override // hp.a
    public final void w(j8 j8Var, int i10) {
        j8 viewBinding = j8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14057d);
        gp.e eVar = new gp.e();
        RecyclerView recyclerView = viewBinding.C;
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        recyclerView.setAdapter(eVar);
        this.f14059f = viewBinding;
    }
}
