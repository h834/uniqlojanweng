package yb;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class h5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c5 f36986a;

    public h5(c5 c5Var) {
        this.f36986a = c5Var;
    }

    public final void a() {
        c5 c5Var = this.f36986a;
        c5Var.i();
        i1 g4 = c5Var.g();
        ((mp.t) c5Var.zzb()).getClass();
        if (g4.p(System.currentTimeMillis())) {
            c5Var.g().f36997v.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                c5Var.zzj().f37411w.a("Detected application was in foreground");
                ((mp.t) c5Var.zzb()).getClass();
                c(System.currentTimeMillis());
            }
        }
    }

    public final void b(long j10, boolean z10) {
        c5 c5Var = this.f36986a;
        c5Var.i();
        c5Var.s();
        if (c5Var.g().p(j10)) {
            c5Var.g().f36997v.a(true);
            c5Var.j().u();
        }
        c5Var.g().f37001z.b(j10);
        if (c5Var.g().f36997v.b()) {
            c(j10);
        }
    }

    public final void c(long j10) {
        c5 c5Var = this.f36986a;
        c5Var.i();
        if (!((d2) c5Var.f15764b).e()) {
            return;
        }
        c5Var.g().f37001z.b(j10);
        ((mp.t) c5Var.zzb()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        w0 zzj = c5Var.zzj();
        zzj.f37411w.b("Session started, time", Long.valueOf(elapsedRealtime));
        Long valueOf = Long.valueOf(j10 / 1000);
        c5Var.l().z("auto", "_sid", valueOf, j10);
        i1 g4 = c5Var.g();
        g4.A.b(valueOf.longValue());
        c5Var.g().f36997v.a(false);
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", valueOf.longValue());
        c5Var.l().x("auto", "_s", bundle, j10);
        String a10 = c5Var.g().F.a();
        if (!TextUtils.isEmpty(a10)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", a10);
            c5Var.l().x("auto", "_ssr", bundle2, j10);
        }
    }
}
