package v9;

import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class s<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f33251a;

    public s(d0 d0Var) {
        this.f33251a = d0Var;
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
            str = a10.c();
        } else {
            str = null;
        }
        sb2.append(str);
        c0488a.a(sb2.toString(), new Object[0]);
        k9.b0 a11 = it.a();
        if (a11 == null || (str2 = a11.c()) == null) {
            str2 = "";
        }
        d0 d0Var = this.f33251a;
        d0Var.V = str2;
        return h9.q.n(d0Var.f33205p, false, 3);
    }
}
