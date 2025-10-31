package mo;

import com.uniqlo.sg.catalogue.R;
import ek.r1;
import ij.j6;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImagePlusTextHorizontalExtraSmall.kt */
/* loaded from: classes2.dex */
public final class l extends hp.a<j6> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23408d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23409e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23410f;

    public l(@NotNull ek.o model, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f23408d = model;
        this.f23409e = true;
        this.f23410f = videoOkHttpClient;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_list_image_text_bottom_sheet;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    @Override // hp.a
    public final void w(j6 j6Var, int i10) {
        j6 viewBinding = j6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.o oVar = this.f23408d;
        Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.ImagePlusTextLayoutData");
        ek.j0 j0Var = (ek.j0) oVar;
        viewBinding.n0(j0Var);
        viewBinding.o0(this.f23409e);
        ek.o oVar2 = j0Var.f13109i;
        if (oVar2 instanceof r1) {
            ((r1) oVar2).f13202q.f12155c = false;
        }
        viewBinding.D.q(oVar2, this.f23410f);
    }
}
