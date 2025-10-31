package jp.cafis.sppay.sdk.validator;

import java.util.ArrayList;
import java.util.List;
import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantDto;

/* loaded from: classes2.dex */
public class CSPAccountInstantModifyValidator extends CSPAccountInstantValidatorBase {
    @Override // jp.cafis.sppay.sdk.validator.CSPAccountInstantValidatorBase, jp.cafis.sppay.sdk.validator.CSPValidator
    public boolean validate(CSPAccountInstantDto cSPAccountInstantDto, CSPAccountRegisterResultDto cSPAccountRegisterResultDto) {
        List<String> validateForTransfer;
        ArrayList arrayList = new ArrayList();
        if (!checkStringParam(cSPAccountInstantDto.getAccountMethod())) {
            arrayList.add("accountMethod");
        }
        if (cSPAccountInstantDto.getIsRequiredTransfer() != null && !cSPAccountInstantDto.getIsRequiredTransfer().booleanValue()) {
            validateForTransfer = validateForWithoutTransfer(cSPAccountInstantDto, arrayList);
        } else {
            validateForTransfer = validateForTransfer(cSPAccountInstantDto, arrayList);
        }
        return isError(cSPAccountRegisterResultDto, validateForTransfer);
    }
}
