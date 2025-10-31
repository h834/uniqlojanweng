package mo;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import ek.q1;
import ij.yt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextERView.kt */
/* loaded from: classes2.dex */
public final class i0 extends ip.a<yt> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final q1 f23392d;

    public i0(@NotNull q1 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f23392d = data;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.text_er;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof i0)) {
            if (Intrinsics.a(this.f23392d, ((i0) other).f23392d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ip.a
    public final void w(yt ytVar, int i10) {
        yt viewBinding = ytVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f23392d);
    }

    @Override // ip.a
    public final yt x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = yt.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        yt ytVar = (yt) h1.v.s(R.layout.text_er, view, null);
        Intrinsics.checkNotNullExpressionValue(ytVar, "bind(...)");
        return ytVar;
    }
}
