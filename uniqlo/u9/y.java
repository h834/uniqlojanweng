package u9;

import jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayDelegate;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class y implements yq.j, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32464a;

    public /* synthetic */ y(i0 i0Var) {
        this.f32464a = i0Var;
    }

    @Override // yq.j
    public Object apply(Object obj) {
        String str;
        String token = (String) obj;
        Intrinsics.checkNotNullParameter(token, "it");
        i0 i0Var = this.f32464a;
        h9.q qVar = i0Var.f32404p;
        String str2 = i0Var.f32412y.f15070b;
        String bankCode = i0Var.M;
        String str3 = i0Var.f32411x.f15070b;
        a1 a1Var = i0Var.f32410w.f15070b;
        if (a1Var != null) {
            str = a1Var.getCodeCSP();
        } else {
            str = null;
        }
        String accountHolderName = i0Var.y();
        CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto = i0Var.f32408t.f15070b;
        if (cSPAccountInstantInputInformationQueryResultDto == null) {
            cSPAccountInstantInputInformationQueryResultDto = new CSPAccountInstantInputInformationQueryResultDto();
        }
        CSPAccountInstantInputInformationQueryResultDto inputInformation = cSPAccountInstantInputInformationQueryResultDto;
        CSPAccountBankPayDelegate delegate = i0Var.O;
        Intrinsics.c(delegate);
        qVar.getClass();
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        Intrinsics.checkNotNullParameter(accountHolderName, "accountHolderName");
        Intrinsics.checkNotNullParameter(inputInformation, "inputInformation");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(token, "token");
        g9.g gVar = qVar.f15699j;
        if (gVar != null) {
            ir.h hVar = new ir.h(gVar.b(token), new h9.j0(qVar, str2, bankCode, str3, str, accountHolderName, inputInformation, delegate));
            Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
            return hVar;
        }
        Intrinsics.k("cspHelper");
        throw null;
    }

    @Override // yq.k
    public boolean test(Object obj) {
        x9.a it = (x9.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f32464a.F.f15069b;
    }
}
