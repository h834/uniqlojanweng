package cc;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.x0;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.stats.zzb;
import com.google.android.gms.internal.stats.zzh;
import com.google.android.gms.internal.stats.zzi;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import mb.j;
import mb.l;
import mp.t;

/* compiled from: com.google.android.gms:play-services-stats@@17.0.1 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: n, reason: collision with root package name */
    public static final long f7326n = TimeUnit.DAYS.toMillis(366);

    /* renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f7327o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final Object f7328p = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f7329a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f7330b;

    /* renamed from: c, reason: collision with root package name */
    public int f7331c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f7332d;

    /* renamed from: e, reason: collision with root package name */
    public long f7333e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f7334f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7335g;
    public zzb h;

    /* renamed from: i, reason: collision with root package name */
    public final t f7336i;

    /* renamed from: j, reason: collision with root package name */
    public final String f7337j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f7338k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f7339l;

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f7340m;

    public a(@NonNull Context context, @NonNull String str) {
        boolean z10;
        boolean booleanValue;
        String str2;
        String packageName = context.getPackageName();
        this.f7329a = new Object();
        this.f7331c = 0;
        this.f7334f = new HashSet();
        this.f7335g = true;
        this.f7336i = t.f23564i0;
        this.f7338k = new HashMap();
        this.f7339l = new AtomicInteger(0);
        r.g("WakeLock: wakeLockName must not be empty", str);
        context.getApplicationContext();
        WorkSource workSource = null;
        this.h = null;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            if (str.length() != 0) {
                str2 = "*gcore*:".concat(str);
            } else {
                str2 = new String("*gcore*:");
            }
            this.f7337j = str2;
        } else {
            this.f7337j = str;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null) {
            this.f7330b = powerManager.newWakeLock(1, str);
            Method method = l.f23155a;
            synchronized (l.class) {
                Boolean bool = l.f23159e;
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else {
                    if (j0.a.checkSelfPermission(context, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Boolean valueOf = Boolean.valueOf(z10);
                    l.f23159e = valueOf;
                    booleanValue = valueOf.booleanValue();
                }
            }
            if (booleanValue) {
                packageName = j.b(packageName) ? context.getPackageName() : packageName;
                if (context.getPackageManager() != null && packageName != null) {
                    try {
                        ApplicationInfo a10 = ob.c.a(context).a(0, packageName);
                        if (a10 == null) {
                            Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                        } else {
                            int i10 = a10.uid;
                            workSource = new WorkSource();
                            Method method2 = l.f23156b;
                            if (method2 != null) {
                                try {
                                    method2.invoke(workSource, Integer.valueOf(i10), packageName);
                                } catch (Exception e10) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                                }
                            } else {
                                Method method3 = l.f23155a;
                                if (method3 != null) {
                                    try {
                                        method3.invoke(workSource, Integer.valueOf(i10));
                                    } catch (Exception e11) {
                                        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
                                    }
                                }
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                    }
                }
                if (workSource != null) {
                    try {
                        this.f7330b.setWorkSource(workSource);
                    } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e12) {
                        Log.wtf("WakeLock", e12.toString());
                    }
                }
            }
            ScheduledExecutorService scheduledExecutorService = f7327o;
            if (scheduledExecutorService == null) {
                synchronized (f7328p) {
                    scheduledExecutorService = f7327o;
                    if (scheduledExecutorService == null) {
                        zzh.zza();
                        scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f7327o = scheduledExecutorService;
                    }
                }
            }
            this.f7340m = scheduledExecutorService;
            return;
        }
        StringBuilder sb2 = new StringBuilder(29);
        sb2.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new zzi(sb2.toString());
    }

    public final void a(long j10) {
        this.f7339l.incrementAndGet();
        long j11 = Long.MAX_VALUE;
        long max = Math.max(Math.min(Long.MAX_VALUE, f7326n), 1L);
        if (j10 > 0) {
            max = Math.min(j10, max);
        }
        synchronized (this.f7329a) {
            try {
                if (!b()) {
                    this.h = zzb.zza(false, null);
                    this.f7330b.acquire();
                    this.f7336i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f7331c++;
                if (this.f7335g) {
                    TextUtils.isEmpty(null);
                }
                b bVar = (b) this.f7338k.get(null);
                if (bVar == null) {
                    bVar = new b(0);
                    this.f7338k.put(null, bVar);
                }
                bVar.f7341a++;
                this.f7336i.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (Long.MAX_VALUE - elapsedRealtime > max) {
                    j11 = elapsedRealtime + max;
                }
                if (j11 > this.f7333e) {
                    this.f7333e = j11;
                    ScheduledFuture scheduledFuture = this.f7332d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f7332d = this.f7340m.schedule(new x0(this, 3), max, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f7329a) {
            if (this.f7331c > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public final void c() {
        if (this.f7339l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f7337j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f7329a) {
            try {
                if (this.f7335g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f7338k.containsKey(null)) {
                    b bVar = (b) this.f7338k.get(null);
                    if (bVar != null) {
                        int i10 = bVar.f7341a - 1;
                        bVar.f7341a = i10;
                        if (i10 == 0) {
                            this.f7338k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f7337j).concat(" counter does not exist"));
                }
                e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f7334f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    public final void e() {
        synchronized (this.f7329a) {
            if (!b()) {
                return;
            }
            if (this.f7335g) {
                int i10 = this.f7331c - 1;
                this.f7331c = i10;
                if (i10 > 0) {
                    return;
                }
            } else {
                this.f7331c = 0;
            }
            d();
            Iterator it = this.f7338k.values().iterator();
            while (it.hasNext()) {
                ((b) it.next()).f7341a = 0;
            }
            this.f7338k.clear();
            ScheduledFuture scheduledFuture = this.f7332d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f7332d = null;
                this.f7333e = 0L;
            }
            try {
                if (this.f7330b.isHeld()) {
                    try {
                        this.f7330b.release();
                        if (this.h != null) {
                            this.h = null;
                        }
                    } catch (RuntimeException e10) {
                        if (e10.getClass().equals(RuntimeException.class)) {
                            Log.e("WakeLock", String.valueOf(this.f7337j).concat(" failed to release!"), e10);
                            if (this.h != null) {
                                this.h = null;
                            }
                        } else {
                            throw e10;
                        }
                    }
                } else {
                    Log.e("WakeLock", String.valueOf(this.f7337j).concat(" should be held!"));
                }
            } catch (Throwable th2) {
                if (this.h != null) {
                    this.h = null;
                }
                throw th2;
            }
        }
    }
}
