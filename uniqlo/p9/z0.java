package p9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: DPayItems.kt */
/* loaded from: classes.dex */
public final class z0 extends a1<i9.m0> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final n9.g f27362d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final t f27363e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f27364f;

    public z0(@NotNull n9.g dPay, @NotNull t viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(dPay, "dPay");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f27362d = dPay;
        this.f27363e = viewModel;
        this.f27364f = z10;
    }

    @Override // p9.a1
    public final void A(boolean z10) {
        this.f27362d.f24301c = z10;
        this.f27364f = !z10;
        gp.f fVar = this.f14967a;
        if (fVar != null) {
            fVar.l(0, this);
        }
    }

    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_cell_dpay_list;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.getClass() == z0.class) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(h1.v vVar, int i10) {
        i9.m0 binding = (i9.m0) vVar;
        Intrinsics.checkNotNullParameter(binding, "binding");
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder l10 = a2.p.l("DPayContentItem ", i10, " : ");
        n9.g gVar = this.f27362d;
        l10.append(gVar);
        c0488a.a(l10.toString(), new Object[0]);
        binding.n0(gVar);
        binding.p0(this.f27363e);
        binding.o0(this.f27364f);
        binding.H();
    }

    @Override // p9.a1
    @NotNull
    public final n9.a y() {
        return this.f27362d;
    }

    @Override // p9.a1
    @NotNull
    public final String z() {
        String str = this.f27362d.f24303e;
        if (str == null) {
            return "";
        }
        return str;
    }
}
