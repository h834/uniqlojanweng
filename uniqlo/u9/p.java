package u9;

import com.fastretailing.uqpay.exceptions.CspRegisterBankException;
import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class p extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32437a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(i0 i0Var) {
        super(1);
        this.f32437a = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        CspRegisterBankException cspRegisterBankException;
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.g(androidx.activity.b.e("BankInputForm fetchInputInformation error = ", it), new Object[0]);
        if (it instanceof CspRegisterBankException) {
            cspRegisterBankException = (CspRegisterBankException) it;
        } else {
            cspRegisterBankException = null;
        }
        i0 i0Var = this.f32437a;
        if (cspRegisterBankException != null) {
            i0Var.f32405q.e(cspRegisterBankException.f8281b, new Exception(cspRegisterBankException));
        }
        Exception exception = (Exception) it;
        i0Var.getClass();
        Integer w10 = g9.b.w(exception);
        Intrinsics.checkNotNullParameter(exception, "exception");
        i0Var.s(new y9.b(true, w10, Integer.valueOf(R.string.text_try_again), new o(i0Var)));
        return Unit.f21786a;
    }
}
