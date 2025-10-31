package p9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: BankItems.kt */
/* loaded from: classes.dex */
public final class a extends a1<i9.q> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final n9.e f27207d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final t f27208e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f27209f;

    public a(@NotNull n9.e bank, @NotNull t viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f27207d = bank;
        this.f27208e = viewModel;
        this.f27209f = z10;
    }

    @Override // p9.a1
    public final void A(boolean z10) {
        n9.e eVar = this.f27207d;
        if (z10) {
            eVar.f24301c = true;
            this.f27209f = false;
        } else {
            eVar.f24301c = false;
            this.f27209f = true;
        }
        gp.f fVar = this.f14967a;
        if (fVar != null) {
            fVar.l(0, this);
        }
    }

    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_cell_bank_list;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof a) {
            a aVar = (a) other;
            String str = aVar.f27207d.f24305i;
            n9.e eVar = this.f27207d;
            if (Intrinsics.a(str, eVar.f24305i)) {
                n9.e eVar2 = aVar.f27207d;
                if (Intrinsics.a(eVar2.f24322r, eVar.f24322r) && Intrinsics.a(eVar2.f24304f.getDisplayName(), eVar.f24304f.getDisplayName())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(h1.v vVar, int i10) {
        i9.q binding = (i9.q) vVar;
        Intrinsics.checkNotNullParameter(binding, "binding");
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder l10 = a2.p.l("BankContentItem ", i10, " : ");
        n9.e eVar = this.f27207d;
        l10.append(eVar);
        c0488a.a(l10.toString(), new Object[0]);
        binding.n0(eVar);
        binding.p0(this.f27208e);
        binding.o0(this.f27209f);
        binding.H();
    }

    @Override // p9.a1
    @NotNull
    public final n9.a y() {
        return this.f27207d;
    }

    @Override // p9.a1
    @NotNull
    public final String z() {
        String str = this.f27207d.f24303e;
        if (str == null) {
            return "";
        }
        return str;
    }
}
