package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import g5.l;
import h5.l0;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6013a = l.f("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        l.d().a(f6013a, "Received intent " + intent);
        try {
            l0 c10 = l0.c(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            c10.getClass();
            synchronized (l0.f15491m) {
                BroadcastReceiver.PendingResult pendingResult = c10.f15499i;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                c10.f15499i = goAsync;
                if (c10.h) {
                    goAsync.finish();
                    c10.f15499i = null;
                }
            }
        } catch (IllegalStateException e10) {
            l.d().c(f6013a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
