package com.appsflyer.internal;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7837a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7838b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f7837a = i10;
        this.f7838b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7837a;
        Object obj = this.f7838b;
        switch (i10) {
            case 0:
                AFd1wSDK.b((AFd1wSDK) obj);
                return;
            case 1:
                AFb1rSDK.a((AFb1rSDK) obj);
                return;
            default:
                AFj1vSDK.a((AFj1vSDK) obj);
                return;
        }
    }
}
