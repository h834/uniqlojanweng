package jp.cafis.sppay.sdk.api.account.credit;

import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.credit.CSPAccountCreditDto;
import jp.cafis.sppay.sdk.validator.CSPAccountCreditRegisterValidator;

/* loaded from: classes2.dex */
public class CSPAccountCreditRegisterImpl extends CSPAccountCreditBase implements CSPAccountCreditRegister {
    private static final String ACCOUNT_CREDIT_THREED_SECURE_KEY = "account_credit_register_threed_secure";
    private static final String API_KEY = "account_credit_register";

    public CSPAccountCreditRegisterImpl() {
        this.mCspDto = new CSPAccountCreditDto();
        this.mCspValidator = new CSPAccountCreditRegisterValidator();
        this.mApiKey = API_KEY;
        this.mApiCreditThreedSecureKey = ACCOUNT_CREDIT_THREED_SECURE_KEY;
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public void initResultDto() {
        this.mCspResultDto = new CSPAccountRegisterResultDto();
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public boolean isInnerSdkCheck() {
        return super.isConnectionApiInnerSdkCheck();
    }
}
