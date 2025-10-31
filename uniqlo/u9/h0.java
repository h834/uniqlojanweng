package u9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class h0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32402a;

    public h0(i0 i0Var) {
        this.f32402a = i0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        x9.a it = (x9.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a("accountDataManager DeviceId : " + it.f35210a, new Object[0]);
        i0 i0Var = this.f32402a;
        if (i0Var.f32404p.b(it.f35210a)) {
            i0Var.C();
            i0Var.s(new y9.b(Integer.valueOf(R.string.text_app_error_occuerred), 13));
        } else {
            i0Var.I.c(Boolean.TRUE);
            dr.o k10 = new ir.i(new ir.h(new ir.d(new ir.h(new ir.d(new ir.h(new ir.d(i0Var.f32404p.j(), t.f32447a), new u(i0Var)), v.f32451a), new w(i0Var)), x.f32456a), new y(i0Var)), new z(i0Var)).o(sr.a.f31337c).k(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
            or.a.a(or.c.f(k10, new a0(i0Var), new b0(i0Var)), i0Var.f14664d);
        }
    }
}
