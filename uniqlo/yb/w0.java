package yb;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzok;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class w0 extends y2 {

    /* renamed from: d, reason: collision with root package name */
    public char f37401d;

    /* renamed from: e, reason: collision with root package name */
    public long f37402e;

    /* renamed from: f, reason: collision with root package name */
    public String f37403f;

    /* renamed from: i, reason: collision with root package name */
    public final y0 f37404i;

    /* renamed from: p, reason: collision with root package name */
    public final y0 f37405p;

    /* renamed from: q, reason: collision with root package name */
    public final y0 f37406q;

    /* renamed from: r, reason: collision with root package name */
    public final y0 f37407r;

    /* renamed from: s, reason: collision with root package name */
    public final y0 f37408s;

    /* renamed from: t, reason: collision with root package name */
    public final y0 f37409t;
    public final y0 u;

    /* renamed from: v, reason: collision with root package name */
    public final y0 f37410v;

    /* renamed from: w, reason: collision with root package name */
    public final y0 f37411w;

    public w0(d2 d2Var) {
        super(d2Var);
        this.f37401d = (char) 0;
        this.f37402e = -1L;
        this.f37404i = new y0(this, 6, false, false);
        this.f37405p = new y0(this, 6, true, false);
        this.f37406q = new y0(this, 6, false, true);
        this.f37407r = new y0(this, 5, false, false);
        this.f37408s = new y0(this, 5, true, false);
        this.f37409t = new y0(this, 5, false, true);
        this.u = new y0(this, 4, false, false);
        this.f37410v = new y0(this, 3, false, false);
        this.f37411w = new y0(this, 2, false, false);
    }

    public static String m(Object obj, boolean z10) {
        String th2;
        String className;
        String str = "";
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i10 = 0;
        if (obj instanceof Long) {
            if (!z10) {
                return String.valueOf(obj);
            }
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) < 100) {
                return String.valueOf(obj);
            }
            if (String.valueOf(obj).charAt(0) == '-') {
                str = "-";
            }
            String valueOf = String.valueOf(Math.abs(l10.longValue()));
            return str + Math.round(Math.pow(10.0d, valueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (obj instanceof Throwable) {
            Throwable th3 = (Throwable) obj;
            if (z10) {
                th2 = th3.getClass().getName();
            } else {
                th2 = th3.toString();
            }
            StringBuilder sb2 = new StringBuilder(th2);
            String r10 = r(d2.class.getCanonicalName());
            StackTraceElement[] stackTrace = th3.getStackTrace();
            int length = stackTrace.length;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i10];
                if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && r(className).equals(r10)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
                i10++;
            }
            return sb2.toString();
        }
        if (obj instanceof x0) {
            return ((x0) obj).f37428a;
        }
        if (z10) {
            return "-";
        }
        return String.valueOf(obj);
    }

    public static String n(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String m4 = m(obj, z10);
        String m7 = m(obj2, z10);
        String m10 = m(obj3, z10);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(m4)) {
            sb2.append(str2);
            sb2.append(m4);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(m7)) {
            sb2.append(str2);
            sb2.append(m7);
        } else {
            str3 = str2;
        }
        if (!TextUtils.isEmpty(m10)) {
            sb2.append(str3);
            sb2.append(m10);
        }
        return sb2.toString();
    }

    public static x0 o(String str) {
        if (str == null) {
            return null;
        }
        return new x0(str);
    }

    public static String r(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf == -1) {
            if (zzok.zza() && b0.F0.a(null).booleanValue()) {
                return "";
            }
            return str;
        }
        return str.substring(0, lastIndexOf);
    }

    @Override // yb.y2
    public final boolean l() {
        return false;
    }

    public final void p(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && q(i10)) {
            Log.println(i10, y(), n(false, str, obj, obj2, obj3));
        }
        if (!z11 && i10 >= 5) {
            com.google.android.gms.common.internal.r.j(str);
            a2 a2Var = ((d2) this.f15764b).f36895r;
            if (a2Var == null) {
                Log.println(6, y(), "Scheduler not set. Not logging error/warn");
                return;
            }
            if (!a2Var.f37446c) {
                Log.println(6, y(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            if (i10 >= 9) {
                i10 = 8;
            }
            a2Var.r(new v0(this, i10, str, obj, obj2, obj3));
        }
    }

    public final boolean q(int i10) {
        return Log.isLoggable(y(), i10);
    }

    public final y0 s() {
        return this.f37410v;
    }

    public final y0 t() {
        return this.f37404i;
    }

    public final y0 u() {
        return this.f37411w;
    }

    public final y0 v() {
        return this.f37407r;
    }

    public final y0 w() {
        return this.f37409t;
    }

    public final String x() {
        long abs;
        Pair<String, Long> pair;
        if (g().f36991i == null) {
            return null;
        }
        m1 m1Var = g().f36991i;
        i1 i1Var = m1Var.f37139e;
        i1Var.i();
        i1Var.i();
        long j10 = m1Var.f37139e.t().getLong(m1Var.f37135a, 0L);
        if (j10 == 0) {
            m1Var.a();
            abs = 0;
        } else {
            ((mp.t) i1Var.zzb()).getClass();
            abs = Math.abs(j10 - System.currentTimeMillis());
        }
        long j11 = m1Var.f37138d;
        if (abs >= j11) {
            if (abs > (j11 << 1)) {
                m1Var.a();
            } else {
                String string = i1Var.t().getString(m1Var.f37137c, null);
                long j12 = i1Var.t().getLong(m1Var.f37136b, 0L);
                m1Var.a();
                if (string != null && j12 > 0) {
                    pair = new Pair<>(string, Long.valueOf(j12));
                } else {
                    pair = i1.J;
                }
                if (pair != null || pair == i1.J) {
                    return null;
                }
                return ag.x.h(String.valueOf(pair.second), ":", (String) pair.first);
            }
        }
        pair = null;
        if (pair != null) {
        }
        return null;
    }

    public final String y() {
        String str;
        String str2;
        synchronized (this) {
            if (this.f37403f == null) {
                Object obj = this.f15764b;
                if (((d2) obj).f36889d != null) {
                    str2 = ((d2) obj).f36889d;
                } else {
                    str2 = "FA";
                }
                this.f37403f = str2;
            }
            com.google.android.gms.common.internal.r.j(this.f37403f);
            str = this.f37403f;
        }
        return str;
    }
}
