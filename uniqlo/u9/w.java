package u9;

import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class w<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32454a;

    public w(i0 i0Var) {
        this.f32454a = i0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String str;
        String str2;
        k9.a0 it = (k9.a0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder sb2 = new StringBuilder("Registration code = ");
        k9.b0 a10 = it.a();
        if (a10 != null) {
            str = a10.b();
        } else {
            str = null;
        }
        sb2.append(str);
        c0488a.a(sb2.toString(), new Object[0]);
        k9.b0 a11 = it.a();
        if (a11 == null || (str2 = a11.b()) == null) {
            str2 = "";
        }
        i0 i0Var = this.f32454a;
        i0Var.N = str2;
        return h9.q.n(i0Var.f32404p, false, 3);
    }
}
