package jp.cafis.sppay.sdk.api.account.bankpay;

import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.bankpay.CSPAccountBankPayDto;
import jp.cafis.sppay.sdk.validator.CSPAccountBankPayRegisterValidator;

/* loaded from: classes2.dex */
public class CSPAccountBankPayRegisterImpl extends CSPAccountBankPayBase implements CSPAccountBankPayRegister {
    private static final String API_KEY = "account_bankpay_register";

    public CSPAccountBankPayRegisterImpl() {
        this.mCspDto = new CSPAccountBankPayDto();
        this.mCspValidator = new CSPAccountBankPayRegisterValidator();
        this.mApiKey = API_KEY;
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
