package com.appsflyer.internal;

import com.appsflyer.AppsFlyerConsent;

/* loaded from: classes.dex */
public final class AFd1oSDK {
    public AFd1vSDK AFInAppEventParameterName;
    public String AFInAppEventType;
    public AFc1cSDK AFKeystoreWrapper;
    public AFh1tSDK AFLogger;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7720d;

    /* renamed from: e, reason: collision with root package name */
    public AppsFlyerConsent f7721e;
    public AFe1mSDK unregisterClient;
    public String valueOf;
    public String values;

    public final boolean AFKeystoreWrapper() {
        return this.f7720d;
    }

    public final synchronized void values(AFe1mSDK aFe1mSDK) {
        this.unregisterClient = aFe1mSDK;
    }
}
