package vn;

import com.uniqlo.sg.catalogue.R;
import gl.j;
import ij.o6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberIconItem.kt */
/* loaded from: classes2.dex */
public final class h extends hp.a<o6> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final gl.c f33597d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final j f33598e;

    public h(@NotNull gl.c memberMenu, @NotNull j viewModel) {
        Intrinsics.checkNotNullParameter(memberMenu, "memberMenu");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f33597d = memberMenu;
        this.f33598e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_member_icon_item;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof h) && ((h) other).f33597d == this.f33597d) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(o6 o6Var, int i10) {
        o6 viewBinding = o6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f33597d);
        viewBinding.o0(this.f33598e);
        viewBinding.H();
    }
}
