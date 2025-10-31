package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import zr.l0;

/* loaded from: classes.dex */
public final class AFc1eSDK implements AFc1pSDK {

    @NotNull
    private final AFd1pSDK valueOf;

    public AFc1eSDK(@NotNull AFd1pSDK aFd1pSDK) {
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        this.valueOf = aFd1pSDK;
    }

    @Override // com.appsflyer.internal.AFc1pSDK
    public final void AFInAppEventParameterName() {
        this.valueOf.AFInAppEventParameterName("deeplink_data");
    }

    @Override // com.appsflyer.internal.AFc1pSDK
    @NotNull
    public final Map<String, Object> AFInAppEventType() {
        if (this.valueOf.valueOf("deeplink_data")) {
            try {
                String AFKeystoreWrapper = this.valueOf.AFKeystoreWrapper("deeplink_data", (String) null);
                if (AFKeystoreWrapper == null) {
                    return l0.d();
                }
                return AFj1sSDK.valueOf(new JSONObject(AFKeystoreWrapper));
            } catch (Throwable th2) {
                AFLogger.afErrorLog("Exception while parsing stored deeplink data", th2, true, false);
            }
        }
        return l0.d();
    }

    @Override // com.appsflyer.internal.AFc1pSDK
    public final void AFInAppEventParameterName(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.valueOf.AFInAppEventParameterName("deeplink_data", new JSONObject(map).toString());
    }
}
