package kn;

import android.view.View;
import com.uniqlo.sg.catalogue.R;
import f4.g;
import ij.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yj.k;

/* compiled from: CartFooterItem.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<w0> {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f21486e = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final k f21487d;

    public c(@NotNull k viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f21487d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_cart_footer;
    }

    @Override // hp.a
    public final void w(w0 w0Var, int i10) {
        w0 viewBinding = w0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f21487d);
        viewBinding.C.setOnClickListener(new View.OnClickListener() { // from class: kn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vt.a.f33658a.a("on click applyCoupon", new Object[0]);
            }
        });
        viewBinding.E.setOnClickListener(new g(viewBinding, 10));
        viewBinding.H();
    }
}
