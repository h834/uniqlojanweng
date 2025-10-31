package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;

/* loaded from: classes.dex */
public final class AFg1kSDK extends AFa1pSDK {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AFg1kSDK(Context context) {
        super("Register", r0.toString(), Boolean.FALSE);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(AFg1lSDK.AFInAppEventType, AppsFlyerLib.getInstance().getHostPrefix(), AFb1rSDK.AFInAppEventParameterName().getHostName()));
        sb2.append(context.getPackageName());
    }

    @Override // com.appsflyer.internal.AFa1pSDK
    public final boolean registerClient() {
        return false;
    }

    @Override // com.appsflyer.internal.AFa1pSDK
    public final AFf1ySDK values() {
        return AFf1ySDK.REGISTER;
    }
}
