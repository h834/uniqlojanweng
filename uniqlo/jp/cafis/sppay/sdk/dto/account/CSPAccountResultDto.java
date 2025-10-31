package jp.cafis.sppay.sdk.dto.account;

import jp.cafis.sppay.sdk.dto.CSPResultDtoBase;

/* loaded from: classes2.dex */
public class CSPAccountResultDto extends CSPResultDtoBase {
    private String merchantId = null;
    private String merchantUserId = null;
    private String accountMethod = null;
    private String accountType = null;
    private String limitType = null;
    private String optionalData1 = null;
    private String optionalData2 = null;
    private String optionalData3 = null;
    private String optionalData4 = null;
    private String optionalData5 = null;

    public String getAccountMethod() {
        return this.accountMethod;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getLimitType() {
        return this.limitType;
    }

    public String getMerchantId() {
        return this.merchantId;
    }

    public String getMerchantUserId() {
        return this.merchantUserId;
    }

    public String getOptionalData1() {
        return this.optionalData1;
    }

    public String getOptionalData2() {
        return this.optionalData2;
    }

    public String getOptionalData3() {
        return this.optionalData3;
    }

    public String getOptionalData4() {
        return this.optionalData4;
    }

    public String getOptionalData5() {
        return this.optionalData5;
    }

    public void setAccountMethod(String str) {
        this.accountMethod = str;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setLimitType(String str) {
        this.limitType = str;
    }

    public void setMerchantId(String str) {
        this.merchantId = str;
    }

    public void setMerchantUserId(String str) {
        this.merchantUserId = str;
    }

    public void setOptionalData1(String str) {
        this.optionalData1 = str;
    }

    public void setOptionalData2(String str) {
        this.optionalData2 = str;
    }

    public void setOptionalData3(String str) {
        this.optionalData3 = str;
    }

    public void setOptionalData4(String str) {
        this.optionalData4 = str;
    }

    public void setOptionalData5(String str) {
        this.optionalData5 = str;
    }
}
