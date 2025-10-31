package jp.cafis.sppay.sdk.api.account.instant;

import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantDto;
import jp.cafis.sppay.sdk.validator.CSPAccountInstantRegisterValidator;

/* loaded from: classes2.dex */
public class CSPAccountInstantRegisterImpl extends CSPAccountInstantBase implements CSPAccountInstantRegister {
    private static final String API_KEY = "account_instant_register";

    public CSPAccountInstantRegisterImpl() {
        this.mCspDto = new CSPAccountInstantDto();
        this.mCspValidator = new CSPAccountInstantRegisterValidator();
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
