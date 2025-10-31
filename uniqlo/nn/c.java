package nn;

import android.widget.ImageView;
import com.uniqlo.sg.catalogue.R;
import ij.i1;
import jk.w;
import kk.a;
import kotlin.jvm.internal.Intrinsics;
import lj.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponContentItem.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<i1> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a.b f24541d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final w f24542e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.constraintlayout.widget.c f24543f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final androidx.constraintlayout.widget.c f24544g;

    public c(@NotNull a.b item, @NotNull w viewModel, @NotNull androidx.constraintlayout.widget.c constraintSetDetail, @NotNull androidx.constraintlayout.widget.c constraintSetNoDetail) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(constraintSetDetail, "constraintSetDetail");
        Intrinsics.checkNotNullParameter(constraintSetNoDetail, "constraintSetNoDetail");
        this.f24541d = item;
        this.f24542e = viewModel;
        this.f24543f = constraintSetDetail;
        this.f24544g = constraintSetNoDetail;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_coupon;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof c) && Intrinsics.a(((c) other).f24541d, this.f24541d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof c) && Intrinsics.a(((c) other).f24541d.f21419b, this.f24541d.f21419b)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(i1 i1Var, int i10) {
        int i11;
        i1 viewBinding = i1Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        a.b bVar = this.f24541d;
        boolean z10 = bVar.f21428l;
        w wVar = this.f24542e;
        if (z10) {
            if (!(!bVar.f21425i.contains(a.EnumC0273a.STORE)) && !lj.g.b(wVar.D)) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            androidx.constraintlayout.widget.c cVar = this.f24543f;
            cVar.g(R.id.coupon_use).f2878b.f2941a = i11;
            cVar.a(viewBinding.G);
        } else {
            this.f24544g.a(viewBinding.G);
        }
        viewBinding.n0(bVar);
        viewBinding.o0(wVar);
        ImageView couponImage = viewBinding.K;
        Intrinsics.checkNotNullExpressionValue(couponImage, "couponImage");
        z.d(couponImage, bVar.h, null, null, Integer.valueOf(R.drawable.coupon_placeholder), Integer.valueOf(R.drawable.coupon_placeholder), false, false, false, null, 4046);
    }
}
