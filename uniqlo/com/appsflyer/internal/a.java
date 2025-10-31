package com.appsflyer.internal;

import com.appsflyer.internal.AFd1aSDK;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements AFd1aSDK.AFa1zSDK, AFf1aSDK {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AFb1rSDK f7827a;

    public /* synthetic */ a(AFb1rSDK aFb1rSDK) {
        this.f7827a = aFb1rSDK;
    }

    @Override // com.appsflyer.internal.AFd1aSDK.AFa1zSDK
    public final void onConfigurationChanged(boolean z10) {
        this.f7827a.AFInAppEventType(z10);
    }

    @Override // com.appsflyer.internal.AFf1aSDK
    public final void onRemoteConfigUpdateFinished(AFg1zSDK aFg1zSDK) {
        this.f7827a.AFInAppEventParameterName(aFg1zSDK);
    }
}
