package v9;

import com.fastretailing.uqpay.exceptions.CspRegisterCardException;
import com.fastretailing.uqpay.exceptions.NetworkNotAvailableException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class w extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f33255a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d0 d0Var) {
        super(1);
        this.f33255a = d0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z10 = false;
        vt.a.f33658a.a("onErrorResumeNext message = " + it.getMessage(), new Object[0]);
        d0 d0Var = this.f33255a;
        d0Var.L.s(false);
        g9.h hVar = d0Var.f33207r;
        hVar.d("UqpayErrorAddpayment");
        if (it instanceof NetworkNotAvailableException) {
            d0Var.s(new y9.b(g9.b.w(it), 13));
        } else {
            boolean z11 = it instanceof CspRegisterCardException;
            tr.b<y9.g> bVar = d0Var.S;
            if (z11) {
                CspRegisterCardException cspRegisterCardException = (CspRegisterCardException) it;
                t9.a aVar = cspRegisterCardException.f8282a;
                aVar.getClass();
                if (zr.z.p(t9.a.f31565c, aVar.f31568a)) {
                    for (String str : cspRegisterCardException.a()) {
                        switch (str.hashCode()) {
                            case -816738431:
                                if (str.equals("expiryDate")) {
                                    d0Var.A.s(true);
                                    break;
                                } else {
                                    break;
                                }
                            case -803348967:
                                if (str.equals("accountNum")) {
                                    d0Var.f33214z.s(true);
                                    break;
                                } else {
                                    break;
                                }
                            case 98915:
                                if (str.equals("cvv")) {
                                    d0Var.B.s(true);
                                    break;
                                } else {
                                    break;
                                }
                            case 1073305799:
                                if (str.equals("accountLabel")) {
                                    d0Var.C.s(true);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                } else {
                    String str2 = aVar.f31568a;
                    if (Intrinsics.a(str2, "E110026")) {
                        d0Var.R.c(y9.g.f36739a);
                        y9.d failureType = y9.d.PAYMENT_REGISTRATION_BLOCKED;
                        h9.q qVar = d0Var.f33205p;
                        qVar.getClass();
                        Intrinsics.checkNotNullParameter(failureType, "failureType");
                        qVar.F.c(failureType);
                    } else {
                        if (!Intrinsics.a(str2, "E510006")) {
                            if (zr.z.p(t9.a.f31567e, str2) || zr.z.p(t9.a.f31564b, str2)) {
                                z10 = true;
                            }
                            if (!z10) {
                                bVar.c(y9.g.f36739a);
                            }
                        }
                        d0Var.U.c(it);
                    }
                }
                hVar.e(cspRegisterCardException.f8283b, new Exception(it));
            } else {
                bVar.c(y9.g.f36739a);
            }
        }
        d0Var.B();
        return Unit.f21786a;
    }
}
