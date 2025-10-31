package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.foreground.a;
import g5.l;
import h5.l0;
import java.util.UUID;

/* loaded from: classes.dex */
public class SystemForegroundService extends LifecycleService implements a.InterfaceC0060a {

    /* renamed from: f, reason: collision with root package name */
    public static final String f6066f = l.f("SystemFgService");

    /* renamed from: b, reason: collision with root package name */
    public Handler f6067b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6068c;

    /* renamed from: d, reason: collision with root package name */
    public androidx.work.impl.foreground.a f6069d;

    /* renamed from: e, reason: collision with root package name */
    public NotificationManager f6070e;

    /* loaded from: classes.dex */
    public static class a {
        public static void a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static void a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                l d5 = l.d();
                String str = SystemForegroundService.f6066f;
                if (((l.a) d5).f14615c <= 5) {
                    Log.w(str, "Unable to start foreground service", e10);
                }
            }
        }
    }

    public final void a() {
        this.f6067b = new Handler(Looper.getMainLooper());
        this.f6070e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f6069d = aVar;
        if (aVar.f6080q != null) {
            l.d().b(androidx.work.impl.foreground.a.f6071r, "A callback already exists.");
        } else {
            aVar.f6080q = this;
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f6069d.f();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        boolean z10 = this.f6068c;
        String str = f6066f;
        if (z10) {
            l.d().e(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f6069d.f();
            a();
            this.f6068c = false;
        }
        if (intent != null) {
            androidx.work.impl.foreground.a aVar = this.f6069d;
            aVar.getClass();
            String action = intent.getAction();
            boolean equals = "ACTION_START_FOREGROUND".equals(action);
            String str2 = androidx.work.impl.foreground.a.f6071r;
            if (equals) {
                l.d().e(str2, "Started foreground service " + intent);
                aVar.f6073b.d(new o5.b(aVar, intent.getStringExtra("KEY_WORKSPEC_ID")));
                aVar.d(intent);
                return 3;
            }
            if ("ACTION_NOTIFY".equals(action)) {
                aVar.d(intent);
                return 3;
            }
            if ("ACTION_CANCEL_WORK".equals(action)) {
                l.d().e(str2, "Stopping foreground work for " + intent);
                String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
                if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
                    UUID fromString = UUID.fromString(stringExtra);
                    l0 l0Var = aVar.f6072a;
                    l0Var.getClass();
                    l0Var.f15495d.d(new q5.b(l0Var, fromString));
                    return 3;
                }
                return 3;
            }
            if ("ACTION_STOP_FOREGROUND".equals(action)) {
                l.d().e(str2, "Stopping foreground service");
                a.InterfaceC0060a interfaceC0060a = aVar.f6080q;
                if (interfaceC0060a != null) {
                    SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0060a;
                    systemForegroundService.f6068c = true;
                    l.d().a(str, "All commands completed.");
                    systemForegroundService.stopForeground(true);
                    systemForegroundService.stopSelf();
                    return 3;
                }
                return 3;
            }
            return 3;
        }
        return 3;
    }
}
