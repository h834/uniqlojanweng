package i5;

import g5.r;
import h5.j0;
import h5.k0;
import h5.w;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TimeLimiter.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final r f16897a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final j0 f16898b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16899c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f16900d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f16901e;

    public d(@NotNull h5.c runnableScheduler, @NotNull k0 launcher) {
        Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.f16897a = runnableScheduler;
        this.f16898b = launcher;
        this.f16899c = millis;
        this.f16900d = new Object();
        this.f16901e = new LinkedHashMap();
    }

    public final void a(@NotNull w token) {
        Runnable runnable;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.f16900d) {
            runnable = (Runnable) this.f16901e.remove(token);
        }
        if (runnable != null) {
            this.f16897a.b(runnable);
        }
    }

    public final void b(@NotNull w token) {
        Intrinsics.checkNotNullParameter(token, "token");
        s1.a aVar = new s1.a(9, this, token);
        synchronized (this.f16900d) {
        }
        this.f16897a.a(aVar, this.f16899c);
    }
}
