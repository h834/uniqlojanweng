package mo;

import com.uniqlo.sg.catalogue.R;
import ek.r1;
import ij.f9;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImagePlusTextClassCategoryItem.kt */
/* loaded from: classes2.dex */
public final class i extends hp.a<f9> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23390d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23391e;

    public i(@NotNull ek.o data, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f23390d = data;
        this.f23391e = videoOkHttpClient;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_category_search;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof i) {
            if (Intrinsics.a(this.f23390d, ((i) other).f23390d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof i;
    }

    @Override // hp.a
    public final void w(f9 f9Var, int i10) {
        f9 viewBinding = f9Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.o oVar = this.f23390d;
        if (oVar instanceof ek.j0) {
            ek.j0 j0Var = (ek.j0) oVar;
            viewBinding.F.setText(j0Var.f13103a);
            viewBinding.o0(Boolean.FALSE);
            ek.o oVar2 = j0Var.f13109i;
            if (oVar2 instanceof r1) {
                ((r1) oVar2).f13202q.f12155c = false;
            }
            viewBinding.E.q(oVar2, this.f23391e);
        }
    }
}
