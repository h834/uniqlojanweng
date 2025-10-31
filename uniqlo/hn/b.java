package hn;

import com.uniqlo.sg.catalogue.R;
import ij.e0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountMenuHelper.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<e0> {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16042d;

    public b(boolean z10) {
        this.f16042d = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_account_menu_section_header;
    }

    @Override // hp.a
    public final void w(e0 e0Var, int i10) {
        e0 viewBinding = e0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(Boolean.valueOf(this.f16042d));
        viewBinding.H();
    }
}
