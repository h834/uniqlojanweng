package dt;

import bt.z;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f12371a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f12372b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f12373c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f12374d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f12375e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final e f12376f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final i f12377g;

    @NotNull
    public static final i h;

    static {
        String str;
        int i10 = z.f7011a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f12371a = str;
        f12372b = bt.h.b("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i11 = z.f7011a;
        if (i11 < 2) {
            i11 = 2;
        }
        f12373c = bt.h.c("kotlinx.coroutines.scheduler.core.pool.size", i11, 1, 0, 8);
        f12374d = bt.h.c("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f12375e = TimeUnit.SECONDS.toNanos(bt.h.b("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f12376f = e.f12364a;
        f12377g = new i(0);
        h = new i(1);
    }
}
