package u9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankSelectionViewModel.kt */
/* loaded from: classes.dex */
public final class u0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f32450a;

    public u0(x0 x0Var) {
        this.f32450a = x0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a(androidx.activity.b.e("bankSelection fetchBanks error = ", it), new Object[0]);
        Exception exception = (Exception) it;
        x0 x0Var = this.f32450a;
        x0Var.getClass();
        Integer w10 = g9.b.w(exception);
        Intrinsics.checkNotNullParameter(exception, "exception");
        x0Var.s(new y9.b(true, w10, Integer.valueOf(R.string.text_try_again), new t0(x0Var)));
    }
}
