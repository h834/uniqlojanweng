package com.appsflyer.internal;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFe1xSDK {
    public static boolean valueOf(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        int AFInAppEventParameterName = AFc1sSDK.AFInAppEventParameterName(str);
        int AFInAppEventParameterName2 = AFc1sSDK.AFInAppEventParameterName(str2);
        Pair<Integer, Integer> AFKeystoreWrapper = AFe1ySDK.AFKeystoreWrapper(str2);
        Pair<Integer, Integer> AFInAppEventParameterName3 = AFe1ySDK.AFInAppEventParameterName(str2);
        if (AFInAppEventParameterName2 != -1 && AFKeystoreWrapper == null) {
            if (AFInAppEventParameterName2 == AFInAppEventParameterName) {
                return true;
            }
            return false;
        }
        if (AFInAppEventParameterName3 != null) {
            if (AFInAppEventParameterName3.f21784a.intValue() <= AFInAppEventParameterName && AFInAppEventParameterName <= AFInAppEventParameterName3.f21785b.intValue()) {
                return true;
            }
            return false;
        }
        if (AFKeystoreWrapper != null && AFKeystoreWrapper.f21784a.intValue() <= AFInAppEventParameterName && AFInAppEventParameterName <= AFKeystoreWrapper.f21785b.intValue()) {
            return true;
        }
        return false;
    }
}
