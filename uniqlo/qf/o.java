package qf;

import ag.s0;
import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay;
import hq.a;
import java.util.concurrent.Executor;
import lq.w;

/* compiled from: FirebaseInAppMessaging.java */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final ag.j f28468a;

    /* renamed from: b, reason: collision with root package name */
    public final ag.i f28469b;

    /* renamed from: c, reason: collision with root package name */
    public final gg.c f28470c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f28471d = false;

    /* renamed from: e, reason: collision with root package name */
    public FirebaseInAppMessagingDisplay f28472e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o(ag.z zVar, gg.c cVar, ag.j jVar, ag.i iVar, @me.c Executor executor) {
        bq.e iVar2;
        bq.e eVar;
        bq.p pVar;
        bq.e bVar;
        this.f28470c = cVar;
        int i10 = 0;
        this.f28468a = jVar;
        this.f28469b = iVar;
        cVar.getId().addOnSuccessListener(executor, new a0.f());
        lq.v vVar = zVar.f982j.f852b;
        int i11 = bq.e.f6943a;
        eq.a<String> aVar = zVar.f974a;
        if (aVar != null) {
            if (vVar != null) {
                eq.a<String> aVar2 = zVar.f975b;
                if (aVar2 != null) {
                    lq.l lVar = new lq.l(new qt.a[]{aVar, vVar, aVar2});
                    a.f fVar = hq.a.f16135a;
                    int i12 = bq.e.f6943a;
                    aj.t.g0(3, "maxConcurrency");
                    aj.t.g0(i12, "bufferSize");
                    if (lVar instanceof iq.h) {
                        Object call = ((iq.h) lVar).call();
                        if (call == null) {
                            iVar2 = lq.g.f22788b;
                        } else {
                            eVar = new w.a(fVar, call);
                            ag.v vVar2 = new ag.v(i10);
                            eVar.getClass();
                            lq.d dVar = new lq.d(eVar, vVar2);
                            s0 s0Var = zVar.f979f;
                            pVar = s0Var.f952a;
                            if (pVar == null) {
                                aj.t.g0(i12, "bufferSize");
                                lq.q qVar = new lq.q(dVar, pVar, i12);
                                gl.i iVar3 = new gl.i(zVar, 10);
                                aj.t.g0(2, "prefetch");
                                if (qVar instanceof iq.h) {
                                    Object call2 = ((iq.h) qVar).call();
                                    if (call2 == null) {
                                        bVar = lq.g.f22788b;
                                    } else {
                                        bVar = new w.a(iVar3, call2);
                                    }
                                } else {
                                    bVar = new lq.b(qVar, iVar3, tq.d.IMMEDIATE);
                                }
                                bVar.getClass();
                                bq.p pVar2 = s0Var.f953b;
                                if (pVar2 != null) {
                                    aj.t.g0(i12, "bufferSize");
                                    lq.q qVar2 = new lq.q(bVar, pVar2, i12);
                                    a1.a aVar3 = new a1.a(this, i10);
                                    lq.o oVar = lq.o.INSTANCE;
                                    if (oVar != null) {
                                        qVar2.d(new rq.c(aVar3, oVar));
                                        return;
                                    }
                                    throw new NullPointerException("onSubscribe is null");
                                }
                                throw new NullPointerException("scheduler is null");
                            }
                            throw new NullPointerException("scheduler is null");
                        }
                    } else {
                        iVar2 = new lq.i(lVar, i12);
                    }
                    eVar = iVar2;
                    ag.v vVar22 = new ag.v(i10);
                    eVar.getClass();
                    lq.d dVar2 = new lq.d(eVar, vVar22);
                    s0 s0Var2 = zVar.f979f;
                    pVar = s0Var2.f952a;
                    if (pVar == null) {
                    }
                } else {
                    throw new NullPointerException("source3 is null");
                }
            } else {
                throw new NullPointerException("source2 is null");
            }
        } else {
            throw new NullPointerException("source1 is null");
        }
    }

    @NonNull
    public static o a() {
        return (o) fe.f.d().b(o.class);
    }

    public final void b(@NonNull Boolean bool) {
        this.f28471d = bool.booleanValue();
    }
}
