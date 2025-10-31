package jk;

import androidx.lifecycle.p0;
import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponBarcodeViewModel.kt */
/* loaded from: classes2.dex */
public final class a extends p0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f20332d = androidx.activity.b.l("create(...)");

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final h1.q f20333e = new h1.q(R.string.text_brighten_display);

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final h1.n f20334f = new h1.n(false);

    public final void s() {
        h1.n nVar = this.f20334f;
        this.f20332d.c(Boolean.valueOf(nVar.f15069b));
        boolean z10 = nVar.f15069b;
        h1.q qVar = this.f20333e;
        if (z10) {
            qVar.s(R.string.text_brighten_display);
            nVar.s(false);
        } else {
            qVar.s(R.string.text_brighten);
            nVar.s(true);
        }
    }
}
