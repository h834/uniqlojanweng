package com.appsflyer.internal;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7841a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AFi1cSDK f7842b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f7843c;

    public /* synthetic */ n(AFi1cSDK aFi1cSDK, Runnable runnable, int i10) {
        this.f7841a = i10;
        this.f7842b = aFi1cSDK;
        this.f7843c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7841a;
        Runnable runnable = this.f7843c;
        AFi1cSDK aFi1cSDK = this.f7842b;
        switch (i10) {
            case 0:
                AFi1cSDK.b(aFi1cSDK, runnable);
                return;
            default:
                AFi1cSDK.e(aFi1cSDK, runnable);
                return;
        }
    }
}
