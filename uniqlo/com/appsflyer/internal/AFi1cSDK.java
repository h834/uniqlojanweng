package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFi1bSDK;
import h2.p0;
import i.q;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class AFi1cSDK {
    public final AFd1fSDK AFInAppEventType;
    public final List<AFi1bSDK> AFKeystoreWrapper = new ArrayList();

    public AFi1cSDK(AFd1fSDK aFd1fSDK) {
        this.AFInAppEventType = aFd1fSDK;
    }

    public static /* synthetic */ void AFInAppEventType() {
    }

    public /* synthetic */ void registerClient(Runnable runnable) {
        AFi1iSDK aFi1iSDK = new AFi1iSDK(this.AFInAppEventType.valueOf(), this.AFInAppEventType.AFKeystoreWrapper(), AFi1fSDK.INSTAGRAM, runnable, new q(12, this, runnable));
        AFInAppEventParameterName(aFi1iSDK);
        aFi1iSDK.values(this.AFInAppEventType.afInfoLog().AFKeystoreWrapper);
    }

    public /* synthetic */ void values(Runnable runnable) {
        AFj1qSDK.AFInAppEventParameterName(this.AFInAppEventType.AFInAppEventParameterName(), new n(this, runnable, 0), 0L, TimeUnit.MILLISECONDS);
    }

    public final synchronized void AFInAppEventParameterName(AFi1bSDK aFi1bSDK) {
        this.AFKeystoreWrapper.add(aFi1bSDK);
    }

    public final boolean AFKeystoreWrapper() {
        return this.AFInAppEventType.valueOf().values("AF_PREINSTALL_DISABLED");
    }

    @NonNull
    public final synchronized AFi1bSDK[] valueOf() {
        return (AFi1bSDK[]) this.AFKeystoreWrapper.toArray(new AFi1bSDK[0]);
    }

    public /* synthetic */ void AFKeystoreWrapper(Runnable runnable) {
        AFi1iSDK aFi1iSDK = new AFi1iSDK(this.AFInAppEventType.valueOf(), this.AFInAppEventType.AFKeystoreWrapper(), AFi1fSDK.FACEBOOK_LITE, runnable, new o(0));
        AFInAppEventParameterName(aFi1iSDK);
        aFi1iSDK.values(this.AFInAppEventType.afInfoLog().AFKeystoreWrapper);
    }

    public final void AFInAppEventType(Runnable runnable) {
        AFInAppEventParameterName(new AFi1iSDK(this.AFInAppEventType.valueOf(), this.AFInAppEventType.AFKeystoreWrapper(), AFi1fSDK.FACEBOOK, runnable, new s1.a(11, this, runnable)));
    }

    public final AFi1lSDK valueOf(Runnable runnable) {
        return new AFi1lSDK(new n(this, runnable, 1), this.AFInAppEventType.AFKeystoreWrapper(), this.AFInAppEventType.valueOf());
    }

    public /* synthetic */ void AFInAppEventParameterName(Runnable runnable) {
        try {
            if (AFInAppEventType(new AFh1oSDK())) {
                runnable.run();
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getMessage(), th2);
        }
    }

    public /* synthetic */ void values(AFi1lSDK aFi1lSDK, Runnable runnable) {
        AFd1pSDK AFInAppEventType = this.AFInAppEventType.AFInAppEventType();
        int valueOf = this.AFInAppEventType.valueOf().values.valueOf("appsFlyerCount", 0);
        boolean AFKeystoreWrapper = AFInAppEventType.AFKeystoreWrapper(AppsFlyerProperties.NEW_REFERRER_SENT);
        boolean z10 = aFi1lSDK.AFInAppEventType == AFi1bSDK.AFa1uSDK.NOT_STARTED;
        if (valueOf == 1) {
            if (z10 || AFKeystoreWrapper) {
                runnable.run();
            }
        }
    }

    public final boolean AFInAppEventType(AFa1pSDK aFa1pSDK) {
        int valueOf = this.AFInAppEventType.valueOf().values.valueOf("appsFlyerCount", 0);
        return (!this.AFInAppEventType.AFInAppEventType().AFKeystoreWrapper(AppsFlyerProperties.NEW_REFERRER_SENT) && valueOf == 1) || (valueOf == 1 && !(aFa1pSDK instanceof AFh1oSDK));
    }

    public final Runnable AFInAppEventType(AFi1lSDK aFi1lSDK, Runnable runnable) {
        return new p0(4, this, aFi1lSDK, runnable);
    }
}
