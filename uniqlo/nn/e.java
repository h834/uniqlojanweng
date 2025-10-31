package nn;

import android.view.View;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.u1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import v0.x;

/* compiled from: CouponHeaderItem.kt */
/* loaded from: classes2.dex */
public final class e extends hp.a<u1> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f24546d;

    /* renamed from: e, reason: collision with root package name */
    public final int f24547e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f24548f;

    public e(@NotNull String title, int i10, @NotNull String description) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f24546d = title;
        this.f24547e = i10;
        this.f24548f = description;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_coupon_section_header;
    }

    @Override // gp.i
    public final long p() {
        return this.f24546d.hashCode();
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof e) {
            e eVar = (e) other;
            if (Intrinsics.a(this.f24546d, eVar.f24546d) && this.f24547e == eVar.f24547e) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof e) {
            if (Intrinsics.a(this.f24546d, ((e) other).f24546d)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(u1 u1Var, int i10) {
        boolean z10;
        u1 viewBinding = u1Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        View view = viewBinding.f15082e;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        Intrinsics.checkNotNullExpressionValue(x.a(view, new d(view, viewBinding)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
        viewBinding.p0(this.f24546d);
        viewBinding.n0(Integer.valueOf(this.f24547e));
        String str = this.f24548f;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        TextView couponDescription = viewBinding.C;
        if (z10) {
            Intrinsics.checkNotNullExpressionValue(couponDescription, "couponDescription");
            s0.f(couponDescription, true);
            viewBinding.o0(str);
        } else {
            Intrinsics.checkNotNullExpressionValue(couponDescription, "couponDescription");
            s0.f(couponDescription, false);
        }
    }
}
