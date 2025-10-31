package pn;

import com.uniqlo.sg.catalogue.R;
import gp.i;
import ij.a2;
import kotlin.jvm.internal.Intrinsics;
import ok.d;
import ok.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteActionMenuItem.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<a2> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final j f27746d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final d f27747e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull j item, @NotNull d viewModel) {
        super(item.hashCode());
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f27746d = item;
        this.f27747e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_favorite_action_menu;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f27746d, bVar.f27746d) && Intrinsics.a(this.f27747e, bVar.f27747e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27747e.hashCode() + (this.f27746d.hashCode() * 31);
    }

    @Override // gp.i
    public final boolean r(@NotNull i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof b) {
            if (Intrinsics.a(this.f27746d, ((b) other).f27746d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof b) && Intrinsics.a(this.f27746d.f25886f, ((b) other).f27746d.f25886f)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String toString() {
        return "FavoriteActionMenuItem(item=" + this.f27746d + ", viewModel=" + this.f27747e + ")";
    }

    @Override // hp.a
    public final void w(a2 a2Var, int i10) {
        a2 viewBinding = a2Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0();
        viewBinding.o0(this.f27746d);
        viewBinding.p0(this.f27747e);
        viewBinding.H();
    }
}
