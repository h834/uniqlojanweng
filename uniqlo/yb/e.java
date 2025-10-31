package yb;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.stetho.server.http.HttpStatus;
import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class e extends hb.b {

    /* renamed from: c, reason: collision with root package name */
    public Boolean f36905c;

    /* renamed from: d, reason: collision with root package name */
    public String f36906d;

    /* renamed from: e, reason: collision with root package name */
    public g f36907e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f36908f;

    public e(d2 d2Var) {
        super(d2Var);
        this.f36907e = new a3();
    }

    public static long x() {
        return b0.E.a(null).longValue();
    }

    public final boolean A() {
        if (this.f36905c == null) {
            Boolean t7 = t("app_measurement_lite");
            this.f36905c = t7;
            if (t7 == null) {
                this.f36905c = Boolean.FALSE;
            }
        }
        if (!this.f36905c.booleanValue() && ((d2) this.f15764b).f36890e) {
            return false;
        }
        return true;
    }

    public final String a(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            com.google.android.gms.common.internal.r.j(str3);
            return str3;
        } catch (ClassNotFoundException e10) {
            zzj().f37404i.b("Could not find SystemProperties class", e10);
            return "";
        } catch (IllegalAccessException e11) {
            zzj().f37404i.b("Could not access SystemProperties.get()", e11);
            return "";
        } catch (NoSuchMethodException e12) {
            zzj().f37404i.b("Could not find SystemProperties.get() method", e12);
            return "";
        } catch (InvocationTargetException e13) {
            zzj().f37404i.b("SystemProperties.get() threw an exception", e13);
            return "";
        }
    }

    public final double j(String str, k0<Double> k0Var) {
        if (TextUtils.isEmpty(str)) {
            return k0Var.a(null).doubleValue();
        }
        String a10 = this.f36907e.a(str, k0Var.f37063a);
        if (TextUtils.isEmpty(a10)) {
            return k0Var.a(null).doubleValue();
        }
        try {
            return k0Var.a(Double.valueOf(Double.parseDouble(a10))).doubleValue();
        } catch (NumberFormatException unused) {
            return k0Var.a(null).doubleValue();
        }
    }

    public final int k(String str, k0<Integer> k0Var, int i10, int i11) {
        return Math.max(Math.min(o(str, k0Var), i11), i10);
    }

    public final int l(String str, boolean z10) {
        if (!z10) {
            return HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
        }
        return k(str, b0.T, 100, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
    }

    public final boolean m(k0<Boolean> k0Var) {
        return v(null, k0Var);
    }

    public final Bundle n() {
        try {
            if (zza().getPackageManager() == null) {
                zzj().f37404i.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a10 = ob.c.a(zza()).a(128, zza().getPackageName());
            if (a10 == null) {
                zzj().f37404i.a("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            return a10.metaData;
        } catch (PackageManager.NameNotFoundException e10) {
            zzj().f37404i.b("Failed to load metadata: Package name not found", e10);
            return null;
        }
    }

    public final int o(String str, k0<Integer> k0Var) {
        if (TextUtils.isEmpty(str)) {
            return k0Var.a(null).intValue();
        }
        String a10 = this.f36907e.a(str, k0Var.f37063a);
        if (TextUtils.isEmpty(a10)) {
            return k0Var.a(null).intValue();
        }
        try {
            return k0Var.a(Integer.valueOf(Integer.parseInt(a10))).intValue();
        } catch (NumberFormatException unused) {
            return k0Var.a(null).intValue();
        }
    }

    public final int p(String str, boolean z10) {
        return Math.max(l(str, z10), 256);
    }

    public final long q(String str, k0<Long> k0Var) {
        if (TextUtils.isEmpty(str)) {
            return k0Var.a(null).longValue();
        }
        String a10 = this.f36907e.a(str, k0Var.f37063a);
        if (TextUtils.isEmpty(a10)) {
            return k0Var.a(null).longValue();
        }
        try {
            return k0Var.a(Long.valueOf(Long.parseLong(a10))).longValue();
        } catch (NumberFormatException unused) {
            return k0Var.a(null).longValue();
        }
    }

    public final c3 r(String str, boolean z10) {
        Object obj;
        com.google.android.gms.common.internal.r.f(str);
        Bundle n10 = n();
        if (n10 == null) {
            zzj().f37404i.a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = n10.get(str);
        }
        if (obj == null) {
            return c3.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return c3.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return c3.DENIED;
        }
        if (z10 && "eu_consent_policy".equals(obj)) {
            return c3.POLICY;
        }
        zzj().f37407r.b("Invalid manifest metadata for", str);
        return c3.UNINITIALIZED;
    }

    public final String s(String str, k0<String> k0Var) {
        if (TextUtils.isEmpty(str)) {
            return k0Var.a(null);
        }
        return k0Var.a(this.f36907e.a(str, k0Var.f37063a));
    }

    public final Boolean t(String str) {
        com.google.android.gms.common.internal.r.f(str);
        Bundle n10 = n();
        if (n10 == null) {
            zzj().f37404i.a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (!n10.containsKey(str)) {
            return null;
        }
        return Boolean.valueOf(n10.getBoolean(str));
    }

    public final boolean u(String str, k0<Boolean> k0Var) {
        return v(str, k0Var);
    }

    public final boolean v(String str, k0<Boolean> k0Var) {
        if (TextUtils.isEmpty(str)) {
            return k0Var.a(null).booleanValue();
        }
        String a10 = this.f36907e.a(str, k0Var.f37063a);
        if (TextUtils.isEmpty(a10)) {
            return k0Var.a(null).booleanValue();
        }
        return k0Var.a(Boolean.valueOf("1".equals(a10))).booleanValue();
    }

    public final boolean w(String str) {
        return "1".equals(this.f36907e.a(str, "measurement.event_sampling_enabled"));
    }

    public final boolean y() {
        Boolean t7 = t("google_analytics_automatic_screen_reporting_enabled");
        if (t7 != null && !t7.booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean z() {
        Boolean t7 = t("firebase_analytics_collection_deactivated");
        if (t7 != null && t7.booleanValue()) {
            return true;
        }
        return false;
    }
}
