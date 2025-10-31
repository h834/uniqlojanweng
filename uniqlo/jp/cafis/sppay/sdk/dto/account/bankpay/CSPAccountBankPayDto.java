package jp.cafis.sppay.sdk.dto.account.bankpay;

import jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayDelegate;
import jp.cafis.sppay.sdk.dto.account.CSPAccountDto;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;

/* loaded from: classes2.dex */
public class CSPAccountBankPayDto extends CSPAccountDto {
    private CSPAccountInstantInputInformationQueryResultDto inputInformationQueryResultDto = null;
    private String bankCode = null;
    private String branchCode = null;
    private String depositType = null;
    private String accountName = null;
    private CSPAccountBankPayDelegate delegate = null;

    public String getAccountName() {
        return this.accountName;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBranchCode() {
        return this.branchCode;
    }

    public CSPAccountBankPayDelegate getDelegate() {
        return this.delegate;
    }

    public String getDepositType() {
        return this.depositType;
    }

    public CSPAccountInstantInputInformationQueryResultDto getInputInformationQueryResultDto() {
        return this.inputInformationQueryResultDto;
    }

    public void setAccountName(String str) {
        this.accountName = str;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setBranchCode(String str) {
        this.branchCode = str;
    }

    public void setDelegate(CSPAccountBankPayDelegate cSPAccountBankPayDelegate) {
        this.delegate = cSPAccountBankPayDelegate;
    }

    public void setDepositType(String str) {
        this.depositType = str;
    }

    public void setInputInformationQueryResultDto(CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto) {
        this.inputInformationQueryResultDto = cSPAccountInstantInputInformationQueryResultDto;
    }
}
