package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.g;
import com.google.android.gms.internal.base.zau;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.g> extends com.google.android.gms.common.api.e<R> {
    static final ThreadLocal zaa = new q1();
    public static final /* synthetic */ int zad = 0;

    @KeepName
    private r1 resultGuardian;

    @NonNull
    protected final a zab;

    @NonNull
    protected final WeakReference zac;
    private final Object zae;
    private final CountDownLatch zaf;
    private final ArrayList zag;
    private com.google.android.gms.common.api.h zah;
    private final AtomicReference zai;
    private com.google.android.gms.common.api.g zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;
    private com.google.android.gms.common.internal.l zao;
    private volatile f1 zap;
    private boolean zaq;

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public static class a<R extends com.google.android.gms.common.api.g> extends zau {
        public a(@NonNull Looper looper) {
            super(looper);
        }

        public final void a(@NonNull com.google.android.gms.common.api.h hVar, @NonNull com.google.android.gms.common.api.g gVar) {
            int i10 = BasePendingResult.zad;
            com.google.android.gms.common.internal.r.j(hVar);
            sendMessage(obtainMessage(1, new Pair(hVar, gVar)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 != 2) {
                    Log.wtf("BasePendingResult", ag.x.f("Don't know how to handle message: ", i10), new Exception());
                    return;
                } else {
                    ((BasePendingResult) message.obj).forceFailureUnlessReady(Status.f8488p);
                    return;
                }
            }
            Pair pair = (Pair) message.obj;
            com.google.android.gms.common.api.h hVar = (com.google.android.gms.common.api.h) pair.first;
            com.google.android.gms.common.api.g gVar = (com.google.android.gms.common.api.g) pair.second;
            try {
                hVar.a(gVar);
            } catch (RuntimeException e10) {
                BasePendingResult.zal(gVar);
                throw e10;
            }
        }
    }

    @Deprecated
    public BasePendingResult() {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new a(Looper.getMainLooper());
        this.zac = new WeakReference(null);
    }

    private final com.google.android.gms.common.api.g zaa() {
        com.google.android.gms.common.api.g gVar;
        synchronized (this.zae) {
            com.google.android.gms.common.internal.r.l("Result has already been consumed.", !this.zal);
            com.google.android.gms.common.internal.r.l("Result is not ready.", isReady());
            gVar = this.zaj;
            this.zaj = null;
            this.zah = null;
            this.zal = true;
        }
        if (((g1) this.zai.getAndSet(null)) == null) {
            com.google.android.gms.common.internal.r.j(gVar);
            return gVar;
        }
        throw null;
    }

    private final void zab(com.google.android.gms.common.api.g gVar) {
        this.zaj = gVar;
        this.zak = gVar.getStatus();
        this.zao = null;
        this.zaf.countDown();
        if (this.zam) {
            this.zah = null;
        } else {
            com.google.android.gms.common.api.h hVar = this.zah;
            if (hVar == null) {
                if (this.zaj instanceof com.google.android.gms.common.api.f) {
                    this.resultGuardian = new r1(this);
                }
            } else {
                this.zab.removeMessages(2);
                this.zab.a(hVar, zaa());
            }
        }
        ArrayList arrayList = this.zag;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e.a) arrayList.get(i10)).a(this.zak);
        }
        this.zag.clear();
    }

    public static void zal(com.google.android.gms.common.api.g gVar) {
        if (gVar instanceof com.google.android.gms.common.api.f) {
            try {
                ((com.google.android.gms.common.api.f) gVar).a();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(gVar)), e10);
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    public final void addStatusListener(@NonNull e.a aVar) {
        boolean z10;
        if (aVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.a("Callback cannot be null.", z10);
        synchronized (this.zae) {
            if (isReady()) {
                aVar.a(this.zak);
            } else {
                this.zag.add(aVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    @NonNull
    @ResultIgnorabilityUnspecified
    public final R await() {
        com.google.android.gms.common.internal.r.i("await must not be called on the UI thread");
        com.google.android.gms.common.internal.r.l("Result has already been consumed", !this.zal);
        com.google.android.gms.common.internal.r.l("Cannot await if then() has been called.", this.zap == null);
        try {
            this.zaf.await();
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.f8486f);
        }
        com.google.android.gms.common.internal.r.l("Result is not ready.", isReady());
        return (R) zaa();
    }

    @Override // com.google.android.gms.common.api.e
    public void cancel() {
        synchronized (this.zae) {
            if (!this.zam && !this.zal) {
                com.google.android.gms.common.internal.l lVar = this.zao;
                if (lVar != null) {
                    try {
                        lVar.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                zal(this.zaj);
                this.zam = true;
                zab(createFailedResult(Status.f8489q));
            }
        }
    }

    @NonNull
    public abstract R createFailedResult(@NonNull Status status);

    @Deprecated
    public final void forceFailureUnlessReady(@NonNull Status status) {
        synchronized (this.zae) {
            if (!isReady()) {
                setResult(createFailedResult(status));
                this.zan = true;
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    public final boolean isCanceled() {
        boolean z10;
        synchronized (this.zae) {
            z10 = this.zam;
        }
        return z10;
    }

    public final boolean isReady() {
        if (this.zaf.getCount() == 0) {
            return true;
        }
        return false;
    }

    public final void setCancelToken(@NonNull com.google.android.gms.common.internal.l lVar) {
        synchronized (this.zae) {
            this.zao = lVar;
        }
    }

    public final void setResult(@NonNull R r10) {
        synchronized (this.zae) {
            if (!this.zan && !this.zam) {
                isReady();
                com.google.android.gms.common.internal.r.l("Results have already been set", !isReady());
                com.google.android.gms.common.internal.r.l("Result has already been consumed", !this.zal);
                zab(r10);
                return;
            }
            zal(r10);
        }
    }

    @Override // com.google.android.gms.common.api.e
    public final void setResultCallback(com.google.android.gms.common.api.h<? super R> hVar) {
        synchronized (this.zae) {
            if (hVar == null) {
                this.zah = null;
                return;
            }
            boolean z10 = true;
            com.google.android.gms.common.internal.r.l("Result has already been consumed.", !this.zal);
            if (this.zap != null) {
                z10 = false;
            }
            com.google.android.gms.common.internal.r.l("Cannot set callbacks if then() has been called.", z10);
            if (isCanceled()) {
                return;
            }
            if (isReady()) {
                this.zab.a(hVar, zaa());
            } else {
                this.zah = hVar;
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    @NonNull
    public final <S extends com.google.android.gms.common.api.g> com.google.android.gms.common.api.j<S> then(@NonNull com.google.android.gms.common.api.i<? super R, ? extends S> iVar) {
        boolean z10;
        f1 f1Var;
        com.google.android.gms.common.internal.r.l("Result has already been consumed.", !this.zal);
        synchronized (this.zae) {
            boolean z11 = false;
            if (this.zap == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.android.gms.common.internal.r.l("Cannot call then() twice.", z10);
            if (this.zah == null) {
                z11 = true;
            }
            com.google.android.gms.common.internal.r.l("Cannot call then() if callbacks are set.", z11);
            com.google.android.gms.common.internal.r.l("Cannot call then() if result was canceled.", !this.zam);
            this.zaq = true;
            this.zap = new f1(this.zac);
            f1 f1Var2 = this.zap;
            synchronized (f1Var2.f8549c) {
                f1Var2.getClass();
                com.google.android.gms.common.internal.r.l("Cannot call then() twice.", true);
                f1Var2.getClass();
                f1Var = new f1(f1Var2.f8551e);
                f1Var2.f8547a = f1Var;
                f1Var2.c();
            }
            if (isReady()) {
                this.zab.a(this.zap, zaa());
            } else {
                this.zah = this.zap;
            }
        }
        return f1Var;
    }

    public final void zak() {
        boolean z10 = true;
        if (!this.zaq && !((Boolean) zaa.get()).booleanValue()) {
            z10 = false;
        }
        this.zaq = z10;
    }

    public final boolean zam() {
        boolean isCanceled;
        synchronized (this.zae) {
            if (((com.google.android.gms.common.api.d) this.zac.get()) == null || !this.zaq) {
                cancel();
            }
            isCanceled = isCanceled();
        }
        return isCanceled;
    }

    public final void zan(g1 g1Var) {
        this.zai.set(g1Var);
    }

    @Deprecated
    public BasePendingResult(@NonNull Looper looper) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new a(looper);
        this.zac = new WeakReference(null);
    }

    @Override // com.google.android.gms.common.api.e
    @NonNull
    @ResultIgnorabilityUnspecified
    public final R await(long j10, @NonNull TimeUnit timeUnit) {
        if (j10 > 0) {
            com.google.android.gms.common.internal.r.i("await must not be called on the UI thread when time is greater than zero.");
        }
        com.google.android.gms.common.internal.r.l("Result has already been consumed.", !this.zal);
        com.google.android.gms.common.internal.r.l("Cannot await if then() has been called.", this.zap == null);
        try {
            if (!this.zaf.await(j10, timeUnit)) {
                forceFailureUnlessReady(Status.f8488p);
            }
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.f8486f);
        }
        com.google.android.gms.common.internal.r.l("Result is not ready.", isReady());
        return (R) zaa();
    }

    @Override // com.google.android.gms.common.api.e
    public final void setResultCallback(@NonNull com.google.android.gms.common.api.h<? super R> hVar, long j10, @NonNull TimeUnit timeUnit) {
        synchronized (this.zae) {
            if (hVar == null) {
                this.zah = null;
                return;
            }
            boolean z10 = true;
            com.google.android.gms.common.internal.r.l("Result has already been consumed.", !this.zal);
            if (this.zap != null) {
                z10 = false;
            }
            com.google.android.gms.common.internal.r.l("Cannot set callbacks if then() has been called.", z10);
            if (isCanceled()) {
                return;
            }
            if (isReady()) {
                this.zab.a(hVar, zaa());
            } else {
                this.zah = hVar;
                a aVar = this.zab;
                aVar.sendMessageDelayed(aVar.obtainMessage(2, this), timeUnit.toMillis(j10));
            }
        }
    }

    public BasePendingResult(com.google.android.gms.common.api.d dVar) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new a(dVar != null ? dVar.c() : Looper.getMainLooper());
        this.zac = new WeakReference(dVar);
    }

    public BasePendingResult(@NonNull a<R> aVar) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        if (aVar != null) {
            this.zab = aVar;
            this.zac = new WeakReference(null);
            return;
        }
        throw new NullPointerException("CallbackHandler must not be null");
    }
}
