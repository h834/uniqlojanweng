package androidx.work.impl.foreground;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* compiled from: SystemForegroundService.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6081a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Notification f6082b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6083c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f6084d;

    public b(SystemForegroundService systemForegroundService, int i10, Notification notification, int i11) {
        this.f6084d = systemForegroundService;
        this.f6081a = i10;
        this.f6082b = notification;
        this.f6083c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = Build.VERSION.SDK_INT;
        int i11 = this.f6083c;
        Notification notification = this.f6082b;
        int i12 = this.f6081a;
        SystemForegroundService systemForegroundService = this.f6084d;
        if (i10 >= 31) {
            SystemForegroundService.b.a(systemForegroundService, i12, notification, i11);
        } else if (i10 >= 29) {
            SystemForegroundService.a.a(systemForegroundService, i12, notification, i11);
        } else {
            systemForegroundService.startForeground(i12, notification);
        }
    }
}
