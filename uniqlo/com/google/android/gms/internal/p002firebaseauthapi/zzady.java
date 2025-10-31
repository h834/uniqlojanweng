package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.i;
import fe.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import pe.c;
import pe.r;
import qe.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public abstract class zzady<ResultT, CallbackT> implements zzaek<ResultT> {
    protected final int zza;
    protected f zzc;
    protected pe.f zzd;
    protected CallbackT zze;
    protected t zzf;
    protected zzadw<ResultT> zzg;
    protected Executor zzi;
    protected zzagl zzj;
    protected zzage zzk;
    protected zzafl zzl;
    protected zzagv zzm;
    protected c zzn;
    protected String zzo;
    protected String zzp;
    protected zzzl zzq;
    protected zzagm zzr;
    protected zzagh zzs;
    protected zzahh zzt;
    private boolean zzu;
    protected final zzaea zzb = new zzaea(this);
    protected final List<r> zzh = new ArrayList();

    /* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
    /* loaded from: classes.dex */
    public static class zza extends LifecycleCallback {
        private final List<r> zza;

        private zza(i iVar, List<r> list) {
            super(iVar);
            this.mLifecycleFragment.c("PhoneAuthActivityStopCallback", this);
            this.zza = list;
        }

        public static void zza(Activity activity, List<r> list) {
            i fragment = LifecycleCallback.getFragment(activity);
            if (((zza) fragment.d(zza.class, "PhoneAuthActivityStopCallback")) == null) {
                new zza(fragment, list);
            }
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        public void onStop() {
            synchronized (this.zza) {
                this.zza.clear();
            }
        }
    }

    public zzady(int i10) {
        this.zza = i10;
    }

    public abstract void zzb();

    public final void zzb(ResultT resultt) {
        this.zzu = true;
        this.zzg.zza(resultt, null);
    }

    public final zzady<ResultT, CallbackT> zza(CallbackT callbackt) {
        if (callbackt != null) {
            this.zze = callbackt;
            return this;
        }
        throw new NullPointerException("external callback cannot be null");
    }

    public final zzady<ResultT, CallbackT> zza(t tVar) {
        if (tVar != null) {
            this.zzf = tVar;
            return this;
        }
        throw new NullPointerException("external failure callback cannot be null");
    }

    public final zzady<ResultT, CallbackT> zza(f fVar) {
        if (fVar != null) {
            this.zzc = fVar;
            return this;
        }
        throw new NullPointerException("firebaseApp cannot be null");
    }

    public final zzady<ResultT, CallbackT> zza(pe.f fVar) {
        if (fVar != null) {
            this.zzd = fVar;
            return this;
        }
        throw new NullPointerException("firebaseUser cannot be null");
    }

    public final zzady<ResultT, CallbackT> zza(r rVar, Activity activity, Executor executor, String str) {
        r zza2 = zzaer.zza(str, rVar, this);
        synchronized (this.zzh) {
            List<r> list = this.zzh;
            com.google.android.gms.common.internal.r.j(zza2);
            list.add(zza2);
        }
        if (activity != null) {
            zza.zza(activity, this.zzh);
        }
        com.google.android.gms.common.internal.r.j(executor);
        this.zzi = executor;
        return this;
    }

    public static /* synthetic */ void zza(zzady zzadyVar) {
        zzadyVar.zzb();
        com.google.android.gms.common.internal.r.l("no success or failure set on method implementation", zzadyVar.zzu);
    }

    public static /* synthetic */ void zza(zzady zzadyVar, Status status) {
        t tVar = zzadyVar.zzf;
        if (tVar != null) {
            tVar.zza(status);
        }
    }

    public final void zza(Status status) {
        this.zzu = true;
        this.zzg.zza(null, status);
    }
}
