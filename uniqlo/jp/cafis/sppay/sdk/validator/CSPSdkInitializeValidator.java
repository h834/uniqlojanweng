package jp.cafis.sppay.sdk.validator;

import android.content.Context;
import java.util.ArrayList;
import jp.cafis.sppay.sdk.constants.CSPSdkMode;
import jp.cafis.sppay.sdk.dto.initialize.CSPSdkInitializeDto;
import jp.cafis.sppay.sdk.dto.initialize.CSPSdkInitializeResultDto;

/* loaded from: classes2.dex */
public class CSPSdkInitializeValidator extends CSPValidatorBase<CSPSdkInitializeDto, CSPSdkInitializeResultDto> {
    public boolean checkApplicationContext(Context context) {
        if (context != null) {
            return true;
        }
        return false;
    }

    public boolean checkMode(CSPSdkMode cSPSdkMode) {
        if (cSPSdkMode != null && !CSPSdkMode.NONE.equals(cSPSdkMode)) {
            return true;
        }
        return false;
    }

    @Override // jp.cafis.sppay.sdk.validator.CSPValidator
    public boolean validate(CSPSdkInitializeDto cSPSdkInitializeDto, CSPSdkInitializeResultDto cSPSdkInitializeResultDto) {
        ArrayList arrayList = new ArrayList();
        if (!checkMode(cSPSdkInitializeDto.getMode())) {
            arrayList.add("mode");
        }
        if (!checkApplicationContext(cSPSdkInitializeDto.getApplicationContext())) {
            arrayList.add("context");
        }
        return isError(cSPSdkInitializeResultDto, arrayList);
    }
}
