package mo;

import com.uniqlo.sg.catalogue.R;
import ek.r1;
import ij.x5;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ImagePlusTextHorizontaLarge.kt */
/* loaded from: classes2.dex */
public final class k extends hp.a<x5> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23399d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23400e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final m1 f23401f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23402g;

    public k(@NotNull ek.o model, @NotNull m1 productListViewModel, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f23399d = model;
        this.f23400e = true;
        this.f23401f = productListViewModel;
        this.f23402g = videoOkHttpClient;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_image_plus_text_horizontal_bottom_sheet;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    @Override // hp.a
    public final void w(x5 x5Var, int i10) {
        x5 viewBinding = x5Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.o oVar = this.f23399d;
        Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.ImagePlusTextLayoutData");
        ek.j0 j0Var = (ek.j0) oVar;
        viewBinding.n0(j0Var);
        viewBinding.o0(this.f23400e);
        viewBinding.p0(this.f23401f);
        ek.o oVar2 = j0Var.f13109i;
        if (oVar2 instanceof r1) {
            ((r1) oVar2).f13202q.f12155c = false;
        }
        viewBinding.E.q(oVar2, this.f23402g);
    }
}
