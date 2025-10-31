package com.appsflyer.internal;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFi1qSDK implements AFi1rSDK {
    private String AFInAppEventType;

    private static String values(Activity activity) {
        Intent intent;
        String str;
        if (activity != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        Uri AFKeystoreWrapper = AFc1aSDK.AFKeystoreWrapper(intent);
        if (AFKeystoreWrapper != null) {
            str = AFKeystoreWrapper.toString();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (AFKeystoreWrapper(str)) {
            return null;
        }
        return str;
    }

    @Override // com.appsflyer.internal.AFi1rSDK
    public final void AFInAppEventType(@NotNull Activity activity) {
        boolean z10;
        Intrinsics.checkNotNullParameter(activity, "");
        String str = this.AFInAppEventType;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.AFInAppEventType = values(activity);
        }
    }

    @Override // com.appsflyer.internal.AFi1rSDK
    public final String AFKeystoreWrapper(Activity activity) {
        String str = this.AFInAppEventType;
        this.AFInAppEventType = null;
        return !(str == null || str.length() == 0) ? str : values(activity);
    }

    @Override // com.appsflyer.internal.AFi1rSDK
    @NotNull
    public final String valueOf(Activity activity) {
        Uri uri;
        String str = null;
        if (activity != null && activity.getIntent() != null) {
            uri = activity.getReferrer();
        } else {
            uri = null;
        }
        if (uri != null) {
            str = uri.toString();
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    private static boolean AFKeystoreWrapper(String str) {
        return kotlin.text.n.p(str, "android-app://");
    }
}
