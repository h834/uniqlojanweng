package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class g0 implements d.a, d.b {

    /* renamed from: b, reason: collision with root package name */
    public final a.f f8555b;

    /* renamed from: c, reason: collision with root package name */
    public final a f8556c;

    /* renamed from: d, reason: collision with root package name */
    public final x f8557d;

    /* renamed from: g, reason: collision with root package name */
    public final int f8560g;
    public final a1 h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f8561i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f8565m;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f8554a = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f8558e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f8559f = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f8562j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public fb.b f8563k = null;

    /* renamed from: l, reason: collision with root package name */
    public int f8564l = 0;

    public g0(f fVar, com.google.android.gms.common.api.c cVar) {
        this.f8565m = fVar;
        a.f zab = cVar.zab(fVar.f8544v.getLooper(), this);
        this.f8555b = zab;
        this.f8556c = cVar.getApiKey();
        this.f8557d = new x();
        this.f8560g = cVar.zaa();
        if (zab.requiresSignIn()) {
            this.h = cVar.zac(fVar.f8536e, fVar.f8544v);
        } else {
            this.h = null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final void H() {
        Looper myLooper = Looper.myLooper();
        f fVar = this.f8565m;
        if (myLooper == fVar.f8544v.getLooper()) {
            h();
        } else {
            fVar.f8544v.post(new eb.q(this, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fb.d a(fb.d[] dVarArr) {
        if (dVarArr != null && dVarArr.length != 0) {
            fb.d[] availableFeatures = this.f8555b.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new fb.d[0];
            }
            w.b bVar = new w.b(availableFeatures.length);
            for (fb.d dVar : availableFeatures) {
                bVar.put(dVar.f13679a, Long.valueOf(dVar.X()));
            }
            for (fb.d dVar2 : dVarArr) {
                Long l10 = (Long) bVar.getOrDefault(dVar2.f13679a, null);
                if (l10 == null || l10.longValue() < dVar2.X()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final void b(int i10) {
        Looper myLooper = Looper.myLooper();
        f fVar = this.f8565m;
        if (myLooper == fVar.f8544v.getLooper()) {
            i(i10);
        } else {
            fVar.f8544v.post(new d0(this, i10));
        }
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void c(@NonNull fb.b bVar) {
        p(bVar, null);
    }

    public final void d(fb.b bVar) {
        HashSet hashSet = this.f8558e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            m1 m1Var = (m1) it.next();
            if (com.google.android.gms.common.internal.p.a(bVar, fb.b.f13667e)) {
                this.f8555b.getEndpointPackageName();
            }
            m1Var.getClass();
            throw null;
        }
        hashSet.clear();
    }

    public final void e(Status status) {
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        f(status, null, false);
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z10) {
        boolean z11;
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        boolean z12 = false;
        if (status != null) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (runtimeException == null) {
            z12 = true;
        }
        if (z11 != z12) {
            Iterator it = this.f8554a.iterator();
            while (it.hasNext()) {
                l1 l1Var = (l1) it.next();
                if (!z10 || l1Var.f8589a == 2) {
                    if (status != null) {
                        l1Var.a(status);
                    } else {
                        l1Var.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void g() {
        LinkedList linkedList = this.f8554a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            l1 l1Var = (l1) arrayList.get(i10);
            if (this.f8555b.isConnected()) {
                if (k(l1Var)) {
                    linkedList.remove(l1Var);
                }
            } else {
                return;
            }
        }
    }

    public final void h() {
        a.f fVar = this.f8555b;
        f fVar2 = this.f8565m;
        com.google.android.gms.common.internal.r.d(fVar2.f8544v);
        this.f8563k = null;
        d(fb.b.f13667e);
        if (this.f8561i) {
            zau zauVar = fVar2.f8544v;
            a aVar = this.f8556c;
            zauVar.removeMessages(11, aVar);
            fVar2.f8544v.removeMessages(9, aVar);
            this.f8561i = false;
        }
        Iterator it = this.f8559f.values().iterator();
        while (it.hasNext()) {
            r0 r0Var = (r0) it.next();
            if (a(r0Var.f8623a.f8591b) != null) {
                it.remove();
            } else {
                try {
                    n nVar = r0Var.f8623a;
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                    ((t0) nVar).f8639e.f8603a.accept(fVar, taskCompletionSource);
                } catch (DeadObjectException unused) {
                    b(3);
                    fVar.disconnect("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        g();
        j();
    }

    public final void i(int i10) {
        f fVar = this.f8565m;
        com.google.android.gms.common.internal.r.d(fVar.f8544v);
        this.f8563k = null;
        this.f8561i = true;
        String lastDisconnectMessage = this.f8555b.getLastDisconnectMessage();
        x xVar = this.f8557d;
        xVar.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(lastDisconnectMessage);
        }
        xVar.a(new Status(20, sb2.toString(), null, null), true);
        zau zauVar = fVar.f8544v;
        a aVar = this.f8556c;
        zauVar.sendMessageDelayed(Message.obtain(zauVar, 9, aVar), 5000L);
        zau zauVar2 = fVar.f8544v;
        zauVar2.sendMessageDelayed(Message.obtain(zauVar2, 11, aVar), 120000L);
        fVar.f8538i.f8723a.clear();
        Iterator it = this.f8559f.values().iterator();
        while (it.hasNext()) {
            ((r0) it.next()).f8625c.run();
        }
    }

    public final void j() {
        f fVar = this.f8565m;
        zau zauVar = fVar.f8544v;
        a aVar = this.f8556c;
        zauVar.removeMessages(12, aVar);
        zau zauVar2 = fVar.f8544v;
        zauVar2.sendMessageDelayed(zauVar2.obtainMessage(12, aVar), fVar.f8532a);
    }

    public final boolean k(l1 l1Var) {
        if (!(l1Var instanceof m0)) {
            a.f fVar = this.f8555b;
            l1Var.d(this.f8557d, fVar.requiresSignIn());
            try {
                l1Var.c(this);
            } catch (DeadObjectException unused) {
                b(1);
                fVar.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        m0 m0Var = (m0) l1Var;
        fb.d a10 = a(m0Var.g(this));
        if (a10 == null) {
            a.f fVar2 = this.f8555b;
            l1Var.d(this.f8557d, fVar2.requiresSignIn());
            try {
                l1Var.c(this);
            } catch (DeadObjectException unused2) {
                b(1);
                fVar2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Log.w("GoogleApiManager", this.f8555b.getClass().getName() + " could not execute call because it requires feature (" + a10.f13679a + ", " + a10.X() + ").");
        if (this.f8565m.f8545w && m0Var.f(this)) {
            h0 h0Var = new h0(this.f8556c, a10);
            int indexOf = this.f8562j.indexOf(h0Var);
            if (indexOf >= 0) {
                h0 h0Var2 = (h0) this.f8562j.get(indexOf);
                this.f8565m.f8544v.removeMessages(15, h0Var2);
                zau zauVar = this.f8565m.f8544v;
                zauVar.sendMessageDelayed(Message.obtain(zauVar, 15, h0Var2), 5000L);
                return false;
            }
            this.f8562j.add(h0Var);
            zau zauVar2 = this.f8565m.f8544v;
            zauVar2.sendMessageDelayed(Message.obtain(zauVar2, 15, h0Var), 5000L);
            zau zauVar3 = this.f8565m.f8544v;
            zauVar3.sendMessageDelayed(Message.obtain(zauVar3, 16, h0Var), 120000L);
            fb.b bVar = new fb.b(2, null);
            if (!l(bVar)) {
                this.f8565m.c(bVar, this.f8560g);
                return false;
            }
            return false;
        }
        m0Var.b(new UnsupportedApiCallException(a10));
        return true;
    }

    public final boolean l(@NonNull fb.b bVar) {
        boolean z10;
        synchronized (f.f8531z) {
            try {
                f fVar = this.f8565m;
                if (fVar.f8542s == null || !fVar.f8543t.contains(this.f8556c)) {
                    return false;
                }
                y yVar = this.f8565m.f8542s;
                int i10 = this.f8560g;
                yVar.getClass();
                n1 n1Var = new n1(bVar, i10);
                while (true) {
                    AtomicReference atomicReference = yVar.f8617b;
                    while (true) {
                        if (atomicReference.compareAndSet(null, n1Var)) {
                            z10 = true;
                            break;
                        }
                        if (atomicReference.get() != null) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        yVar.f8618c.post(new o1(yVar, n1Var));
                        break;
                    }
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean m(boolean z10) {
        boolean z11;
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        a.f fVar = this.f8555b;
        if (fVar.isConnected() && this.f8559f.isEmpty()) {
            x xVar = this.f8557d;
            if (xVar.f8658a.isEmpty() && xVar.f8659b.isEmpty()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                if (z10) {
                    j();
                }
            } else {
                fVar.disconnect("Timing out service connection.");
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.google.android.gms.common.api.a$f, ac.f] */
    public final void n() {
        int i10;
        f fVar = this.f8565m;
        com.google.android.gms.common.internal.r.d(fVar.f8544v);
        a.f fVar2 = this.f8555b;
        if (!fVar2.isConnected() && !fVar2.isConnecting()) {
            try {
                com.google.android.gms.common.internal.g0 g0Var = fVar.f8538i;
                Context context = fVar.f8536e;
                g0Var.getClass();
                com.google.android.gms.common.internal.r.j(context);
                int i11 = 0;
                if (!fVar2.requiresGooglePlayServices()) {
                    i10 = 0;
                } else {
                    int minApkVersion = fVar2.getMinApkVersion();
                    SparseIntArray sparseIntArray = g0Var.f8723a;
                    i10 = sparseIntArray.get(minApkVersion, -1);
                    if (i10 == -1) {
                        int i12 = 0;
                        while (true) {
                            if (i12 < sparseIntArray.size()) {
                                int keyAt = sparseIntArray.keyAt(i12);
                                if (keyAt > minApkVersion && sparseIntArray.get(keyAt) == 0) {
                                    i10 = 0;
                                    break;
                                }
                                i12++;
                            } else {
                                i10 = -1;
                                break;
                            }
                        }
                        if (i10 == -1) {
                            i10 = g0Var.f8724b.c(context, minApkVersion);
                        }
                        sparseIntArray.put(minApkVersion, i10);
                    }
                }
                if (i10 != 0) {
                    fb.b bVar = new fb.b(i10, null);
                    Log.w("GoogleApiManager", "The service for " + fVar2.getClass().getName() + " is not available: " + bVar.toString());
                    p(bVar, null);
                    return;
                }
                j0 j0Var = new j0(fVar, fVar2, this.f8556c);
                if (fVar2.requiresSignIn()) {
                    a1 a1Var = this.h;
                    com.google.android.gms.common.internal.r.j(a1Var);
                    ac.f fVar3 = a1Var.f8512f;
                    if (fVar3 != null) {
                        fVar3.disconnect();
                    }
                    Integer valueOf = Integer.valueOf(System.identityHashCode(a1Var));
                    com.google.android.gms.common.internal.e eVar = a1Var.f8511e;
                    eVar.h = valueOf;
                    ac.b bVar2 = a1Var.f8509c;
                    Context context2 = a1Var.f8507a;
                    Handler handler = a1Var.f8508b;
                    a1Var.f8512f = bVar2.buildClient(context2, handler.getLooper(), eVar, (Object) eVar.f8695g, (d.a) a1Var, (d.b) a1Var);
                    a1Var.f8513g = j0Var;
                    Set set = a1Var.f8510d;
                    if (set != null && !set.isEmpty()) {
                        a1Var.f8512f.a();
                    } else {
                        handler.post(new x0(a1Var, i11));
                    }
                }
                try {
                    fVar2.connect(j0Var);
                } catch (SecurityException e10) {
                    p(new fb.b(10), e10);
                }
            } catch (IllegalStateException e11) {
                p(new fb.b(10), e11);
            }
        }
    }

    public final void o(l1 l1Var) {
        boolean z10;
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        boolean isConnected = this.f8555b.isConnected();
        LinkedList linkedList = this.f8554a;
        if (isConnected) {
            if (k(l1Var)) {
                j();
                return;
            } else {
                linkedList.add(l1Var);
                return;
            }
        }
        linkedList.add(l1Var);
        fb.b bVar = this.f8563k;
        if (bVar != null) {
            if (bVar.f13669b != 0 && bVar.f13670c != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                p(bVar, null);
                return;
            }
        }
        n();
    }

    public final void p(@NonNull fb.b bVar, RuntimeException runtimeException) {
        ac.f fVar;
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        a1 a1Var = this.h;
        if (a1Var != null && (fVar = a1Var.f8512f) != null) {
            fVar.disconnect();
        }
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        this.f8563k = null;
        this.f8565m.f8538i.f8723a.clear();
        d(bVar);
        if ((this.f8555b instanceof hb.e) && bVar.f13669b != 24) {
            f fVar2 = this.f8565m;
            fVar2.f8533b = true;
            zau zauVar = fVar2.f8544v;
            zauVar.sendMessageDelayed(zauVar.obtainMessage(19), 300000L);
        }
        if (bVar.f13669b == 4) {
            e(f.f8530y);
            return;
        }
        if (this.f8554a.isEmpty()) {
            this.f8563k = bVar;
            return;
        }
        if (runtimeException != null) {
            com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
            f(null, runtimeException, false);
            return;
        }
        if (this.f8565m.f8545w) {
            f(f.d(this.f8556c, bVar), null, true);
            if (!this.f8554a.isEmpty() && !l(bVar) && !this.f8565m.c(bVar, this.f8560g)) {
                if (bVar.f13669b == 18) {
                    this.f8561i = true;
                }
                if (this.f8561i) {
                    f fVar3 = this.f8565m;
                    a aVar = this.f8556c;
                    zau zauVar2 = fVar3.f8544v;
                    zauVar2.sendMessageDelayed(Message.obtain(zauVar2, 9, aVar), 5000L);
                    return;
                }
                e(f.d(this.f8556c, bVar));
                return;
            }
            return;
        }
        e(f.d(this.f8556c, bVar));
    }

    public final void q(@NonNull fb.b bVar) {
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        a.f fVar = this.f8555b;
        fVar.disconnect("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(bVar));
        p(bVar, null);
    }

    public final void r() {
        com.google.android.gms.common.internal.r.d(this.f8565m.f8544v);
        Status status = f.f8529x;
        e(status);
        x xVar = this.f8557d;
        xVar.getClass();
        xVar.a(status, false);
        for (j.a aVar : (j.a[]) this.f8559f.keySet().toArray(new j.a[0])) {
            o(new k1(aVar, new TaskCompletionSource()));
        }
        d(new fb.b(4));
        a.f fVar = this.f8555b;
        if (fVar.isConnected()) {
            fVar.onUserSignOut(new f0(this));
        }
    }
}
