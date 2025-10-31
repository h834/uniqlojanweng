package mo;

import com.uniqlo.sg.catalogue.R;
import ek.q1;
import ij.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BodyData.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<o0> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final q1 f23358d;

    public c(@NotNull q1 bodyData) {
        Intrinsics.checkNotNullParameter(bodyData, "bodyData");
        this.f23358d = bodyData;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_body_layout_data;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof c)) {
            if (Intrinsics.a(this.f23358d, ((c) other).f23358d)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(o0 o0Var, int i10) {
        o0 viewBinding = o0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f23358d);
    }
}
