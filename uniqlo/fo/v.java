package fo;

import com.uniqlo.sg.catalogue.R;
import ij.da;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class v extends hp.a<da> implements gp.c {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f14357i = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f14358d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14359e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f14360f;

    /* renamed from: g, reason: collision with root package name */
    public gp.b f14361g;

    @NotNull
    public final h1.n h;

    public v(@NotNull wl.i1 viewModel, @NotNull String title, @NotNull String accordionType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(accordionType, "accordionType");
        this.f14358d = title;
        this.f14359e = viewModel;
        this.f14360f = accordionType;
        this.h = new h1.n(false);
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_about_title;
    }

    @Override // gp.c
    public final void j(@NotNull gp.b expandableGroup) {
        Intrinsics.checkNotNullParameter(expandableGroup, "expandableGroup");
        this.f14361g = expandableGroup;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof v) && Intrinsics.a(((v) other).f14358d, this.f14358d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof v;
    }

    @Override // hp.a
    public final void w(da daVar, int i10) {
        da viewBinding = daVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        h1.n nVar = this.h;
        gp.b bVar = this.f14361g;
        Intrinsics.c(bVar);
        lj.g.c(nVar, bVar.f14952b);
        viewBinding.p0(this.f14359e);
        viewBinding.o0(this.f14358d);
        viewBinding.n0(nVar);
        viewBinding.f15082e.setOnClickListener(new f4.d(this, 9));
        viewBinding.H();
    }
}
