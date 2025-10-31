package a1;

import ag.g0;
import ag.i;
import ag.l0;
import ag.t;
import ag.v;
import ag.z;
import an.o1;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import androidx.credentials.playservices.HiddenActivity;
import androidx.fragment.app.n0;
import androidx.media3.common.p;
import androidx.media3.exoplayer.source.l;
import bq.m;
import bq.n;
import cl.b0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.m0;
import d2.j;
import fg.a;
import fo.h2;
import h2.b1;
import h2.d0;
import ha.c;
import hq.a;
import hr.h;
import io.objectbox.query.Query;
import ir.a;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.p;
import ma.a;
import mq.c;
import mq.u;
import net.cachapa.expandablelayout.ExpandableLayout;
import pm.o;
import q8.r;
import qf.a;
import qh.c;
import wl.i1;
import wq.q;
import wq.s;
import xl.t0;
import xp.d;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements OnFailureListener, j.b, j.a, l.a, wq.l, s, n0, a.InterfaceC0310a, p.a, we.b, a.InterfaceC0183a, Continuation, fq.a, fq.c, ExpandableLayout.b, gp.k, fq.b, OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f126a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f127b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f126a = i10;
        this.f127b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, q8.p] */
    @Override // wq.l
    public void a(final h.a emitter) {
        int i10 = this.f126a;
        Object obj = this.f127b;
        switch (i10) {
            case 5:
                final r this$0 = (r) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final ?? r02 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: q8.p
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        wq.k emitter2 = emitter;
                        Intrinsics.checkNotNullParameter(emitter2, "$emitter");
                        r this$02 = this$0;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        if (Intrinsics.a(str, "logged in")) {
                            h.a aVar = (h.a) emitter2;
                            if (!aVar.a()) {
                                aVar.b(Boolean.valueOf(this$02.c()));
                            }
                        }
                    }
                };
                this$0.f28258b.registerOnSharedPreferenceChangeListener(r02);
                emitter.b(Boolean.valueOf(this$0.c()));
                zq.b.set(emitter, new zq.a(new yq.d() { // from class: q8.q
                    @Override // yq.d
                    public final void cancel() {
                        r this$02 = r.this;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        SharedPreferences.OnSharedPreferenceChangeListener listener = r02;
                        Intrinsics.checkNotNullParameter(listener, "$listener");
                        this$02.f28258b.unregisterOnSharedPreferenceChangeListener(listener);
                    }
                }));
                return;
            default:
                Query query = (Query) obj;
                query.h();
                xp.a aVar = new xp.a() { // from class: zp.a
                    @Override // xp.a
                    public final void b(Object obj2) {
                        List list = (List) obj2;
                        h.a aVar2 = (h.a) emitter;
                        if (!aVar2.a()) {
                            aVar2.b(list);
                        }
                    }
                };
                wp.d<T> dVar = query.f17409c;
                final xp.d dVar2 = new xp.d(dVar, null, aVar);
                dVar.b(aVar, null);
                dVar.c(aVar);
                zq.b.set(emitter, new zq.a(new yq.d() { // from class: zp.b
                    @Override // yq.d
                    public final void cancel() {
                        ((d) dVar2).a();
                    }
                }));
                return;
        }
    }

    @Override // fq.b
    public void accept(Object obj) {
        String H;
        int i10 = this.f126a;
        Object obj2 = this.f127b;
        switch (i10) {
            case 0:
                ((ag.e) obj2).f869d = (rh.e) obj;
                return;
            case 1:
                ((TaskCompletionSource) obj2).setResult(obj);
                return;
            case 2:
                t tVar = (t) obj2;
                rh.b bVar = t.f954c;
                tVar.getClass();
                tVar.f956b = mq.d.f23617a;
                return;
            case 3:
                t tVar2 = ((z) obj2).f980g;
                tVar2.getClass();
                HashSet hashSet = new HashSet();
                for (qh.c cVar : ((rh.e) obj).J()) {
                    if (cVar.K().equals(c.EnumC0386c.VANILLA_PAYLOAD)) {
                        H = cVar.N().H();
                    } else {
                        H = cVar.I().H();
                    }
                    hashSet.add(H);
                }
                mp.t.z("Potential impressions to clear: " + hashSet.toString());
                new mq.g(tVar2.a().b(t.f954c), new i2.d(11, tVar2, hashSet)).d();
                return;
            default:
                qh.c cVar2 = (qh.c) obj2;
                Boolean bool = (Boolean) obj;
                if (cVar2.K().equals(c.EnumC0386c.VANILLA_PAYLOAD)) {
                    mp.t.E(String.format("Already impressed campaign %s ? : %s", cVar2.N().I(), bool));
                    return;
                } else {
                    if (cVar2.K().equals(c.EnumC0386c.EXPERIMENTAL_PAYLOAD)) {
                        mp.t.E(String.format("Already impressed experiment %s ? : %s", cVar2.I().I(), bool));
                        return;
                    }
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // la.p.a, fq.c, ba.g
    public Object apply(Object obj) {
        String H;
        m mVar;
        n fVar;
        int i10 = this.f126a;
        Object obj2 = this.f127b;
        switch (i10) {
            case 10:
                p pVar = (p) obj2;
                Cursor cursor = (Cursor) obj;
                ba.c cVar = p.f22380f;
                pVar.getClass();
                while (cursor.moveToNext()) {
                    pVar.a(cursor.getInt(0), c.a.MAX_RETRIES_REACHED, cursor.getString(1));
                }
                return null;
            default:
                z zVar = (z) obj2;
                qh.c cVar2 = (qh.c) obj;
                zVar.getClass();
                if (cVar2.J()) {
                    return bq.i.e(cVar2);
                }
                t tVar = zVar.f980g;
                tVar.getClass();
                if (cVar2.K().equals(c.EnumC0386c.VANILLA_PAYLOAD)) {
                    H = cVar2.N().H();
                } else {
                    H = cVar2.I().H();
                }
                int i11 = 18;
                mq.n nVar = new mq.n(tVar.a(), new a2.c(i11));
                a2.d dVar = new a2.d(i11);
                if (nVar instanceof iq.d) {
                    mVar = ((iq.d) nVar).a();
                } else {
                    mVar = new u(nVar);
                }
                mVar.getClass();
                int i12 = bq.e.f6943a;
                aj.t.g0(a.e.API_PRIORITY_OTHER, "maxConcurrency");
                aj.t.g0(i12, "bufferSize");
                if (mVar instanceof iq.h) {
                    Object call = ((iq.h) mVar).call();
                    if (call == null) {
                        fVar = nq.d.f25440a;
                    } else {
                        fVar = new nq.m(dVar, call);
                    }
                } else {
                    fVar = new nq.f(mVar, dVar, i12);
                }
                a2.j jVar = new a2.j(i11);
                fVar.getClass();
                nq.k kVar = new nq.k(fVar, jVar);
                if (H != null) {
                    oq.a aVar = new oq.a(new nq.c(kVar, new a.e(H)), new v(2));
                    Boolean bool = Boolean.FALSE;
                    if (bool != null) {
                        return new mq.n(new mq.f(new oq.b(new oq.d(aVar, new a.g(new oq.c(bool))), new d(cVar2, 4)), new a2.k(19)), new b(cVar2, 10));
                    }
                    throw new NullPointerException("value is null");
                }
                throw new NullPointerException("element is null");
        }
    }

    @Override // we.b
    public void b(we.a aVar) {
        te.a aVar2 = (te.a) this.f127b;
        synchronized (aVar2) {
            if (aVar2.f31683c instanceof we.c) {
                aVar2.f31684d.add(aVar);
            }
            aVar2.f31683c.b(aVar);
        }
    }

    @Override // net.cachapa.expandablelayout.ExpandableLayout.b
    public void c(int i10, float f10) {
        boolean z10;
        o this$0 = (o) this.f127b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Float f11 = this$0.f27701v;
        if (i10 == 1 ? !(f11 == null || f11.floatValue() <= f10) : !(i10 != 2 || f11 == null || f11.floatValue() >= f10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this$0.f27701v = Float.valueOf(f10);
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            this$0.f27701v = null;
                            this$0.f27694f.c(o1.f1589a);
                            return;
                        }
                        return;
                    }
                    this$0.f27693e.c(o1.f1589a);
                    return;
                }
                this$0.f27695i.c(o1.f1589a);
                return;
            }
            this$0.f27701v = null;
            this$0.f27696p.c(o1.f1589a);
        }
    }

    @Override // gp.k
    public void d(gp.i item, View view) {
        fo.s sVar;
        h2 this$0 = (h2) this.f127b;
        int i10 = h2.f14091f;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        if (item instanceof fo.s) {
            sVar = (fo.s) item;
        } else {
            sVar = null;
        }
        if (sVar != null) {
            i1 i1Var = this$0.f14092d;
            i1Var.getClass();
            t0 item2 = sVar.f14217d;
            Intrinsics.checkNotNullParameter(item2, "item");
            int indexOf = i1Var.f34551g1.indexOf(item2);
            if (indexOf != -1) {
                i1Var.f34575l1.s(item2);
                i1Var.f34589o1 = item2.f36118c;
                i1Var.r1 = Integer.valueOf(indexOf);
                i1Var.updateStatus();
                i1Var.R1();
            }
            i1Var.S1();
        }
    }

    @Override // androidx.fragment.app.n0
    public void e(Bundle bundle, String str) {
        Function0 function0 = (Function0) this.f127b;
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(bundle, "<anonymous parameter 1>");
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // ma.a.InterfaceC0310a
    public Object execute() {
        return Integer.valueOf(((la.d) this.f127b).b());
    }

    @Override // fg.a.InterfaceC0183a
    public void f(fg.b bVar) {
        switch (this.f126a) {
            case 12:
                ue.b bVar2 = (ue.b) this.f127b;
                bVar2.getClass();
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
                }
                bVar2.f32497b.set((ue.a) bVar.get());
                return;
            default:
                l0 l0Var = (l0) this.f127b;
                l0Var.getClass();
                l0Var.f917a = bVar.get();
                return;
        }
    }

    @Override // wq.s
    public void h(final a.C0246a emitter) {
        final s8.e this$0 = (s8.e) this.f127b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this$0.f30574a.a().addOnCompleteListener(new OnCompleteListener() { // from class: s8.d
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                q emitter2 = emitter;
                Intrinsics.checkNotNullParameter(emitter2, "$emitter");
                e this$02 = this$0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(task, "task");
                if (task.isSuccessful()) {
                    ((a.C0246a) emitter2).c(this$02.a());
                    return;
                }
                if (System.currentTimeMillis() - this$02.f30574a.d().f6806a < 86400000) {
                    ((a.C0246a) emitter2).c(this$02.a());
                } else {
                    Exception exception = task.getException();
                    if (exception != null) {
                        this$02.f30576c.c(exception);
                    }
                }
            }
        });
    }

    @Override // d2.j.b
    public void i(Object obj, androidx.media3.common.h hVar) {
        d0 d0Var = (d0) this.f127b;
        int i10 = d0.f15183l0;
        d0Var.getClass();
        ((p.c) obj).z(new p.b(hVar));
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        int i10 = this.f126a;
        Object obj2 = this.f127b;
        switch (i10) {
            case 2:
                int i11 = d0.f15183l0;
                ((p.c) obj).Y(((b1) obj2).f15151i.f33848d);
                return;
            default:
                ((p.c) obj).u((c2.b) obj2);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task it) {
        int i10 = this.f126a;
        Object obj = this.f127b;
        switch (i10) {
            case 0:
                ((m0.a) obj).f10044b.trySetResult(null);
                return;
            default:
                dp.m this$0 = (dp.m) obj;
                int i11 = dp.m.X0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                b0 b0Var = this$0.P0;
                if (b0Var != null) {
                    b0Var.Z = false;
                    b0Var.T.V2(System.currentTimeMillis());
                    hj.a.b(this$0.z0(), "AppReview", "Display", "PromotingDialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                    hj.j.t(this$0.F0(), "app_review", "display_dialog", "promoting_dialog", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    vt.a.f33658a.f("Complete the in-app review's flow.", new Object[0]);
                    return;
                }
                Intrinsics.k("viewModel");
                throw null;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception e10) {
        String str;
        int i10 = this.f126a;
        Object obj = this.f127b;
        switch (i10) {
            case 0:
                HiddenActivity this$0 = (HiddenActivity) obj;
                int i11 = HiddenActivity.f3059c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(e10, "e");
                if ((e10 instanceof ApiException) && b1.a.f6384a.contains(Integer.valueOf(((ApiException) e10).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                ResultReceiver resultReceiver = this$0.f3060a;
                Intrinsics.c(resultReceiver);
                this$0.a(resultReceiver, str, "During get sign-in intent, failure response from one tap: " + e10.getMessage());
                return;
            default:
                c.a aVar = (c.a) ((bq.j) obj);
                aVar.b(e10);
                aVar.a();
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        if (r2 != false) goto L22;
     */
    @Override // fq.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean b9;
        ag.m mVar = (ag.m) this.f127b;
        final g0 g0Var = mVar.f926f;
        g0Var.getClass();
        final eg.i iVar = mVar.h;
        if (!iVar.f12938b.f12926c) {
            g0Var.f884c.getId().addOnSuccessListener(g0Var.f888g, new OnSuccessListener() { // from class: ag.c0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    g0 g0Var2 = g0.this;
                    g0Var2.getClass();
                    qf.j jVar = qf.j.IMPRESSION_EVENT_TYPE;
                    a.b a10 = g0Var2.a(iVar, (String) obj);
                    a10.s();
                    qf.a.H((qf.a) a10.f10483b, jVar);
                    ((a1.g) g0Var2.f882a).d(a10.q().p());
                }
            });
            int i10 = g0.a.f889a[iVar.f12937a.ordinal()];
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            Log.e("FIAM.Headless", "Unable to determine if impression should be counted as conversion.");
                            z10 = false;
                            g0Var.c(iVar, "fiam_impression", z10);
                        } else {
                            b9 = g0.b(((eg.h) iVar).f12936e);
                        }
                    } else {
                        b9 = g0.b(((eg.c) iVar).f12921g);
                    }
                } else {
                    b9 = g0.b(((eg.j) iVar).f12943g);
                }
                z10 = true ^ b9;
                g0Var.c(iVar, "fiam_impression", z10);
            } else {
                eg.f fVar = (eg.f) iVar;
                boolean z11 = !g0.b(fVar.f12930g);
                boolean z12 = !g0.b(fVar.h);
                if (z11) {
                }
                z10 = false;
                g0Var.c(iVar, "fiam_impression", z10);
            }
        }
        ag.i iVar2 = g0Var.f887f;
        for (i.e eVar : iVar2.f896e.values()) {
            eVar.getClass();
            iVar2.f892a.execute(new m2.a(10, eVar, iVar));
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        int i10 = this.f126a;
        Object obj = this.f127b;
        switch (i10) {
            case 13:
                ((Runnable) obj).run();
                return Tasks.forResult(null);
            default:
                ((com.google.firebase.messaging.n) obj).getClass();
                Bundle bundle = (Bundle) task.getResult(IOException.class);
                if (bundle != null) {
                    String string = bundle.getString("registration_id");
                    if (string != null || (string = bundle.getString("unregistered")) != null) {
                        return string;
                    }
                    String string2 = bundle.getString("error");
                    if (!"RST".equals(string2)) {
                        if (string2 != null) {
                            throw new IOException(string2);
                        }
                        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                        throw new IOException("SERVICE_NOT_AVAILABLE");
                    }
                    throw new IOException("INSTANCE_ID_RESET");
                }
                throw new IOException("SERVICE_NOT_AVAILABLE");
        }
    }
}
