package ng;

import ac.g;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.a0;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.l;
import fe.f;
import fe.i;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: FirebasePerfEarly.java */
/* loaded from: classes2.dex */
public final class b {
    public b(f fVar, i iVar, Executor executor) {
        AppStartTrace appStartTrace;
        boolean z10;
        fVar.a();
        Context context = fVar.f13782a;
        pg.a e10 = pg.a.e();
        e10.getClass();
        pg.a.f27463d.f29678b = l.a(context);
        e10.f27467c.b(context);
        og.a a10 = og.a.a();
        synchronized (a10) {
            if (!a10.f25840x) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof Application) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(a10);
                    a10.f25840x = true;
                }
            }
        }
        d dVar = new d();
        synchronized (a10.f25832i) {
            a10.f25832i.add(dVar);
        }
        if (iVar != null) {
            if (AppStartTrace.G != null) {
                appStartTrace = AppStartTrace.G;
            } else {
                xg.d dVar2 = xg.d.A;
                g gVar = new g();
                if (AppStartTrace.G == null) {
                    synchronized (AppStartTrace.class) {
                        if (AppStartTrace.G == null) {
                            AppStartTrace.G = new AppStartTrace(dVar2, gVar, pg.a.e(), new ThreadPoolExecutor(0, 1, AppStartTrace.F + 10, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                        }
                    }
                }
                appStartTrace = AppStartTrace.G;
            }
            synchronized (appStartTrace) {
                if (!appStartTrace.f10070a) {
                    a0.f3683q.f3689f.a(appStartTrace);
                    Context applicationContext2 = context.getApplicationContext();
                    if (applicationContext2 instanceof Application) {
                        ((Application) applicationContext2).registerActivityLifecycleCallbacks(appStartTrace);
                        if (!appStartTrace.D && !AppStartTrace.e(applicationContext2)) {
                            z10 = false;
                            appStartTrace.D = z10;
                            appStartTrace.f10070a = true;
                            appStartTrace.f10075f = applicationContext2;
                        }
                        z10 = true;
                        appStartTrace.D = z10;
                        appStartTrace.f10070a = true;
                        appStartTrace.f10075f = applicationContext2;
                    }
                }
            }
            executor.execute(new AppStartTrace.b(appStartTrace));
        }
        SessionManager.getInstance().initializeGaugeCollection();
    }
}
