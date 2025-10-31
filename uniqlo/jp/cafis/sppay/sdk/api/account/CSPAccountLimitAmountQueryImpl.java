package jp.cafis.sppay.sdk.api.account;

import jp.cafis.sppay.sdk.dto.account.CSPAccountLimitAmountQueryDto;
import jp.cafis.sppay.sdk.dto.account.CSPAccountLimitAmountQueryResultDto;
import jp.cafis.sppay.sdk.validator.CSPAccountLimitAmountQueryValidator;

/* loaded from: classes2.dex */
public class CSPAccountLimitAmountQueryImpl extends CSPAccountBase<CSPAccountLimitAmountQueryDto, CSPAccountLimitAmountQueryResultDto> implements CSPAccountLimitAmountQuery {
    private static final String API_KEY = "account_limit_amount_query";

    public CSPAccountLimitAmountQueryImpl() {
        this.mCspDto = new CSPAccountLimitAmountQueryDto();
        this.mCspValidator = new CSPAccountLimitAmountQueryValidator();
        this.mApiKey = API_KEY;
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public void initResultDto() {
        this.mCspResultDto = new CSPAccountLimitAmountQueryResultDto();
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public boolean isInnerSdkCheck() {
        return super.isConnectionApiInnerSdkCheck();
    }
}
