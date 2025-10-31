package jp.cafis.sppay.sdk.api.account;

import jp.cafis.sppay.sdk.dto.account.CSPAccountDto;
import jp.cafis.sppay.sdk.dto.account.CSPAccountResultDto;
import jp.cafis.sppay.sdk.validator.CSPAccountDeleteValidator;

/* loaded from: classes2.dex */
public class CSPAccountDeleteImpl extends CSPAccountBase<CSPAccountDto, CSPAccountResultDto> implements CSPAccountDelete {
    private static final String API_KEY = "account_delete";

    public CSPAccountDeleteImpl() {
        this.mCspDto = new CSPAccountDto();
        this.mCspValidator = new CSPAccountDeleteValidator();
        this.mApiKey = API_KEY;
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public void initResultDto() {
        this.mCspResultDto = new CSPAccountResultDto();
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public boolean isInnerSdkCheck() {
        return super.isConnectionApiInnerSdkCheck();
    }
}
