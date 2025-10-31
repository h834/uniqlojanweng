package com.appsflyer.internal;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7832a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7833b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f7832a = i10;
        this.f7833b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7832a;
        Object obj = this.f7833b;
        switch (i10) {
            case 0:
                AFd1wSDK.AFKeystoreWrapper((AFd1wSDK) obj);
                return;
            case 1:
                ((AFe1vSDK) obj).values();
                return;
            case 2:
                AFd1bSDK.b((AFd1bSDK) obj);
                return;
            default:
                ((AFj1vSDK) obj).registerClient();
                return;
        }
    }
}
