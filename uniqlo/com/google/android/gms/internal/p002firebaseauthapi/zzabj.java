package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import fe.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import pe.a;
import pe.c;
import pe.d;
import pe.g;
import pe.o;
import pe.s;
import pe.v;
import pe.z;
import qe.h;
import qe.i1;
import qe.n0;
import qe.r;
import qe.t;
import qe.v0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzabj extends zzaei {
    public zzabj(f fVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = new zzadh(fVar, scheduledExecutorService);
        this.zzb = executor;
    }

    public final Task<Void> zza(f fVar, String str, String str2) {
        return zza((zzabi) new zzabi(str, str2).zza(fVar));
    }

    public final Task<Object> zzb(f fVar, String str, String str2) {
        return zza((zzabl) new zzabl(str, str2).zza(fVar));
    }

    public final Task<Object> zzc(f fVar, String str, String str2) {
        return zza((zzabp) new zzabp(str, str2).zza(fVar));
    }

    public final Task<Void> zzd(f fVar, pe.f fVar2, String str, n0 n0Var) {
        return zza((zzacz) new zzacz(str).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, String str, String str2, String str3) {
        return zza((zzabk) new zzabk(str, str2, str3).zza(fVar));
    }

    public final Task<Void> zzb(f fVar, String str, a aVar, String str2, String str3) {
        aVar.f27388q = 6;
        return zza((zzaci) new zzaci(str, aVar, str2, str3, "sendSignInLinkToEmail").zza(fVar));
    }

    public final Task<Object> zzc(f fVar, pe.f fVar2, c cVar, String str, n0 n0Var) {
        return zza((zzaby) new zzaby(cVar, str).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Object> zza(f fVar, String str, String str2, String str3, String str4, v0 v0Var) {
        return zza((zzabn) new zzabn(str, str2, str3, str4).zza(fVar).zza((zzady<Object, v0>) v0Var));
    }

    public final Task<String> zzd(f fVar, String str, String str2) {
        return zza((zzadd) new zzadd(str, str2).zza(fVar));
    }

    public final Task<Void> zzb(f fVar, pe.f fVar2, c cVar, String str, n0 n0Var) {
        return zza((zzabz) new zzabz(cVar, str).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zzc(f fVar, pe.f fVar2, String str, n0 n0Var) {
        return zza((zzacw) new zzacw(str).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    @NonNull
    public final Task<Void> zza(pe.f fVar, r rVar) {
        return zza((zzabm) new zzabm().zza(fVar).zza((zzady<Void, r>) rVar).zza((t) rVar));
    }

    public final Task<Object> zzb(f fVar, pe.f fVar2, d dVar, String str, n0 n0Var) {
        return zza((zzaca) new zzaca(dVar, str).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, s sVar, pe.f fVar2, String str, v0 v0Var) {
        zzaer.zza();
        zzabo zzaboVar = new zzabo(sVar, fVar2.zze(), str, null);
        zzaboVar.zza(fVar).zza((zzady<Void, v0>) v0Var);
        return zza(zzaboVar);
    }

    public final Task<Object> zzb(f fVar, pe.f fVar2, String str, String str2, String str3, String str4, n0 n0Var) {
        return zza((zzacc) new zzacc(str, str2, str3, str4).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, v vVar, pe.f fVar2, String str, String str2, v0 v0Var) {
        zzabo zzaboVar = new zzabo(vVar, fVar2.zze(), str, str2);
        zzaboVar.zza(fVar).zza((zzady<Void, v0>) v0Var);
        return zza(zzaboVar);
    }

    public final Task<Object> zza(f fVar, pe.f fVar2, s sVar, String str, v0 v0Var) {
        zzaer.zza();
        zzabr zzabrVar = new zzabr(sVar, str, null);
        zzabrVar.zza(fVar).zza((zzady<Object, v0>) v0Var);
        if (fVar2 != null) {
            zzabrVar.zza(fVar2);
        }
        return zza(zzabrVar);
    }

    public final Task<Object> zzb(f fVar, pe.f fVar2, o oVar, String str, n0 n0Var) {
        zzaer.zza();
        return zza((zzace) new zzace(oVar, str).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Object> zza(f fVar, pe.f fVar2, v vVar, String str, String str2, v0 v0Var) {
        zzabr zzabrVar = new zzabr(vVar, str, str2);
        zzabrVar.zza(fVar).zza((zzady<Object, v0>) v0Var);
        if (fVar2 != null) {
            zzabrVar.zza(fVar2);
        }
        return zza(zzabrVar);
    }

    public final Task<Object> zzb(f fVar, String str, String str2, String str3, String str4, v0 v0Var) {
        return zza((zzacp) new zzacp(str, str2, str3, str4).zza(fVar).zza((zzady<Object, v0>) v0Var));
    }

    public final Task<g> zza(f fVar, pe.f fVar2, String str, n0 n0Var) {
        return zza((zzabq) new zzabq(str).zza(fVar).zza(fVar2).zza((zzady<g, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Object> zzb(f fVar, pe.f fVar2, String str, n0 n0Var) {
        com.google.android.gms.common.internal.r.j(fVar);
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.j(fVar2);
        com.google.android.gms.common.internal.r.j(n0Var);
        List<String> zzg = fVar2.zzg();
        if ((zzg != null && !zzg.contains(str)) || fVar2.b0()) {
            return Tasks.forException(zzadg.zza(new Status(17016, str, null, null)));
        }
        str.getClass();
        if (!str.equals("password")) {
            return zza((zzacx) new zzacx(str).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
        }
        return zza((zzacu) new zzacu().zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, String str, a aVar, String str2, String str3) {
        aVar.f27388q = 1;
        return zza((zzaci) new zzaci(str, aVar, str2, str3, "sendPasswordResetEmail").zza(fVar));
    }

    public final Task<Void> zza(String str, String str2, a aVar) {
        aVar.f27388q = 7;
        return zza(new zzada(str, str2, aVar));
    }

    public final Task<zzagh> zza() {
        return zza(new zzabt());
    }

    public final Task<zzagm> zza(String str, String str2) {
        return zza(new zzabs(str, str2));
    }

    public final Task<Object> zza(f fVar, pe.f fVar2, c cVar, String str, n0 n0Var) {
        com.google.android.gms.common.internal.r.j(fVar);
        com.google.android.gms.common.internal.r.j(cVar);
        com.google.android.gms.common.internal.r.j(fVar2);
        com.google.android.gms.common.internal.r.j(n0Var);
        List<String> zzg = fVar2.zzg();
        if (zzg != null && zzg.contains(cVar.X())) {
            return Tasks.forException(zzadg.zza(new Status(17015, null, null, null)));
        }
        if (cVar instanceof d) {
            d dVar = (d) cVar;
            if (!(!TextUtils.isEmpty(dVar.f27401c))) {
                return zza((zzabv) new zzabv(dVar, str).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
            }
            return zza((zzabw) new zzabw(dVar).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
        }
        if (cVar instanceof o) {
            zzaer.zza();
            return zza((zzabx) new zzabx((o) cVar).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
        }
        return zza((zzabu) new zzabu(cVar).zza(fVar).zza(fVar2).zza((zzady<Object, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, pe.f fVar2, d dVar, String str, n0 n0Var) {
        return zza((zzacb) new zzacb(dVar, str).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, pe.f fVar2, String str, String str2, String str3, String str4, n0 n0Var) {
        return zza((zzacd) new zzacd(str, str2, str3, str4).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, pe.f fVar2, o oVar, String str, n0 n0Var) {
        zzaer.zza();
        return zza((zzacf) new zzacf(oVar, str).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    @NonNull
    public final Task<Void> zza(f fVar, pe.f fVar2, n0 n0Var) {
        return zza((zzach) new zzach().zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(String str, String str2, String str3, String str4) {
        return zza(new zzacg(str, str2, str3, str4));
    }

    public final Task<Void> zza(f fVar, a aVar, String str) {
        return zza((zzacj) new zzacj(str, aVar).zza(fVar));
    }

    @NonNull
    public final Task<Void> zza(String str) {
        return zza(new zzacl(str));
    }

    public final Task<Object> zza(f fVar, v0 v0Var, String str) {
        return zza((zzack) new zzack(str).zza(fVar).zza((zzady<Object, v0>) v0Var));
    }

    public final Task<Object> zza(f fVar, c cVar, String str, v0 v0Var) {
        return zza((zzacn) new zzacn(cVar, str).zza(fVar).zza((zzady<Object, v0>) v0Var));
    }

    public final Task<Object> zza(f fVar, String str, String str2, v0 v0Var) {
        return zza((zzacm) new zzacm(str, str2).zza(fVar).zza((zzady<Object, v0>) v0Var));
    }

    public final Task<Object> zza(f fVar, d dVar, String str, v0 v0Var) {
        return zza((zzaco) new zzaco(dVar, str).zza(fVar).zza((zzady<Object, v0>) v0Var));
    }

    public final Task<Object> zza(f fVar, o oVar, String str, v0 v0Var) {
        zzaer.zza();
        return zza((zzacr) new zzacr(oVar, str).zza(fVar).zza((zzady<Object, v0>) v0Var));
    }

    public final Task<Void> zza(qe.o oVar, String str, String str2, long j10, boolean z10, boolean z11, String str3, String str4, String str5, boolean z12, pe.r rVar, Executor executor, Activity activity) {
        zzacq zzacqVar = new zzacq(oVar, str, str2, j10, z10, z11, str3, str4, str5, z12);
        zzacqVar.zza(rVar, activity, executor, str);
        return zza(zzacqVar);
    }

    public final Task<zzahh> zza(qe.o oVar, String str) {
        return zza(new zzact(oVar, str));
    }

    public final Task<Void> zza(qe.o oVar, pe.t tVar, String str, long j10, boolean z10, boolean z11, String str2, String str3, String str4, boolean z12, pe.r rVar, Executor executor, Activity activity) {
        String str5 = oVar.f28411b;
        com.google.android.gms.common.internal.r.f(str5);
        zzacs zzacsVar = new zzacs(tVar, str5, str, j10, z10, z11, str2, str3, str4, z12);
        zzacsVar.zza(rVar, activity, executor, tVar.f27446a);
        return zza(zzacsVar);
    }

    public final Task<Void> zza(f fVar, pe.f fVar2, String str, String str2, n0 n0Var) {
        return zza((zzacv) new zzacv(fVar2.zze(), str, str2).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, pe.f fVar2, o oVar, n0 n0Var) {
        zzaer.zza();
        return zza((zzacy) new zzacy(oVar).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    public final Task<Void> zza(f fVar, pe.f fVar2, z zVar, n0 n0Var) {
        return zza((zzadb) new zzadb(zVar).zza(fVar).zza(fVar2).zza((zzady<Void, v0>) n0Var).zza((t) n0Var));
    }

    @NonNull
    public static qe.g zza(f fVar, zzage zzageVar) {
        com.google.android.gms.common.internal.r.j(fVar);
        com.google.android.gms.common.internal.r.j(zzageVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new i1(zzageVar));
        List<zzagr> zzl = zzageVar.zzl();
        if (zzl != null && !zzl.isEmpty()) {
            for (int i10 = 0; i10 < zzl.size(); i10++) {
                arrayList.add(new i1(zzl.get(i10)));
            }
        }
        qe.g gVar = new qe.g(fVar, arrayList);
        gVar.f28370q = new h(zzageVar.zzb(), zzageVar.zza());
        gVar.f28371r = zzageVar.zzn();
        gVar.f28372s = zzageVar.zze();
        gVar.i0(ac.g.G(zzageVar.zzk()));
        gVar.g0(zzageVar.zzd());
        return gVar;
    }

    public final void zza(f fVar, zzagz zzagzVar, pe.r rVar, Activity activity, Executor executor) {
        zza((zzadc) new zzadc(zzagzVar).zza(fVar).zza(rVar, activity, executor, zzagzVar.zzd()));
    }
}
