package jp.cafis.sppay.sdk.api.account.bankpay;

import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.bankpay.CSPAccountBankPayDto;
import jp.cafis.sppay.sdk.validator.CSPAccountBankPayModifyValidator;

/* loaded from: classes2.dex */
public class CSPAccountBankPayModifyImpl extends CSPAccountBankPayBase implements CSPAccountBankPayModify {
    private static final String API_KEY = "account_bankpay_modify";

    public CSPAccountBankPayModifyImpl() {
        this.mCspDto = new CSPAccountBankPayDto();
        this.mCspValidator = new CSPAccountBankPayModifyValidator();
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
