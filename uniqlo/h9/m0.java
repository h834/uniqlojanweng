package h9;

import com.fastretailing.uqpay.exceptions.CspRegisterCardException;
import java.util.concurrent.Callable;
import jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditDelegate;
import jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditRegister;
import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.credit.CSPAccountCreditDto;
import jp.cafis.sppay.sdk.factory.CSPApiFactory;
import k9.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class m0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15678b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15679c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f15680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f15681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CSPAccountCreditDelegate f15682f;

    public m0(q qVar, String str, String str2, String str3, String str4, CSPAccountCreditDelegate cSPAccountCreditDelegate) {
        this.f15677a = qVar;
        this.f15678b = str;
        this.f15679c = str2;
        this.f15680d = str3;
        this.f15681e = str4;
        this.f15682f = cSPAccountCreditDelegate;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        k9.j it = (k9.j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final g9.g gVar = this.f15677a.f15699j;
        if (gVar != null) {
            final String number = new Regex("\\s").replace(this.f15678b, "");
            final String expirationDate = new Regex("/").replace(this.f15679c, "");
            final String cvv = this.f15680d;
            final String name = this.f15681e;
            final CSPAccountCreditDelegate delegate = this.f15682f;
            Intrinsics.checkNotNullParameter(number, "number");
            Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
            Intrinsics.checkNotNullParameter(cvv, "cvv");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            ir.k kVar = new ir.k(new Callable() { // from class: g9.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    g this$0 = g.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    String number2 = number;
                    Intrinsics.checkNotNullParameter(number2, "$number");
                    String expirationDate2 = expirationDate;
                    Intrinsics.checkNotNullParameter(expirationDate2, "$expirationDate");
                    String cvv2 = cvv;
                    Intrinsics.checkNotNullParameter(cvv2, "$cvv");
                    String name2 = name;
                    Intrinsics.checkNotNullParameter(name2, "$name");
                    CSPAccountCreditDelegate delegate2 = delegate;
                    Intrinsics.checkNotNullParameter(delegate2, "$delegate");
                    CSPAccountCreditRegister cSPAccountCreditRegister = (CSPAccountCreditRegister) CSPApiFactory.getApi(CSPAccountCreditRegister.class);
                    CSPAccountCreditDto dto = cSPAccountCreditRegister.getDto();
                    dto.setAccountType("01");
                    dto.setAccountNum(number2);
                    dto.setExpiryDate(expirationDate2);
                    dto.setCvv(cvv2);
                    dto.setOptionalData1(name2);
                    dto.setOptionalData2(expirationDate2);
                    dto.setIsThreeDSecure(Boolean.TRUE);
                    dto.setDelegate(delegate2);
                    dto.setLimitType("1");
                    if (cSPAccountCreditRegister.execute()) {
                        String accountNum = cSPAccountCreditRegister.getResultDto().getAccountNum();
                        Intrinsics.checkNotNullExpressionValue(accountNum, "getAccountNum(...)");
                        String limitType = cSPAccountCreditRegister.getResultDto().getLimitType();
                        Intrinsics.checkNotNullExpressionValue(limitType, "getLimitType(...)");
                        String accountMethod = cSPAccountCreditRegister.getResultDto().getAccountMethod();
                        Intrinsics.checkNotNullExpressionValue(accountMethod, "getAccountMethod(...)");
                        return new l(accountNum, limitType, accountMethod);
                    }
                    vt.a.f33658a.a("CSPAccountCreditRegister:: error statusCode : " + cSPAccountCreditRegister.getResultDto().getStatusCode() + ", message : " + cSPAccountCreditRegister.getResultDto().getErrorMessage() + ", type = " + cSPAccountCreditRegister.getResultDto().getDevelopmentMessage(), new Object[0]);
                    String errorMessage = cSPAccountCreditRegister.getResultDto().getErrorMessage();
                    t9.a aVar = new t9.a(cSPAccountCreditRegister.getResultDto().getDevelopmentMessage());
                    CSPAccountRegisterResultDto resultDto = cSPAccountCreditRegister.getResultDto();
                    Intrinsics.checkNotNullExpressionValue(resultDto, "getResultDto(...)");
                    this$0.getClass();
                    throw new CspRegisterCardException(errorMessage, aVar, g.a("CSPAccountCreditRegister", resultDto));
                }
            });
            Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
            return kVar;
        }
        Intrinsics.k("cspHelper");
        throw null;
    }
}
