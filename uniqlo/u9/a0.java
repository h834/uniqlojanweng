package u9;

import com.fastretailing.uqpay.exceptions.CspRegisterBankException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class a0 extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32354a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(i0 i0Var) {
        super(1);
        this.f32354a = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        i0 i0Var = this.f32354a;
        boolean z10 = false;
        i0Var.F.s(false);
        g9.h hVar = i0Var.f32405q;
        hVar.d("UqpayErrorAddpayment");
        boolean z11 = it instanceof CspRegisterBankException;
        h1.n nVar = i0Var.L;
        if (z11) {
            CspRegisterBankException cspRegisterBankException = (CspRegisterBankException) it;
            t9.a aVar = cspRegisterBankException.f8280a;
            aVar.getClass();
            if (zr.z.p(t9.a.f31565c, aVar.f31568a)) {
                for (String str : cspRegisterBankException.a()) {
                    int hashCode = str.hashCode();
                    if (hashCode != -803348967) {
                        if (hashCode != 865966680) {
                            if (hashCode == 1352640175 && str.equals("branchCode")) {
                                i0Var.B.s(z0.NO_CONFIRMATION);
                            }
                        } else if (str.equals("accountName")) {
                            i0Var.f32413z.s(true);
                            i0Var.A.s(true);
                        }
                    } else if (str.equals("accountNum")) {
                        i0Var.C.s(a.NO_CONFIRMATION);
                    }
                }
            } else {
                t9.a aVar2 = cspRegisterBankException.f8280a;
                aVar2.getClass();
                List<String> list = t9.a.f31566d;
                String str2 = aVar2.f31568a;
                if (zr.z.p(list, str2)) {
                    if (hVar.f14699g - 1 <= 0) {
                        z10 = true;
                    }
                    nVar.s(z10);
                    if (z10) {
                        i0Var.K.c(y9.g.f36739a);
                    } else {
                        i0Var.s(new y9.b(g9.b.w(it), 13));
                    }
                    i0Var.C();
                } else if (zr.z.p(t9.a.f31567e, str2)) {
                    i0Var.D.c(it);
                } else {
                    i0Var.s(new y9.b(g9.b.w(it), 13));
                }
            }
            hVar.e(cspRegisterBankException.f8281b, new Exception(it));
        } else {
            i0Var.s(new y9.b(g9.b.w(it), 13));
        }
        if (nVar.f15069b && hVar.f14699g <= 0) {
            final long currentTimeMillis = System.currentTimeMillis() + 60000;
            final h9.q qVar = i0Var.f32404p;
            qVar.getClass();
            dr.q f10 = new dr.h(new q8.e0(qVar, 1, currentTimeMillis)).f(new yq.a() { // from class: h9.j
                @Override // yq.a
                public final void run() {
                    q this$0 = qVar;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    a.C0488a c0488a = vt.a.f33658a;
                    StringBuilder sb2 = new StringBuilder("[PaymentDataManager] registration blocked util : ");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.JAPAN);
                    long j10 = currentTimeMillis;
                    sb2.append(simpleDateFormat.format(new Date(j10)));
                    c0488a.a(sb2.toString(), new Object[0]);
                    tr.a<Long> aVar3 = this$0.f15711w;
                    if (aVar3 != null) {
                        aVar3.c(Long.valueOf(j10));
                    } else {
                        Intrinsics.k("blockRegistrationSubject");
                        throw null;
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
            xq.b m4 = f10.m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, i0Var.f14664d);
        } else {
            i0Var.C();
        }
        i0Var.I.c(Boolean.FALSE);
        return Unit.f21786a;
    }
}
