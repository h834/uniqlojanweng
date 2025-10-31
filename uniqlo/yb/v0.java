package yb;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class v0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37366a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37367b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37368c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37370e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f37371f;

    public v0(w0 w0Var, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f37366a = i10;
        this.f37367b = str;
        this.f37368c = obj;
        this.f37369d = obj2;
        this.f37370e = obj3;
        this.f37371f = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        i1 i1Var = ((d2) this.f37371f.f15764b).f36893p;
        d2.c(i1Var);
        if (!i1Var.f37446c) {
            Log.println(6, this.f37371f.y(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        w0 w0Var = this.f37371f;
        boolean z11 = true;
        if (w0Var.f37401d == 0) {
            e e10 = w0Var.e();
            if (e10.f36908f == null) {
                synchronized (e10) {
                    if (e10.f36908f == null) {
                        ApplicationInfo applicationInfo = e10.zza().getApplicationInfo();
                        String a10 = mb.i.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            if (str != null && str.equals(a10)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            e10.f36908f = Boolean.valueOf(z10);
                        }
                        if (e10.f36908f == null) {
                            e10.f36908f = Boolean.TRUE;
                            e10.zzj().f37404i.a("My process not in the list of running processes");
                        }
                    }
                }
            }
            if (e10.f36908f.booleanValue()) {
                this.f37371f.f37401d = 'C';
            } else {
                this.f37371f.f37401d = 'c';
            }
        }
        w0 w0Var2 = this.f37371f;
        if (w0Var2.f37402e < 0) {
            w0Var2.f37402e = 106000L;
        }
        char charAt = "01VDIWEA?".charAt(this.f37366a);
        w0 w0Var3 = this.f37371f;
        char c10 = w0Var3.f37401d;
        long j10 = w0Var3.f37402e;
        String n10 = w0.n(true, this.f37367b, this.f37368c, this.f37369d, this.f37370e);
        StringBuilder sb2 = new StringBuilder("2");
        sb2.append(charAt);
        sb2.append(c10);
        sb2.append(j10);
        String n11 = a0.a.n(sb2, ":", n10);
        if (n11.length() > 1024) {
            n11 = this.f37367b.substring(0, 1024);
        }
        m1 m1Var = i1Var.f36991i;
        if (m1Var != null) {
            i1 i1Var2 = m1Var.f37139e;
            i1Var2.i();
            if (m1Var.f37139e.t().getLong(m1Var.f37135a, 0L) == 0) {
                m1Var.a();
            }
            if (n11 == null) {
                n11 = "";
            }
            SharedPreferences t7 = i1Var2.t();
            String str2 = m1Var.f37136b;
            long j11 = t7.getLong(str2, 0L);
            String str3 = m1Var.f37137c;
            if (j11 <= 0) {
                SharedPreferences.Editor edit = i1Var2.t().edit();
                edit.putString(str3, n11);
                edit.putLong(str2, 1L);
                edit.apply();
                return;
            }
            long j12 = j11 + 1;
            if ((i1Var2.h().z0().nextLong() & Long.MAX_VALUE) >= Long.MAX_VALUE / j12) {
                z11 = false;
            }
            SharedPreferences.Editor edit2 = i1Var2.t().edit();
            if (z11) {
                edit2.putString(str3, n11);
            }
            edit2.putLong(str2, j12);
            edit2.apply();
        }
    }
}
