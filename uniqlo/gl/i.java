package gl;

import ag.v0;
import ag.w;
import ag.x;
import ag.z;
import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.n0;
import androidx.media3.common.p;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.protobuf.w;
import d2.j;
import ha.c;
import hq.a;
import i2.b0;
import ir.a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.p;
import ma.a;
import mq.v;
import xe.j0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements OnCompleteListener, j.a, n0, wq.s, a.InterfaceC0310a, p.a, w0.d, ve.a, Continuation, fq.c, SuccessContinuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14884a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14885b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f14884a = i10;
        this.f14885b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // la.p.a, fq.c, ba.g
    public Object apply(Object obj) {
        boolean z10;
        int i10 = this.f14884a;
        int i11 = 1;
        int i12 = 0;
        Object obj2 = this.f14885b;
        switch (i10) {
            case 6:
                la.p pVar = (la.p) obj2;
                Cursor cursor = (Cursor) obj;
                ba.c cVar = la.p.f22380f;
                pVar.getClass();
                while (cursor.moveToNext()) {
                    pVar.a(cursor.getInt(0), c.a.MESSAGE_TOO_OLD, cursor.getString(1));
                }
                return null;
            default:
                final z zVar = (z) obj2;
                final String str = (String) obj;
                ag.e eVar = zVar.f976c;
                eVar.getClass();
                mq.i iVar = new mq.i(new r8.c(eVar, 2));
                mq.i a10 = eVar.f866a.a(rh.e.L());
                a1.d dVar = new a1.d(eVar, i12);
                a.c cVar2 = hq.a.f16138d;
                bq.i f10 = new mq.q(new mq.q(new mq.q(new mq.e(iVar.h(new mq.q(a10, dVar, cVar2)), new a1.c(eVar, 13)), cVar2, new a1.e(eVar, i12)), new w(i12), cVar2), cVar2, new x()).f(mq.d.f23617a);
                a1.b bVar = new a1.b(zVar, i12);
                final a1.d dVar2 = new a1.d(zVar, 15);
                final i2.g gVar = new i2.g(6, zVar, str);
                final a2.k kVar = new a2.k(17);
                fq.c cVar3 = new fq.c() { // from class: ag.y
                    @Override // fq.c, ba.g
                    public final Object apply(Object obj3) {
                        z zVar2 = z.this;
                        zVar2.getClass();
                        w.e J = ((rh.e) obj3).J();
                        int i13 = bq.e.f6943a;
                        if (J != null) {
                            lq.h hVar = new lq.h(new lq.m(J), new a1.c(zVar2, 14));
                            String str2 = str;
                            lq.p pVar2 = new lq.p(new lq.y(new lq.h(hVar, new a1.b(str2, 9)).b(dVar2).b(gVar).b(kVar)).d(), new a.h(new w2.b(6)));
                            int i14 = bq.e.f6943a;
                            aj.t.g0(i14, "bufferSize");
                            return new mq.h(new lq.f(new lq.k(pVar2, i14)), new i2.y(3, zVar2, str2));
                        }
                        throw new NullPointerException("source is null");
                    }
                };
                bq.i f11 = new mq.q(zVar.f980g.a(), cVar2, new a2.b(i11)).b(rh.b.I()).f(bq.i.e(rh.b.I()));
                gg.c cVar4 = zVar.f985m;
                Task<String> id2 = cVar4.getId();
                int i13 = 8;
                Executor executor = zVar.f987o;
                v vVar = new v(new a.C0220a(new a2.d(19)), new bq.l[]{new mq.c(new i2.g(i13, id2, executor)), new mq.c(new i2.g(i13, cVar4.a(), executor))});
                bq.p pVar2 = zVar.f979f.f952a;
                if (pVar2 != null) {
                    i2.g gVar2 = new i2.g(7, zVar, new mq.o(vVar, pVar2));
                    v0 v0Var = zVar.f983k;
                    if (v0Var.f966c) {
                        z10 = str.equals("ON_FOREGROUND");
                    } else {
                        z10 = v0Var.f965b;
                    }
                    if (z10) {
                        mp.t.E(String.format("Forcing fetch from service rather than cache. Test Device: %s | App Fresh Install: %s", Boolean.valueOf(v0Var.f965b), Boolean.valueOf(v0Var.f966c)));
                        mq.h hVar = new mq.h(new mq.h(f11, gVar2), cVar3);
                        if (hVar instanceof iq.b) {
                            return ((iq.b) hVar).d();
                        }
                        return new mq.t(hVar);
                    }
                    mp.t.z("Attempting to fetch campaigns using cache");
                    mq.h hVar2 = new mq.h(f10.h(new mq.q(new mq.h(f11, gVar2), bVar, cVar2)), cVar3);
                    if (hVar2 instanceof iq.b) {
                        return ((iq.b) hVar2).d();
                    }
                    return new mq.t(hVar2);
                }
                throw new NullPointerException("scheduler is null");
        }
    }

    @Override // ve.a
    public void c(Bundle bundle) {
        ((te.a) this.f14885b).f31682b.c(bundle);
    }

    @Override // androidx.fragment.app.n0
    public void e(Bundle bundle, String str) {
        Function0 function0 = (Function0) this.f14885b;
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(bundle, "<anonymous parameter 1>");
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // ma.a.InterfaceC0310a
    public Object execute() {
        ((ka.h) this.f14885b).f20774i.h();
        return null;
    }

    @Override // wq.s
    public void h(final a.C0246a emitter) {
        final h9.e this$0 = (h9.e) this.f14885b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this$0.f15643a.f995f.a(3600L).onSuccessTask(se.l.INSTANCE, new a2.k(22)).addOnCompleteListener(new OnCompleteListener() { // from class: h9.d
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                boolean z10;
                k9.t tVar;
                e this$02 = e.this;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                wq.q emitter2 = emitter;
                Intrinsics.checkNotNullParameter(emitter2, "$emitter");
                Intrinsics.checkNotNullParameter(task, "task");
                if (task.isSuccessful()) {
                    this$02.f15643a.a();
                    ah.d dVar = this$02.f15643a;
                    String g4 = dVar.g("pay_promotion_data");
                    Intrinsics.checkNotNullExpressionValue(g4, "getString(...)");
                    boolean c10 = dVar.c("pay_maintenance_enabled");
                    boolean c11 = dVar.c("uniqlopay_dpay_registration_enabled");
                    if (g4.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        tVar = null;
                    } else {
                        tVar = (k9.t) new jh.h().d(k9.t.class, g4);
                    }
                    ((a.C0246a) emitter2).c(new k9.u(tVar, c10, c11));
                    return;
                }
                a.C0246a c0246a = (a.C0246a) emitter2;
                if (!c0246a.a()) {
                    c0246a.b(new IllegalStateException("Fetching remote config not successful"));
                }
            }
        });
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        int i10 = this.f14884a;
        Object obj2 = this.f14885b;
        switch (i10) {
            case 0:
                ((p.c) obj).P((androidx.media3.common.l) obj2);
                return;
            default:
                ((p.c) obj).a0((androidx.media3.common.f) obj2);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task request) {
        int i10 = this.f14884a;
        Object obj = this.f14885b;
        switch (i10) {
            case 0:
                tr.c result = (tr.c) obj;
                Intrinsics.checkNotNullParameter(result, "$result");
                Intrinsics.checkNotNullParameter(request, "task");
                if (!request.isSuccessful()) {
                    Exception exception = request.getException();
                    if (exception != null) {
                        result.onError(exception);
                        return;
                    }
                    return;
                }
                String str = (String) request.getResult();
                if (str != null) {
                    result.onSuccess(str);
                    return;
                }
                return;
            default:
                dp.m this$0 = (dp.m) obj;
                int i11 = dp.m.X0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(request, "request");
                if (request.isSuccessful()) {
                    this$0.T0 = (sd.a) request.getResult();
                    return;
                } else {
                    vt.a.f33658a.g("Failed the in-app review's request.", new Object[0]);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        CountDownLatch countDownLatch = (CountDownLatch) this.f14885b;
        ExecutorService executorService = j0.f35596a;
        countDownLatch.countDown();
        return null;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        ah.d dVar = (ah.d) this.f14885b;
        Task<bh.c> b9 = dVar.f992c.b();
        Task<bh.c> b10 = dVar.f993d.b();
        return Tasks.whenAllComplete((Task<?>[]) new Task[]{b9, b10}).continueWithTask(dVar.f991b, new b0(4, dVar, b9, b10));
    }
}
