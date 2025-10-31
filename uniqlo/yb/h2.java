package yb;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class h2 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final s5 f36980a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f36981b;

    /* renamed from: c, reason: collision with root package name */
    public String f36982c;

    public h2(s5 s5Var) {
        com.google.android.gms.common.internal.r.j(s5Var);
        this.f36980a = s5Var;
        this.f36982c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.m0
    public final byte[] C(z zVar, String str) {
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.j(zVar);
        c(str, true);
        s5 s5Var = this.f36980a;
        w0 zzj = s5Var.zzj();
        d2 d2Var = s5Var.f37288t;
        r0 r0Var = d2Var.u;
        String str2 = zVar.f37456a;
        zzj.f37410v.b("Log and bundle. event", r0Var.b(str2));
        ((mp.t) s5Var.zzb()).getClass();
        long nanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) s5Var.zzl().q(new t2(this, zVar, str)).get();
            if (bArr == null) {
                s5Var.zzj().f37404i.b("Log and bundle returned null. appId", w0.o(str));
                bArr = new byte[0];
            }
            ((mp.t) s5Var.zzb()).getClass();
            s5Var.zzj().f37410v.d("Log and bundle processed. event, size, time_ms", d2Var.u.b(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e10) {
            w0 zzj2 = s5Var.zzj();
            zzj2.f37404i.d("Failed to log and bundle. appId, event, error", w0.o(str), d2Var.u.b(str2), e10);
            return null;
        }
    }

    @Override // yb.m0
    public final void E(u5 u5Var) {
        com.google.android.gms.common.internal.r.f(u5Var.f37339a);
        com.google.android.gms.common.internal.r.j(u5Var.D);
        b(new l2(this, u5Var, 1));
    }

    public final void H(z zVar, String str, String str2) {
        com.google.android.gms.common.internal.r.j(zVar);
        com.google.android.gms.common.internal.r.f(str);
        c(str, true);
        Z(new com.google.android.gms.common.api.internal.s1(2, this, zVar, str));
    }

    @Override // yb.m0
    public final void K(u5 u5Var) {
        com.google.android.gms.common.internal.r.f(u5Var.f37339a);
        com.google.android.gms.common.internal.r.j(u5Var.D);
        b(new sa.q(this, u5Var, 2));
    }

    @Override // yb.m0
    public final void P(u5 u5Var) {
        a0(u5Var);
        Z(new m2(this, u5Var, 0));
    }

    @Override // yb.m0
    public final void Q(u5 u5Var) {
        com.google.android.gms.common.internal.r.f(u5Var.f37339a);
        com.google.android.gms.common.internal.r.j(u5Var.D);
        b(new j2(0, this, u5Var));
    }

    @Override // yb.m0
    public final void R(z zVar, u5 u5Var) {
        com.google.android.gms.common.internal.r.j(zVar);
        a0(u5Var);
        Z(new s2(this, zVar, u5Var, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.m0
    public final h V(u5 u5Var) {
        a0(u5Var);
        String str = u5Var.f37339a;
        com.google.android.gms.common.internal.r.f(str);
        s5 s5Var = this.f36980a;
        try {
            return (h) s5Var.zzl().q(new t1(this, u5Var)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            w0 zzj = s5Var.zzj();
            zzj.f37404i.c("Failed to get consent. appId", w0.o(str), e10);
            return new h(null);
        }
    }

    public final void Z(Runnable runnable) {
        s5 s5Var = this.f36980a;
        if (s5Var.zzl().t()) {
            runnable.run();
        } else {
            s5Var.zzl().r(runnable);
        }
    }

    public final void a0(u5 u5Var) {
        com.google.android.gms.common.internal.r.j(u5Var);
        String str = u5Var.f37339a;
        com.google.android.gms.common.internal.r.f(str);
        c(str, false);
        this.f36980a.W().S(u5Var.f37340b, u5Var.f37354y);
    }

    public final void b(Runnable runnable) {
        s5 s5Var = this.f36980a;
        if (s5Var.zzl().t()) {
            runnable.run();
        } else {
            s5Var.zzl().s(runnable);
        }
    }

    public final void b0(z zVar, u5 u5Var) {
        s5 s5Var = this.f36980a;
        s5Var.X();
        s5Var.s(zVar, u5Var);
    }

    public final void c(String str, boolean z10) {
        boolean z11;
        boolean isEmpty = TextUtils.isEmpty(str);
        s5 s5Var = this.f36980a;
        if (!isEmpty) {
            if (z10) {
                try {
                    if (this.f36981b == null) {
                        if (!"com.google.android.gms".equals(this.f36982c) && !mb.k.a(s5Var.f37288t.f36886a, Binder.getCallingUid()) && !fb.i.a(s5Var.f37288t.f36886a).b(Binder.getCallingUid())) {
                            z11 = false;
                            this.f36981b = Boolean.valueOf(z11);
                        }
                        z11 = true;
                        this.f36981b = Boolean.valueOf(z11);
                    }
                    if (this.f36981b.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e10) {
                    s5Var.zzj().f37404i.b("Measurement Service called with invalid calling package. appId", w0.o(str));
                    throw e10;
                }
            }
            if (this.f36982c == null) {
                Context context = s5Var.f37288t.f36886a;
                int callingUid = Binder.getCallingUid();
                AtomicBoolean atomicBoolean = fb.h.f13692a;
                if (mb.k.b(callingUid, context, str)) {
                    this.f36982c = str;
                }
            }
            if (str.equals(this.f36982c)) {
                return;
            } else {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
        }
        s5Var.zzj().f37404i.a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override // yb.m0
    public final List d(Bundle bundle, u5 u5Var) {
        a0(u5Var);
        String str = u5Var.f37339a;
        com.google.android.gms.common.internal.r.j(str);
        s5 s5Var = this.f36980a;
        try {
            return (List) s5Var.zzl().n(new u2(this, u5Var, bundle)).get();
        } catch (InterruptedException | ExecutionException e10) {
            w0 zzj = s5Var.zzj();
            zzj.f37404i.c("Failed to get trigger URIs. appId", w0.o(str), e10);
            return Collections.emptyList();
        }
    }

    @Override // yb.m0
    public final List<z5> f(String str, String str2, boolean z10, u5 u5Var) {
        a0(u5Var);
        String str3 = u5Var.f37339a;
        com.google.android.gms.common.internal.r.j(str3);
        s5 s5Var = this.f36980a;
        try {
            List<b6> list = (List) s5Var.zzl().n(new p2(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (b6 b6Var : list) {
                if (z10 || !e6.o0(b6Var.f36854c)) {
                    arrayList.add(new z5(b6Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            w0 zzj = s5Var.zzj();
            zzj.f37404i.c("Failed to query user properties. appId", w0.o(str3), e10);
            return Collections.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.m0
    public final String h(u5 u5Var) {
        a0(u5Var);
        s5 s5Var = this.f36980a;
        try {
            return (String) s5Var.zzl().n(new s1(s5Var, u5Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            w0 zzj = s5Var.zzj();
            zzj.f37404i.c("Failed to get app instance id. appId", w0.o(u5Var.f37339a), e10);
            return null;
        }
    }

    @Override // yb.m0
    public final List<z5> l(String str, String str2, String str3, boolean z10) {
        c(str, true);
        s5 s5Var = this.f36980a;
        try {
            List<b6> list = (List) s5Var.zzl().n(new o2(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (b6 b6Var : list) {
                if (z10 || !e6.o0(b6Var.f36854c)) {
                    arrayList.add(new z5(b6Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            w0 zzj = s5Var.zzj();
            zzj.f37404i.c("Failed to get user properties as. appId", w0.o(str), e10);
            return Collections.emptyList();
        }
    }

    @Override // yb.m0
    public final void n(u5 u5Var) {
        a0(u5Var);
        Z(new com.google.android.gms.common.api.internal.p0(1, this, u5Var));
    }

    @Override // yb.m0
    public final void o(d dVar, u5 u5Var) {
        com.google.android.gms.common.internal.r.j(dVar);
        com.google.android.gms.common.internal.r.j(dVar.f36871c);
        a0(u5Var);
        d dVar2 = new d(dVar);
        dVar2.f36869a = u5Var.f37339a;
        Z(new com.google.android.gms.common.api.internal.s1(1, this, dVar2, u5Var));
    }

    @Override // yb.m0
    public final void p(z5 z5Var, u5 u5Var) {
        com.google.android.gms.common.internal.r.j(z5Var);
        a0(u5Var);
        Z(new s2(this, z5Var, u5Var, 1));
    }

    @Override // yb.m0
    public final void q(u5 u5Var) {
        a0(u5Var);
        Z(new l2(this, u5Var, 0));
    }

    @Override // yb.m0
    public final void t(long j10, String str, String str2, String str3) {
        Z(new n2(this, str2, str3, str, j10));
    }

    @Override // yb.m0
    public final List<d> u(String str, String str2, String str3) {
        c(str, true);
        s5 s5Var = this.f36980a;
        try {
            return (List) s5Var.zzl().n(new q2(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            s5Var.zzj().f37404i.b("Failed to get conditional user properties as", e10);
            return Collections.emptyList();
        }
    }

    @Override // yb.m0
    public final List<d> x(String str, String str2, u5 u5Var) {
        a0(u5Var);
        String str3 = u5Var.f37339a;
        com.google.android.gms.common.internal.r.j(str3);
        s5 s5Var = this.f36980a;
        try {
            return (List) s5Var.zzl().n(new r2(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            s5Var.zzj().f37404i.b("Failed to get conditional user properties", e10);
            return Collections.emptyList();
        }
    }

    @Override // yb.m0
    public final void y(u5 u5Var) {
        com.google.android.gms.common.internal.r.f(u5Var.f37339a);
        c(u5Var.f37339a, false);
        Z(new m2(this, u5Var, 1));
    }

    @Override // yb.m0
    /* renamed from: d, reason: collision with other method in class */
    public final void mo8d(final Bundle bundle, u5 u5Var) {
        a0(u5Var);
        final String str = u5Var.f37339a;
        com.google.android.gms.common.internal.r.j(str);
        Z(new Runnable() { // from class: yb.k2
            /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
            
                if (r1 == false) goto L38;
             */
            /* JADX WARN: Removed duplicated region for block: B:17:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                SQLiteException e10;
                boolean z10;
                boolean z11;
                s5 s5Var = h2.this.f36980a;
                Cursor cursor = null;
                boolean v4 = s5Var.M().v(null, b0.f36789d1);
                boolean v10 = s5Var.M().v(null, b0.f36794f1);
                Bundle bundle2 = bundle;
                boolean isEmpty = bundle2.isEmpty();
                String str2 = str;
                if (isEmpty && v4 && v10) {
                    j jVar = s5Var.f37279c;
                    s5.t(jVar);
                    jVar.s0(str2);
                    return;
                }
                j jVar2 = s5Var.f37279c;
                s5.t(jVar2);
                jVar2.b0(bundle2, str2);
                if (v10) {
                    j jVar3 = s5Var.f37279c;
                    s5.t(jVar3);
                    boolean z12 = true;
                    try {
                        try {
                            cursor = jVar3.q().rawQuery("select timestamp from raw_events where app_id=? and name = '_f' limit 1;", new String[]{str2});
                        } catch (SQLiteException e11) {
                            e10 = e11;
                            z10 = false;
                        }
                        if (!cursor.moveToFirst()) {
                            cursor.close();
                            z12 = false;
                            if (z12) {
                                j jVar4 = s5Var.f37279c;
                                s5.t(jVar4);
                                jVar4.H(str2, bundle2);
                                return;
                            }
                            return;
                        }
                        long j10 = cursor.getLong(0);
                        ((mp.t) jVar3.zzb()).getClass();
                        if (System.currentTimeMillis() < j10 + 15000) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        try {
                            if (jVar3.u("select count(*) from raw_events where app_id=? and name not like '!_%' escape '!' limit 1;", new String[]{str2}, 0L) > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            cursor.close();
                        } catch (SQLiteException e12) {
                            e10 = e12;
                            jVar3.zzj().f37404i.b("Error checking backfill conditions", e10);
                            z11 = false;
                            if (z10) {
                            }
                            z12 = false;
                            if (z12) {
                            }
                        }
                        if (z10) {
                        }
                        z12 = false;
                        if (z12) {
                        }
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                    }
                }
            }
        });
    }
}
