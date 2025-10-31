package com.google.android.play.core.install;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Locale;
import qd.a;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public class InstallException extends ApiException {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InstallException(int i10) {
        super(new Status(i10, String.format(r1, "Install Error(%d): %s", r2), null, null));
        String str;
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i10);
        HashMap hashMap = a.f28327a;
        Integer valueOf = Integer.valueOf(i10);
        if (hashMap.containsKey(valueOf)) {
            HashMap hashMap2 = a.f28328b;
            if (hashMap2.containsKey(valueOf)) {
                str = ((String) hashMap.get(valueOf)) + " (https://developer.android.com/reference/com/google/android/play/core/install/model/InstallErrorCode#" + ((String) hashMap2.get(valueOf)) + ")";
                objArr[1] = str;
                if (i10 == 0) {
                    return;
                } else {
                    throw new IllegalArgumentException("errorCode should not be 0.");
                }
            }
        }
        str = "";
        objArr[1] = str;
        if (i10 == 0) {
        }
    }
}
