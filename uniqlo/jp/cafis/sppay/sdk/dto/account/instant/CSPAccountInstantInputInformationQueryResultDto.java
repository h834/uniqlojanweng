package jp.cafis.sppay.sdk.dto.account.instant;

import jp.cafis.sppay.sdk.dto.account.CSPAccountResultDto;

/* loaded from: classes2.dex */
public class CSPAccountInstantInputInformationQueryResultDto extends CSPAccountResultDto {
    private String bankCode = null;
    private Boolean branchCodeFlag = null;
    private Boolean depositTypeFlag = null;
    private Boolean accountNumFlag = null;
    private Boolean accountNameFlag = null;

    public Boolean getAccountNameFlag() {
        return this.accountNameFlag;
    }

    public Boolean getAccountNumFlag() {
        return this.accountNumFlag;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public Boolean getBranchCodeFlag() {
        return this.branchCodeFlag;
    }

    public Boolean getDepositTypeFlag() {
        return this.depositTypeFlag;
    }

    public void setAccountNameFlag(Boolean bool) {
        this.accountNameFlag = bool;
    }

    public void setAccountNumFlag(Boolean bool) {
        this.accountNumFlag = bool;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setBranchCodeFlag(Boolean bool) {
        this.branchCodeFlag = bool;
    }

    public void setDepositTypeFlag(Boolean bool) {
        this.depositTypeFlag = bool;
    }
}
