package mo;

import android.content.Context;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import ek.x0;
import ij.et;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: MediaEnhancementUI.kt */
/* loaded from: classes2.dex */
public final class y extends ip.a<et> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23464d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final x0 f23465e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final m1 f23466f;

    public y(@NotNull Context context, @NotNull OkHttpClient videoOkHttpClient, @NotNull x0 enhancementLayoutData, @NotNull zl.c productListViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(enhancementLayoutData, "enhancementLayoutData");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        this.f23464d = videoOkHttpClient;
        this.f23465e = enhancementLayoutData;
        this.f23466f = productListViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.plp_media_enhancement_er;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return equals(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof y)) {
            if (Intrinsics.a(this.f23465e, ((y) other).f23465e)) {
                return true;
            }
        }
        return false;
    }

    @Override // ip.a
    public final void w(et etVar, int i10) {
        et viewBinding = etVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        x0 x0Var = this.f23465e;
        viewBinding.p0(x0Var);
        m1 m1Var = this.f23466f;
        Intrinsics.d(m1Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.CategoryProductListViewModel");
        viewBinding.n0();
        viewBinding.E.q(x0Var.f13274d, this.f23464d);
    }

    @Override // ip.a
    public final et x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = et.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        et etVar = (et) h1.v.s(R.layout.plp_media_enhancement_er, view, null);
        Intrinsics.checkNotNullExpressionValue(etVar, "bind(...)");
        return etVar;
    }
}
