package o5;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;

/* compiled from: SystemForegroundService.java */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25586a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Notification f25587b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f25588c;

    public c(SystemForegroundService systemForegroundService, int i10, Notification notification) {
        this.f25588c = systemForegroundService;
        this.f25586a = i10;
        this.f25587b = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25588c.f6070e.notify(this.f25586a, this.f25587b);
    }
}
