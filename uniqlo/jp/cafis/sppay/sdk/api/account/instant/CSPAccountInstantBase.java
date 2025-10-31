package jp.cafis.sppay.sdk.api.account.instant;

import jp.cafis.sppay.sdk.api.account.CSPAccountBase;
import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantDto;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantNoticeDto;

/* loaded from: classes2.dex */
public abstract class CSPAccountInstantBase extends CSPAccountBase<CSPAccountInstantDto, CSPAccountRegisterResultDto> {
    private static final String API_NOTICE_KEY = "account_instant_notice";
    protected CSPAccountInstantState state = CSPAccountInstantState.UNREGISTERD;
    private CSPAccountInstantNoticeDto accountInstantNoticeDto = null;

    /* loaded from: classes2.dex */
    public enum CSPAccountInstantState {
        UNREGISTERD,
        UNNOTICED,
        FINISHED
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApiBase
    public boolean exchange() {
        CSPAccountInstantState cSPAccountInstantState = this.state;
        CSPAccountInstantState cSPAccountInstantState2 = CSPAccountInstantState.FINISHED;
        if (cSPAccountInstantState == cSPAccountInstantState2) {
            this.state = CSPAccountInstantState.UNREGISTERD;
        }
        if (this.state == CSPAccountInstantState.UNREGISTERD) {
            if (!super.exchange()) {
                return ((CSPAccountRegisterResultDto) this.mCspResultDto).getResult();
            }
            if (((CSPAccountInstantDto) this.mCspDto).getIsRequiredTransfer() != null && !((CSPAccountInstantDto) this.mCspDto).getIsRequiredTransfer().booleanValue()) {
                this.state = cSPAccountInstantState2;
            } else {
                if (!this.mConnector.transfer(this.mApiKey, this.mCspDto, this.mCspResultDto)) {
                    return ((CSPAccountRegisterResultDto) this.mCspResultDto).getResult();
                }
                this.state = CSPAccountInstantState.UNNOTICED;
            }
        }
        if (this.state == CSPAccountInstantState.UNNOTICED) {
            if (this.accountInstantNoticeDto == null) {
                CSPAccountInstantNoticeDto cSPAccountInstantNoticeDto = new CSPAccountInstantNoticeDto();
                this.accountInstantNoticeDto = cSPAccountInstantNoticeDto;
                cSPAccountInstantNoticeDto.setAccountMethod(((CSPAccountInstantDto) this.mCspDto).getAccountMethod());
                this.accountInstantNoticeDto.setAccountLabel(((CSPAccountInstantDto) this.mCspDto).getAccountLabel());
                this.accountInstantNoticeDto.setActivation(((CSPAccountInstantDto) this.mCspDto).getActivation());
                this.accountInstantNoticeDto.setSessionInfo(((CSPAccountRegisterResultDto) this.mCspResultDto).getSessionInfo());
            }
            CSPAccountRegisterResultDto cSPAccountRegisterResultDto = new CSPAccountRegisterResultDto();
            if (this.mConnector.exchange(API_NOTICE_KEY, this.accountInstantNoticeDto, cSPAccountRegisterResultDto)) {
                this.accountInstantNoticeDto = null;
                this.state = cSPAccountInstantState2;
            }
            this.mCspResultDto = cSPAccountRegisterResultDto;
        }
        return ((CSPAccountRegisterResultDto) this.mCspResultDto).getResult();
    }
}
