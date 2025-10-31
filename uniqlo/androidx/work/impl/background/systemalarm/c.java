package androidx.work.impl.background.systemalarm;

import a2.p;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.activity.n;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.d1;
import androidx.work.impl.background.systemalarm.d;
import g5.l;
import h5.r;
import h5.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import l5.b;
import l5.e;
import l5.h;
import n1.g;
import p5.s;
import q5.a0;
import q5.q;
import q5.u;
import ws.d0;
import ws.q1;

/* compiled from: DelayMetCommandHandler.java */
/* loaded from: classes.dex */
public final class c implements l5.d, a0.a {

    /* renamed from: w, reason: collision with root package name */
    public static final String f6028w = l.f("DelayMetCommandHandler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f6029a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6030b;

    /* renamed from: c, reason: collision with root package name */
    public final p5.l f6031c;

    /* renamed from: d, reason: collision with root package name */
    public final d f6032d;

    /* renamed from: e, reason: collision with root package name */
    public final e f6033e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f6034f;

    /* renamed from: i, reason: collision with root package name */
    public int f6035i;

    /* renamed from: p, reason: collision with root package name */
    public final s5.a f6036p;

    /* renamed from: q, reason: collision with root package name */
    public final Executor f6037q;

    /* renamed from: r, reason: collision with root package name */
    public PowerManager.WakeLock f6038r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f6039s;

    /* renamed from: t, reason: collision with root package name */
    public final w f6040t;
    public final d0 u;

    /* renamed from: v, reason: collision with root package name */
    public volatile q1 f6041v;

    public c(@NonNull Context context, int i10, @NonNull d dVar, @NonNull w wVar) {
        this.f6029a = context;
        this.f6030b = i10;
        this.f6032d = dVar;
        this.f6031c = wVar.f15558a;
        this.f6040t = wVar;
        n5.l lVar = dVar.f6047e.f15500j;
        s5.b bVar = dVar.f6044b;
        this.f6036p = bVar.c();
        this.f6037q = bVar.b();
        this.u = bVar.a();
        this.f6033e = new e(lVar);
        this.f6039s = false;
        this.f6035i = 0;
        this.f6034f = new Object();
    }

    public static void c(c cVar) {
        if (cVar.f6035i == 0) {
            cVar.f6035i = 1;
            l.d().a(f6028w, "onAllConstraintsMet for " + cVar.f6031c);
            if (cVar.f6032d.f6046d.f(cVar.f6040t, null)) {
                a0 a0Var = cVar.f6032d.f6045c;
                p5.l lVar = cVar.f6031c;
                synchronized (a0Var.f28106d) {
                    l.d().a(a0.f28102e, "Starting timer for " + lVar);
                    a0Var.a(lVar);
                    a0.b bVar = new a0.b(a0Var, lVar);
                    a0Var.f28104b.put(lVar, bVar);
                    a0Var.f28105c.put(lVar, cVar);
                    a0Var.f28103a.a(bVar, 600000L);
                }
                return;
            }
            cVar.e();
            return;
        }
        l.d().a(f6028w, "Already started work for " + cVar.f6031c);
    }

    public static void d(c cVar) {
        boolean z10;
        p5.l lVar = cVar.f6031c;
        String str = lVar.f27060a;
        int i10 = cVar.f6035i;
        String str2 = f6028w;
        if (i10 < 2) {
            cVar.f6035i = 2;
            l.d().a(str2, "Stopping work for WorkSpec " + str);
            String str3 = a.f6017f;
            Context context = cVar.f6029a;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_STOP_WORK");
            a.c(intent, lVar);
            int i11 = cVar.f6030b;
            d dVar = cVar.f6032d;
            d.b bVar = new d.b(i11, intent, dVar);
            Executor executor = cVar.f6037q;
            executor.execute(bVar);
            r rVar = dVar.f6046d;
            String str4 = lVar.f27060a;
            synchronized (rVar.f15527k) {
                if (rVar.c(str4) != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                l.d().a(str2, "WorkSpec " + str + " needs to be rescheduled");
                Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent2.setAction("ACTION_SCHEDULE_WORK");
                a.c(intent2, lVar);
                executor.execute(new d.b(i11, intent2, dVar));
                return;
            }
            l.d().a(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        l.d().a(str2, "Already stopped work for " + str);
    }

    @Override // q5.a0.a
    public final void a(@NonNull p5.l lVar) {
        l.d().a(f6028w, "Exceeded time limits on execution for " + lVar);
        ((q) this.f6036p).execute(new androidx.activity.l(this, 9));
    }

    @Override // l5.d
    public final void b(@NonNull s sVar, @NonNull l5.b bVar) {
        boolean z10 = bVar instanceof b.a;
        s5.a aVar = this.f6036p;
        if (z10) {
            ((q) aVar).execute(new g(this, 8));
        } else {
            ((q) aVar).execute(new d1(this, 11));
        }
    }

    public final void e() {
        synchronized (this.f6034f) {
            if (this.f6041v != null) {
                this.f6041v.cancel((CancellationException) null);
            }
            this.f6032d.f6045c.a(this.f6031c);
            PowerManager.WakeLock wakeLock = this.f6038r;
            if (wakeLock != null && wakeLock.isHeld()) {
                l.d().a(f6028w, "Releasing wakelock " + this.f6038r + "for WorkSpec " + this.f6031c);
                this.f6038r.release();
            }
        }
    }

    public final void f() {
        String str = this.f6031c.f27060a;
        Context context = this.f6029a;
        StringBuilder m4 = p.m(str, " (");
        m4.append(this.f6030b);
        m4.append(")");
        this.f6038r = u.a(context, m4.toString());
        l d5 = l.d();
        String str2 = f6028w;
        d5.a(str2, "Acquiring wakelock " + this.f6038r + "for WorkSpec " + str);
        this.f6038r.acquire();
        s t7 = this.f6032d.f6047e.f15494c.u().t(str);
        if (t7 == null) {
            ((q) this.f6036p).execute(new androidx.activity.e(this, 12));
            return;
        }
        boolean b9 = t7.b();
        this.f6039s = b9;
        if (!b9) {
            l.d().a(str2, "No constraints for " + str);
            ((q) this.f6036p).execute(new n(this, 5));
            return;
        }
        this.f6041v = h.a(this.f6033e, t7, this.u, this);
    }

    public final void g(boolean z10) {
        l d5 = l.d();
        StringBuilder sb2 = new StringBuilder("onExecuted ");
        p5.l lVar = this.f6031c;
        sb2.append(lVar);
        sb2.append(", ");
        sb2.append(z10);
        d5.a(f6028w, sb2.toString());
        e();
        int i10 = this.f6030b;
        d dVar = this.f6032d;
        Executor executor = this.f6037q;
        Context context = this.f6029a;
        if (z10) {
            String str = a.f6017f;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            a.c(intent, lVar);
            executor.execute(new d.b(i10, intent, dVar));
        }
        if (this.f6039s) {
            String str2 = a.f6017f;
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            executor.execute(new d.b(i10, intent2, dVar));
        }
    }
}
