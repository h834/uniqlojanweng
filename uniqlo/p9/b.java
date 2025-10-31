package p9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardItems.kt */
/* loaded from: classes.dex */
public final class b extends a1<i9.a0> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final n9.f f27211d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final t f27212e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f27213f;

    public b(@NotNull n9.f card, @NotNull t viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f27211d = card;
        this.f27212e = viewModel;
        this.f27213f = z10;
    }

    @Override // p9.a1
    public final void A(boolean z10) {
        n9.f fVar = this.f27211d;
        if (z10) {
            fVar.f24301c = true;
            this.f27213f = false;
        } else {
            fVar.f24301c = false;
            this.f27213f = true;
        }
        gp.f fVar2 = this.f14967a;
        if (fVar2 != null) {
            fVar2.l(0, this);
        }
    }

    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_cell_card_list;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof b) {
            b bVar = (b) other;
            String str = bVar.f27211d.f24305i;
            n9.f fVar = this.f27211d;
            if (Intrinsics.a(str, fVar.f24305i)) {
                n9.f fVar2 = bVar.f27211d;
                if (Intrinsics.a(fVar2.f24326s, fVar.f24326s) && Intrinsics.a(fVar2.f24304f.getDisplayName(), fVar.f24304f.getDisplayName())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(h1.v vVar, int i10) {
        i9.a0 binding = (i9.a0) vVar;
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.n0(this.f27211d);
        binding.p0(this.f27212e);
        binding.o0(this.f27213f);
    }

    @Override // p9.a1
    @NotNull
    public final n9.a y() {
        return this.f27211d;
    }

    @Override // p9.a1
    @NotNull
    public final String z() {
        String str = this.f27211d.f24303e;
        if (str == null) {
            return "";
        }
        return str;
    }
}
