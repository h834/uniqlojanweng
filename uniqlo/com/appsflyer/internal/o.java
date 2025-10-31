package com.appsflyer.internal;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7844a;

    public /* synthetic */ o(int i10) {
        this.f7844a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7844a) {
            case 0:
                AFi1cSDK.f();
                return;
            default:
                int i10 = AlarmManagerSchedulerBroadcastReceiver.f8328a;
                return;
        }
    }
}
