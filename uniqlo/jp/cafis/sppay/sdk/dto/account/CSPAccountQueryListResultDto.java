package jp.cafis.sppay.sdk.dto.account;

import java.util.List;

/* loaded from: classes2.dex */
public class CSPAccountQueryListResultDto extends CSPAccountResultDto {
    List<CSPAccountMethodInfo> accountMethodInfo = null;

    public List<CSPAccountMethodInfo> getAccountMethodInfo() {
        return this.accountMethodInfo;
    }

    public void setAccountMethodInfoList(List<CSPAccountMethodInfo> list) {
        this.accountMethodInfo = list;
    }
}
