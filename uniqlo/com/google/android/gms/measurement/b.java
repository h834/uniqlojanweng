package com.google.android.gms.measurement;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import mp.t;
import o1.d;
import yb.a2;
import yb.d2;
import yb.e6;
import yb.i3;
import yb.j4;
import yb.k4;
import yb.w0;
import yb.y3;
import yb.z3;
import yb.z5;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class b extends AppMeasurement.a {

    /* renamed from: a, reason: collision with root package name */
    public final d2 f8904a;

    /* renamed from: b, reason: collision with root package name */
    public final i3 f8905b;

    public b(@NonNull d2 d2Var) {
        r.j(d2Var);
        this.f8904a = d2Var;
        i3 i3Var = d2Var.f36900x;
        d2.b(i3Var);
        this.f8905b = i3Var;
    }

    @Override // yb.d4
    public final List<Bundle> a(String str, String str2) {
        i3 i3Var = this.f8905b;
        if (i3Var.zzl().t()) {
            i3Var.zzj().f37404i.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (d.b()) {
            i3Var.zzj().f37404i.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        a2 a2Var = ((d2) i3Var.f15764b).f36895r;
        d2.d(a2Var);
        a2Var.m(atomicReference, 5000L, "get conditional user properties", new z3(i3Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list == null) {
            i3Var.zzj().f37404i.b("Timed out waiting for get conditional user properties", null);
            return new ArrayList();
        }
        return e6.c0(list);
    }

    @Override // yb.d4
    public final void d(String str, String str2, Bundle bundle) {
        i3 i3Var = this.f8904a.f36900x;
        d2.b(i3Var);
        i3Var.w(str, str2, bundle);
    }

    @Override // yb.d4
    public final Map<String, Object> e(String str, String str2, boolean z10) {
        i3 i3Var = this.f8905b;
        if (i3Var.zzl().t()) {
            i3Var.zzj().f37404i.a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        if (d.b()) {
            i3Var.zzj().f37404i.a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        a2 a2Var = ((d2) i3Var.f15764b).f36895r;
        d2.d(a2Var);
        a2Var.m(atomicReference, 5000L, "get user properties", new y3(i3Var, atomicReference, str, str2, z10));
        List<z5> list = (List) atomicReference.get();
        if (list == null) {
            w0 zzj = i3Var.zzj();
            zzj.f37404i.b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z10));
            return Collections.emptyMap();
        }
        w.b bVar = new w.b(list.size());
        for (z5 z5Var : list) {
            Object X = z5Var.X();
            if (X != null) {
                bVar.put(z5Var.f37478b, X);
            }
        }
        return bVar;
    }

    @Override // yb.d4
    public final void f(String str, String str2, Bundle bundle) {
        i3 i3Var = this.f8905b;
        ((t) i3Var.zzb()).getClass();
        i3Var.y(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // yb.d4
    public final int zza(String str) {
        r.f(str);
        return 25;
    }

    @Override // yb.d4
    public final void zzb(String str) {
        d2 d2Var = this.f8904a;
        yb.t h = d2Var.h();
        d2Var.f36898v.getClass();
        h.q(SystemClock.elapsedRealtime(), str);
    }

    @Override // yb.d4
    public final void zzc(String str) {
        d2 d2Var = this.f8904a;
        yb.t h = d2Var.h();
        d2Var.f36898v.getClass();
        h.u(SystemClock.elapsedRealtime(), str);
    }

    @Override // yb.d4
    public final long zzf() {
        e6 e6Var = this.f8904a.f36897t;
        d2.c(e6Var);
        return e6Var.v0();
    }

    @Override // yb.d4
    public final String zzg() {
        return this.f8905b.f37009p.get();
    }

    @Override // yb.d4
    public final String zzh() {
        j4 j4Var = ((d2) this.f8905b.f15764b).f36899w;
        d2.b(j4Var);
        k4 k4Var = j4Var.f37049d;
        if (k4Var != null) {
            return k4Var.f37076b;
        }
        return null;
    }

    @Override // yb.d4
    public final String zzi() {
        j4 j4Var = ((d2) this.f8905b.f15764b).f36899w;
        d2.b(j4Var);
        k4 k4Var = j4Var.f37049d;
        if (k4Var != null) {
            return k4Var.f37075a;
        }
        return null;
    }

    @Override // yb.d4
    public final String zzj() {
        return this.f8905b.f37009p.get();
    }

    @Override // yb.d4
    public final void zza(Bundle bundle) {
        i3 i3Var = this.f8905b;
        ((t) i3Var.zzb()).getClass();
        i3Var.O(bundle, System.currentTimeMillis());
    }
}
