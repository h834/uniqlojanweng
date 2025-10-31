package vn;

import com.uniqlo.sg.catalogue.R;
import gl.j;
import ij.q6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: MemberContentItem.kt */
/* loaded from: classes2.dex */
public final class a extends hp.a<q6> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final gl.c f33565d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final j f33566e;

    public a(@NotNull gl.c memberMenu, @NotNull j viewModel) {
        Intrinsics.checkNotNullParameter(memberMenu, "memberMenu");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f33565d = memberMenu;
        this.f33566e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_member_item;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof a) && ((a) other).f33565d == this.f33565d) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(q6 q6Var, int i10) {
        boolean z10;
        q6 viewBinding = q6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        j jVar = this.f33566e;
        Object A = z.A(jVar.U);
        gl.c cVar = this.f33565d;
        if (cVar == A) {
            z10 = true;
        } else {
            z10 = false;
        }
        viewBinding.o0(Boolean.valueOf(!z10));
        viewBinding.p0(Boolean.valueOf(z10));
        viewBinding.n0(cVar);
        viewBinding.q0(jVar);
        viewBinding.H();
    }
}
