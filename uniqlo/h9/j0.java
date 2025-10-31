package h9;

import com.fastretailing.uqpay.exceptions.CspRegisterBankException;
import java.util.concurrent.Callable;
import jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayDelegate;
import jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayRegister;
import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.bankpay.CSPAccountBankPayDto;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;
import jp.cafis.sppay.sdk.factory.CSPApiFactory;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class j0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15663a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15664b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15665c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f15666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f15667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f15668f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CSPAccountInstantInputInformationQueryResultDto f15669i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ CSPAccountBankPayDelegate f15670p;

    public j0(q qVar, String str, String str2, String str3, String str4, String str5, CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto, CSPAccountBankPayDelegate cSPAccountBankPayDelegate) {
        this.f15663a = qVar;
        this.f15664b = str;
        this.f15665c = str2;
        this.f15666d = str3;
        this.f15667e = str4;
        this.f15668f = str5;
        this.f15669i = cSPAccountInstantInputInformationQueryResultDto;
        this.f15670p = cSPAccountBankPayDelegate;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        k9.j it = (k9.j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final g9.g gVar = this.f15663a.f15699j;
        if (gVar != null) {
            final String str = this.f15664b;
            final String bankCode = this.f15665c;
            final String str2 = this.f15666d;
            final String str3 = this.f15667e;
            final String accountName = this.f15668f;
            final CSPAccountInstantInputInformationQueryResultDto inputInformation = this.f15669i;
            final CSPAccountBankPayDelegate delegate = this.f15670p;
            Intrinsics.checkNotNullParameter(bankCode, "bankCode");
            Intrinsics.checkNotNullParameter(accountName, "accountName");
            Intrinsics.checkNotNullParameter(inputInformation, "inputInformation");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            ir.k kVar = new ir.k(new Callable() { // from class: g9.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    boolean z10;
                    boolean z11;
                    g this$0 = g.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    String bankCode2 = bankCode;
                    Intrinsics.checkNotNullParameter(bankCode2, "$bankCode");
                    String accountName2 = accountName;
                    Intrinsics.checkNotNullParameter(accountName2, "$accountName");
                    CSPAccountInstantInputInformationQueryResultDto inputInformation2 = inputInformation;
                    Intrinsics.checkNotNullParameter(inputInformation2, "$inputInformation");
                    CSPAccountBankPayDelegate delegate2 = delegate;
                    Intrinsics.checkNotNullParameter(delegate2, "$delegate");
                    CSPAccountBankPayRegister cSPAccountBankPayRegister = (CSPAccountBankPayRegister) CSPApiFactory.getApi(CSPAccountBankPayRegister.class);
                    CSPAccountBankPayDto dto = cSPAccountBankPayRegister.getDto();
                    String str4 = str;
                    boolean z12 = true;
                    if (str4 != null && str4.length() != 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        dto.setAccountNum(str4);
                    }
                    String str5 = str2;
                    if (str5 != null && str5.length() != 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (!z11) {
                        dto.setBranchCode(str5);
                    }
                    String str6 = str3;
                    if (str6 != null && str6.length() != 0) {
                        z12 = false;
                    }
                    if (!z12) {
                        dto.setDepositType(str6);
                    }
                    dto.setAccountType("03");
                    dto.setBankCode(bankCode2);
                    dto.setAccountName(accountName2);
                    dto.setInputInformationQueryResultDto(inputInformation2);
                    dto.setDelegate(delegate2);
                    dto.setLimitType("1");
                    if (cSPAccountBankPayRegister.execute()) {
                        return cSPAccountBankPayRegister.getResultDto();
                    }
                    vt.a.f33658a.a("CSPAccountBankPayRegister:: error statusCode : " + cSPAccountBankPayRegister.getResultDto().getStatusCode() + ", message : " + cSPAccountBankPayRegister.getResultDto().getErrorMessage() + ", type = " + cSPAccountBankPayRegister.getResultDto().getDevelopmentMessage(), new Object[0]);
                    String errorMessage = cSPAccountBankPayRegister.getResultDto().getErrorMessage();
                    t9.a aVar = new t9.a(cSPAccountBankPayRegister.getResultDto().getDevelopmentMessage());
                    CSPAccountRegisterResultDto resultDto = cSPAccountBankPayRegister.getResultDto();
                    Intrinsics.checkNotNullExpressionValue(resultDto, "getResultDto(...)");
                    this$0.getClass();
                    throw new CspRegisterBankException(errorMessage, aVar, g.a("CSPAccountBankPayRegister", resultDto));
                }
            });
            Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
            return kVar;
        }
        Intrinsics.k("cspHelper");
        throw null;
    }
}
