package jp.cafis.sppay.sdk.dto.account;

import jp.cafis.sppay.sdk.dto.CSPDto;

/* loaded from: classes2.dex */
public class CSPAccountLimitAmountQueryDto implements CSPDto {
    private String bankCode = null;

    public String getBankCode() {
        return this.bankCode;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }
}
