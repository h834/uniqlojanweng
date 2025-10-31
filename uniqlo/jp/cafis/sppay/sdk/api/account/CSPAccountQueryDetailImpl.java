package jp.cafis.sppay.sdk.api.account;

import jp.cafis.sppay.sdk.dto.account.CSPAccountDto;
import jp.cafis.sppay.sdk.dto.account.CSPAccountQueryDetailResultDto;
import jp.cafis.sppay.sdk.validator.CSPAccountQueryDetailValidator;

/* loaded from: classes2.dex */
public class CSPAccountQueryDetailImpl extends CSPAccountBase<CSPAccountDto, CSPAccountQueryDetailResultDto> implements CSPAccountQueryDetail {
    private static final String API_KEY = "account_query_detail";

    public CSPAccountQueryDetailImpl() {
        this.mCspDto = new CSPAccountDto();
        this.mCspValidator = new CSPAccountQueryDetailValidator();
        this.mApiKey = API_KEY;
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public void initResultDto() {
        this.mCspResultDto = new CSPAccountQueryDetailResultDto();
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public boolean isInnerSdkCheck() {
        return super.isConnectionApiInnerSdkCheck();
    }
}
