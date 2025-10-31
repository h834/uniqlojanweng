package jp.cafis.sppay.sdk.api.charge;

import jp.cafis.sppay.sdk.dto.charge.CSPChargeAmountQueryDto;
import jp.cafis.sppay.sdk.dto.charge.CSPChargeAmountQueryResultDto;
import jp.cafis.sppay.sdk.validator.CSPChargeAmountQueryValidator;

/* loaded from: classes2.dex */
public class CSPChargeAmountQueryImpl extends CSPChargeBase<CSPChargeAmountQueryDto, CSPChargeAmountQueryResultDto> implements CSPChargeAmountQuery {
    private static final String API_KEY = "charge_amount_query";

    public CSPChargeAmountQueryImpl() {
        this.mCspDto = new CSPChargeAmountQueryDto();
        this.mCspValidator = new CSPChargeAmountQueryValidator();
        this.mApiKey = API_KEY;
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public void initResultDto() {
        this.mCspResultDto = new CSPChargeAmountQueryResultDto();
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public boolean isInnerSdkCheck() {
        return super.isConnectionApiInnerSdkCheck();
    }
}
