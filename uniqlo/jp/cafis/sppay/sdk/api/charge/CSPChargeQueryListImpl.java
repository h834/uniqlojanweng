package jp.cafis.sppay.sdk.api.charge;

import jp.cafis.sppay.sdk.dto.charge.CSPChargeQueryListDto;
import jp.cafis.sppay.sdk.dto.charge.CSPChargeQueryListResultDto;
import jp.cafis.sppay.sdk.validator.CSPChargeQueryListValidator;

/* loaded from: classes2.dex */
public class CSPChargeQueryListImpl extends CSPChargeBase<CSPChargeQueryListDto, CSPChargeQueryListResultDto> implements CSPChargeQueryList {
    private static final String API_KEY = "charge_query_list";

    public CSPChargeQueryListImpl() {
        this.mCspDto = new CSPChargeQueryListDto();
        this.mCspValidator = new CSPChargeQueryListValidator();
        this.mApiKey = API_KEY;
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public void initResultDto() {
        this.mCspResultDto = new CSPChargeQueryListResultDto();
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public boolean isInnerSdkCheck() {
        return super.isConnectionApiInnerSdkCheck();
    }
}
