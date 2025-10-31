package v9;

import h9.m0;
import jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditDelegate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class u<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f33253a;

    public u(d0 d0Var) {
        this.f33253a = d0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String token = (String) obj;
        Intrinsics.checkNotNullParameter(token, "it");
        d0 d0Var = this.f33253a;
        h9.q qVar = d0Var.f33205p;
        String str = d0Var.f33208s.f15070b;
        Intrinsics.c(str);
        String number = str;
        String str2 = d0Var.u.f15070b;
        Intrinsics.c(str2);
        String expirationDate = str2;
        String str3 = d0Var.f33210v.f15070b;
        Intrinsics.c(str3);
        String cvv = str3;
        String str4 = d0Var.f33211w.f15070b;
        Intrinsics.c(str4);
        String name = str4;
        CSPAccountCreditDelegate delegate = d0Var.W;
        Intrinsics.c(delegate);
        qVar.getClass();
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        Intrinsics.checkNotNullParameter(cvv, "cvv");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        g9.g gVar = qVar.f15699j;
        if (gVar != null) {
            ir.h hVar = new ir.h(gVar.b(token), new m0(qVar, number, expirationDate, cvv, name, delegate));
            Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
            return hVar;
        }
        Intrinsics.k("cspHelper");
        throw null;
    }
}
