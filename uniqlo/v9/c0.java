package v9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class c0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f33201a;

    public c0(d0 d0Var) {
        this.f33201a = d0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        x9.a it = (x9.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a("accountDataManager DeviceId : " + it.f35210a, new Object[0]);
        d0 d0Var = this.f33201a;
        if (d0Var.f33205p.b(it.f35210a)) {
            d0Var.B();
            d0Var.s(new y9.b(Integer.valueOf(R.string.text_app_error_occuerred), 13));
            d0Var.L.s(false);
        } else {
            d0Var.P.c(Boolean.TRUE);
            dr.o k10 = new ir.i(new ir.h(new ir.d(new ir.h(new ir.d(new ir.h(new ir.d(new ir.c(d0Var.f33205p.j(), new l7.b(d0Var, 7)), p.f33248a), new q(d0Var)), r.f33250a), new s(d0Var)), t.f33252a), new u(d0Var)), new v(d0Var)).o(sr.a.f31337c).k(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
            or.a.a(or.c.f(k10, new w(d0Var), new o(d0Var)), d0Var.f14664d);
        }
    }
}
