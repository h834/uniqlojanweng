package jp.cafis.sppay.sdk.validator;

import java.util.ArrayList;
import jp.cafis.sppay.sdk.dto.account.CSPAccountDto;
import jp.cafis.sppay.sdk.dto.account.CSPAccountQueryDetailResultDto;

/* loaded from: classes2.dex */
public class CSPAccountQueryDetailValidator extends CSPValidatorBase<CSPAccountDto, CSPAccountQueryDetailResultDto> {
    @Override // jp.cafis.sppay.sdk.validator.CSPValidator
    public boolean validate(CSPAccountDto cSPAccountDto, CSPAccountQueryDetailResultDto cSPAccountQueryDetailResultDto) {
        ArrayList arrayList = new ArrayList();
        if (!checkStringParam(cSPAccountDto.getAccountMethod())) {
            arrayList.add("accountMethod");
        }
        if (!checkStringParam(cSPAccountDto.getAccountType())) {
            arrayList.add("accountType");
        }
        return isError(cSPAccountQueryDetailResultDto, arrayList);
    }
}
