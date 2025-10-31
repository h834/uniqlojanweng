package jp.cafis.sppay.sdk.validator;

import java.util.List;
import jp.cafis.sppay.sdk.dto.CSPDto;
import jp.cafis.sppay.sdk.dto.CSPDtoUtilities;
import jp.cafis.sppay.sdk.dto.CSPResultDtoBase;

/* loaded from: classes2.dex */
public abstract class CSPValidatorBase<I extends CSPDto, O extends CSPResultDtoBase> implements CSPValidator<I, O> {
    public boolean checkBooleanParam(Boolean bool) {
        if (bool != null) {
            return true;
        }
        return false;
    }

    public boolean checkIntegerParam(Integer num) {
        if (num != null) {
            return true;
        }
        return false;
    }

    public boolean checkStringParam(String str) {
        if (str != null && str.length() >= 1) {
            return true;
        }
        return false;
    }

    public String createErrorMessage(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : list) {
            if (sb2.length() != 0) {
                sb2.append(",");
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public boolean isError(O o10, List<String> list) {
        if (list.size() == 0) {
            return true;
        }
        CSPDtoUtilities.setErrorParameterError(o10, createErrorMessage(list));
        return false;
    }
}
