package v9;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class v<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f33254a;

    public v(d0 d0Var) {
        this.f33254a = d0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String str;
        k9.l it = (k9.l) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        d0 d0Var = this.f33254a;
        h9.q qVar = d0Var.f33205p;
        String str2 = it.f20701c;
        String str3 = d0Var.V;
        String str4 = it.f20699a;
        String str5 = d0Var.u.f15070b;
        if (str5 != null) {
            str = new Regex("/").replace(str5, "");
        } else {
            str = null;
        }
        k9.d dVar = new k9.d("CREDIT_CARD", str2, new k9.w(str3, str4, str, d0Var.f33211w.f15070b, Boolean.valueOf(Intrinsics.a(it.f20700b, "1"))), null, null, 16);
        vt.a.f33658a.a("ActivationData : " + dVar, new Object[0]);
        return qVar.a(dVar, true);
    }
}
