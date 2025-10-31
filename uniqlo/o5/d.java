package o5;

import androidx.work.impl.foreground.SystemForegroundService;

/* compiled from: SystemForegroundService.java */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f25590b;

    public d(SystemForegroundService systemForegroundService, int i10) {
        this.f25590b = systemForegroundService;
        this.f25589a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25590b.f6070e.cancel(this.f25589a);
    }
}
