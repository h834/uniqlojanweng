package com.appsflyer.internal;

import android.hardware.SensorEvent;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7834a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7835b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7836c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f7834a = i10;
        this.f7835b = obj;
        this.f7836c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7834a;
        Object obj = this.f7836c;
        Object obj2 = this.f7835b;
        switch (i10) {
            case 0:
                AFd1wSDK.a((AFd1wSDK) obj2, (AFh1pSDK) obj);
                return;
            default:
                ((AFj1wSDK) obj2).AFInAppEventType((SensorEvent) obj);
                return;
        }
    }
}
