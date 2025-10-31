package wg;

import android.app.ActivityManager;
import android.content.Context;

/* compiled from: GaugeMetadataManager.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Runtime f34239a = Runtime.getRuntime();

    /* renamed from: b, reason: collision with root package name */
    public final ActivityManager f34240b;

    /* renamed from: c, reason: collision with root package name */
    public final ActivityManager.MemoryInfo f34241c;

    static {
        rg.a.d();
    }

    public b(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f34240b = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f34241c = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
    }
}
