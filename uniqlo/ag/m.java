package ag;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import hq.a;
import qf.p;
import rh.a;

/* compiled from: DisplayCallbacksImpl.java */
/* loaded from: classes2.dex */
public final class m implements qf.p {

    /* renamed from: a, reason: collision with root package name */
    public final t f921a;

    /* renamed from: b, reason: collision with root package name */
    public final dg.a f922b;

    /* renamed from: c, reason: collision with root package name */
    public final s0 f923c;

    /* renamed from: d, reason: collision with root package name */
    public final q0 f924d;

    /* renamed from: e, reason: collision with root package name */
    public final eg.n f925e;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f926f;

    /* renamed from: g, reason: collision with root package name */
    public final h f927g;
    public final eg.i h;

    /* renamed from: i, reason: collision with root package name */
    public final String f928i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f929j = false;

    public m(t tVar, dg.a aVar, s0 s0Var, q0 q0Var, eg.n nVar, g0 g0Var, h hVar, eg.i iVar, String str) {
        this.f921a = tVar;
        this.f922b = aVar;
        this.f923c = s0Var;
        this.f924d = q0Var;
        this.f925e = nVar;
        this.f926f = g0Var;
        this.f927g = hVar;
        this.h = iVar;
        this.f928i = str;
    }

    public static <T> Task<T> e(bq.i<T> iVar, bq.p pVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a1.d dVar = new a1.d(taskCompletionSource, 1);
        iVar.getClass();
        mq.p pVar2 = new mq.p(new mq.q(iVar, dVar, hq.a.f16138d).h(new mq.i(new l7.l(taskCompletionSource, 4))), new a1.b(taskCompletionSource, 7));
        if (pVar != null) {
            new mq.r(pVar2, pVar).a(new mq.b());
            return taskCompletionSource.getTask();
        }
        throw new NullPointerException("scheduler is null");
    }

    public final Task<Void> a(p.b bVar) {
        if (this.f927g.a()) {
            mp.t.z("Attempting to record: render error to metrics logger");
            return e(d().c(new kq.c(new i2.c(6, this, bVar))).c(new kq.c(new a1.b(this, 8))).f(), this.f923c.f952a);
        }
        c("render error to metrics logger");
        return new TaskCompletionSource().getTask();
    }

    public final Task<Void> b() {
        if (this.f927g.a() && !this.f929j) {
            mp.t.z("Attempting to record: message impression to metrics logger");
            return e(d().c(new kq.c(new a1.d(this, 14))).c(new kq.c(new a1.b(this, 8))).f(), this.f923c.f952a);
        }
        c("message impression to metrics logger");
        return new TaskCompletionSource().getTask();
    }

    public final void c(String str) {
        if (this.h.f12938b.f12926c) {
            mp.t.z(String.format("Not recording: %s. Reason: Message is test message", str));
        } else if (!this.f927g.a()) {
            mp.t.z(String.format("Not recording: %s. Reason: Data collection is disabled", str));
        } else {
            mp.t.z(String.format("Not recording: %s", str));
        }
    }

    public final bq.b d() {
        String str = this.h.f12938b.f12924a;
        mp.t.z("Attempting to record message impression in impression store for id: " + str);
        a.b J = rh.a.J();
        long a10 = this.f922b.a();
        J.s();
        rh.a.H((rh.a) J.f10483b, a10);
        J.s();
        rh.a.G((rh.a) J.f10483b, str);
        rh.a q10 = J.q();
        t tVar = this.f921a;
        mq.g gVar = new mq.g(tVar.a().b(t.f954c), new i2.d(10, tVar, q10));
        a2.b bVar = new a2.b(0);
        a.b bVar2 = hq.a.f16137c;
        kq.f fVar = new kq.f(gVar, bVar, bVar2);
        a2.d dVar = new a2.d(17);
        a.c cVar = hq.a.f16138d;
        kq.f fVar2 = new kq.f(fVar, cVar, dVar);
        if (this.f928i.equals("ON_FOREGROUND")) {
            q0 q0Var = this.f924d;
            return new kq.e(new kq.f(new kq.f(new mq.g(q0Var.a().b(q0.f942d), new p0(q0Var, this.f925e)), new l(0), bVar2), cVar, new a2.k(16))).c(fVar2);
        }
        return fVar2;
    }

    public final Task<Void> f(p.a aVar) {
        if (this.f927g.a()) {
            mp.t.z("Attempting to record: message dismissal to metrics logger");
            kq.c cVar = new kq.c(new i2.d(9, this, aVar));
            if (!this.f929j) {
                b();
            }
            return e(cVar.f(), this.f923c.f952a);
        }
        c("message dismissal to metrics logger");
        return new TaskCompletionSource().getTask();
    }
}
