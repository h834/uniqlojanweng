package pg;

import com.google.firebase.perf.config.RemoteConfigManager;
import java.util.concurrent.Executors;

/* compiled from: ConfigResolver.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final rg.a f27463d = rg.a.d();

    /* renamed from: e, reason: collision with root package name */
    public static volatile a f27464e;

    /* renamed from: a, reason: collision with root package name */
    public final RemoteConfigManager f27465a = RemoteConfigManager.getInstance();

    /* renamed from: b, reason: collision with root package name */
    public com.google.firebase.perf.util.e f27466b = new com.google.firebase.perf.util.e();

    /* renamed from: c, reason: collision with root package name */
    public final v f27467c;

    public a() {
        v vVar;
        rg.a aVar = v.f27489c;
        synchronized (v.class) {
            if (v.f27490d == null) {
                v.f27490d = new v(Executors.newSingleThreadExecutor());
            }
            vVar = v.f27490d;
        }
        this.f27467c = vVar;
    }

    public static synchronized a e() {
        a aVar;
        synchronized (a.class) {
            if (f27464e == null) {
                f27464e = new a();
            }
            aVar = f27464e;
        }
        return aVar;
    }

    public static boolean m(long j10) {
        if (j10 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean n(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(";")) {
            String trim = str2.trim();
            Boolean bool = ng.a.f24416a;
            if (trim.equals("21.0.2")) {
                return true;
            }
        }
        return false;
    }

    public static boolean o(long j10) {
        if (j10 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean q(double d5) {
        if (0.0d <= d5 && d5 <= 1.0d) {
            return true;
        }
        return false;
    }

    public final com.google.firebase.perf.util.f<Boolean> a(androidx.datastore.preferences.protobuf.f fVar) {
        v vVar = this.f27467c;
        String a10 = fVar.a();
        if (a10 == null) {
            vVar.getClass();
            v.f27489c.a("Key is null when getting boolean value on device cache.");
            return new com.google.firebase.perf.util.f<>();
        }
        if (vVar.f27491a == null) {
            vVar.b(v.a());
            if (vVar.f27491a == null) {
                return new com.google.firebase.perf.util.f<>();
            }
        }
        if (!vVar.f27491a.contains(a10)) {
            return new com.google.firebase.perf.util.f<>();
        }
        try {
            return new com.google.firebase.perf.util.f<>(Boolean.valueOf(vVar.f27491a.getBoolean(a10, false)));
        } catch (ClassCastException e10) {
            v.f27489c.b("Key %s from sharedPreferences has type other than long: %s", a10, e10.getMessage());
            return new com.google.firebase.perf.util.f<>();
        }
    }

    public final com.google.firebase.perf.util.f<Double> b(androidx.datastore.preferences.protobuf.f fVar) {
        v vVar = this.f27467c;
        String a10 = fVar.a();
        if (a10 == null) {
            vVar.getClass();
            v.f27489c.a("Key is null when getting double value on device cache.");
            return new com.google.firebase.perf.util.f<>();
        }
        if (vVar.f27491a == null) {
            vVar.b(v.a());
            if (vVar.f27491a == null) {
                return new com.google.firebase.perf.util.f<>();
            }
        }
        if (!vVar.f27491a.contains(a10)) {
            return new com.google.firebase.perf.util.f<>();
        }
        try {
            try {
                return new com.google.firebase.perf.util.f<>(Double.valueOf(Double.longBitsToDouble(vVar.f27491a.getLong(a10, 0L))));
            } catch (ClassCastException unused) {
                return new com.google.firebase.perf.util.f<>(Double.valueOf(Float.valueOf(vVar.f27491a.getFloat(a10, 0.0f)).doubleValue()));
            }
        } catch (ClassCastException e10) {
            v.f27489c.b("Key %s from sharedPreferences has type other than double: %s", a10, e10.getMessage());
            return new com.google.firebase.perf.util.f<>();
        }
    }

    public final com.google.firebase.perf.util.f<Long> c(androidx.datastore.preferences.protobuf.f fVar) {
        v vVar = this.f27467c;
        String a10 = fVar.a();
        if (a10 == null) {
            vVar.getClass();
            v.f27489c.a("Key is null when getting long value on device cache.");
            return new com.google.firebase.perf.util.f<>();
        }
        if (vVar.f27491a == null) {
            vVar.b(v.a());
            if (vVar.f27491a == null) {
                return new com.google.firebase.perf.util.f<>();
            }
        }
        if (!vVar.f27491a.contains(a10)) {
            return new com.google.firebase.perf.util.f<>();
        }
        try {
            return new com.google.firebase.perf.util.f<>(Long.valueOf(vVar.f27491a.getLong(a10, 0L)));
        } catch (ClassCastException e10) {
            v.f27489c.b("Key %s from sharedPreferences has type other than long: %s", a10, e10.getMessage());
            return new com.google.firebase.perf.util.f<>();
        }
    }

    public final com.google.firebase.perf.util.f<String> d(androidx.datastore.preferences.protobuf.f fVar) {
        v vVar = this.f27467c;
        String a10 = fVar.a();
        if (a10 == null) {
            vVar.getClass();
            v.f27489c.a("Key is null when getting String value on device cache.");
            return new com.google.firebase.perf.util.f<>();
        }
        if (vVar.f27491a == null) {
            vVar.b(v.a());
            if (vVar.f27491a == null) {
                return new com.google.firebase.perf.util.f<>();
            }
        }
        if (!vVar.f27491a.contains(a10)) {
            return new com.google.firebase.perf.util.f<>();
        }
        try {
            return new com.google.firebase.perf.util.f<>(vVar.f27491a.getString(a10, ""));
        } catch (ClassCastException e10) {
            v.f27489c.b("Key %s from sharedPreferences has type other than String: %s", a10, e10.getMessage());
            return new com.google.firebase.perf.util.f<>();
        }
    }

    public final boolean f() {
        d dVar;
        synchronized (d.class) {
            if (d.f27470b == null) {
                d.f27470b = new d();
            }
            dVar = d.f27470b;
        }
        com.google.firebase.perf.util.f<Boolean> h = h(dVar);
        if (h.b()) {
            return h.a().booleanValue();
        }
        com.google.firebase.perf.util.f<Boolean> fVar = this.f27465a.getBoolean("fpr_experiment_app_start_ttid");
        if (fVar.b()) {
            this.f27467c.f("com.google.firebase.perf.ExperimentTTID", fVar.a().booleanValue());
            return fVar.a().booleanValue();
        }
        com.google.firebase.perf.util.f<Boolean> a10 = a(dVar);
        if (a10.b()) {
            return a10.a().booleanValue();
        }
        return false;
    }

    public final Boolean g() {
        b bVar;
        Boolean bool;
        c cVar;
        synchronized (b.class) {
            if (b.f27468b == null) {
                b.f27468b = new b();
            }
            bVar = b.f27468b;
        }
        com.google.firebase.perf.util.f<Boolean> h = h(bVar);
        if (h.b()) {
            bool = h.a();
        } else {
            bool = Boolean.FALSE;
        }
        if (bool.booleanValue()) {
            return Boolean.FALSE;
        }
        synchronized (c.class) {
            if (c.f27469b == null) {
                c.f27469b = new c();
            }
            cVar = c.f27469b;
        }
        com.google.firebase.perf.util.f<Boolean> a10 = a(cVar);
        if (a10.b()) {
            return a10.a();
        }
        com.google.firebase.perf.util.f<Boolean> h10 = h(cVar);
        if (h10.b()) {
            return h10.a();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.Bundle, android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.os.Bundle, android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [rg.a] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.google.firebase.perf.util.f<java.lang.Boolean>] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.google.firebase.perf.util.f<Boolean> h(androidx.datastore.preferences.protobuf.f fVar) {
        boolean z10;
        com.google.firebase.perf.util.e eVar = this.f27466b;
        ?? b9 = fVar.b();
        if (b9 != 0) {
            if (eVar.f10108a.containsKey(b9)) {
                z10 = true;
                if (z10) {
                    return new com.google.firebase.perf.util.f<>();
                }
                try {
                    Boolean bool = (Boolean) eVar.f10108a.get(b9);
                    if (bool == null) {
                        b9 = new com.google.firebase.perf.util.f();
                    } else {
                        b9 = new com.google.firebase.perf.util.f(bool);
                    }
                    return b9;
                } catch (ClassCastException e10) {
                    com.google.firebase.perf.util.e.f10107b.b("Metadata key %s contains type other than boolean: %s", new Object[]{b9, e10.getMessage()});
                    return new com.google.firebase.perf.util.f<>();
                }
            }
        } else {
            eVar.getClass();
        }
        z10 = false;
        if (z10) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.google.firebase.perf.util.f<Double> i(androidx.datastore.preferences.protobuf.f fVar) {
        boolean z10;
        com.google.firebase.perf.util.e eVar = this.f27466b;
        String b9 = fVar.b();
        if (b9 != null) {
            if (eVar.f10108a.containsKey(b9)) {
                z10 = true;
                if (z10) {
                    return new com.google.firebase.perf.util.f<>();
                }
                Object obj = eVar.f10108a.get(b9);
                if (obj == null) {
                    return new com.google.firebase.perf.util.f<>();
                }
                if (obj instanceof Float) {
                    return new com.google.firebase.perf.util.f<>(Double.valueOf(((Float) obj).doubleValue()));
                }
                if (obj instanceof Double) {
                    return new com.google.firebase.perf.util.f<>((Double) obj);
                }
                com.google.firebase.perf.util.e.f10107b.b("Metadata key %s contains type other than double: %s", b9);
                return new com.google.firebase.perf.util.f<>();
            }
        } else {
            eVar.getClass();
        }
        z10 = false;
        if (z10) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0020 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.Bundle, android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.os.Bundle, android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v14, types: [com.google.firebase.perf.util.f] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [rg.a] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.firebase.perf.util.f] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.google.firebase.perf.util.f] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.google.firebase.perf.util.f<Long> j(androidx.datastore.preferences.protobuf.f fVar) {
        boolean z10;
        com.google.firebase.perf.util.e eVar = this.f27466b;
        ?? b9 = fVar.b();
        if (b9 != 0) {
            if (eVar.f10108a.containsKey(b9)) {
                z10 = true;
                if (z10) {
                    b9 = new com.google.firebase.perf.util.f();
                } else {
                    try {
                        Integer num = (Integer) eVar.f10108a.get(b9);
                        if (num == null) {
                            b9 = new com.google.firebase.perf.util.f();
                        } else {
                            b9 = new com.google.firebase.perf.util.f(num);
                        }
                    } catch (ClassCastException e10) {
                        com.google.firebase.perf.util.e.f10107b.b("Metadata key %s contains type other than int: %s", new Object[]{b9, e10.getMessage()});
                        b9 = new com.google.firebase.perf.util.f();
                    }
                }
                if (!b9.b()) {
                    return new com.google.firebase.perf.util.f<>(Long.valueOf(((Integer) b9.a()).intValue()));
                }
                return new com.google.firebase.perf.util.f<>();
            }
        } else {
            eVar.getClass();
        }
        z10 = false;
        if (z10) {
        }
        if (!b9.b()) {
        }
    }

    public final long k() {
        j jVar;
        boolean z10;
        synchronized (j.class) {
            if (j.f27477b == null) {
                j.f27477b = new j();
            }
            jVar = j.f27477b;
        }
        com.google.firebase.perf.util.f<Long> l10 = l(jVar);
        boolean z11 = true;
        if (l10.b()) {
            if (l10.a().longValue() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f27467c.c(l10.a().longValue(), "com.google.firebase.perf.TimeLimitSec");
                return l10.a().longValue();
            }
        }
        com.google.firebase.perf.util.f<Long> c10 = c(jVar);
        if (c10.b()) {
            if (c10.a().longValue() <= 0) {
                z11 = false;
            }
            if (z11) {
                return c10.a().longValue();
            }
        }
        Long l11 = 600L;
        return l11.longValue();
    }

    public final com.google.firebase.perf.util.f<Long> l(androidx.datastore.preferences.protobuf.f fVar) {
        return this.f27465a.getLong(fVar.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p() {
        l lVar;
        boolean z10;
        boolean z11;
        k kVar;
        boolean n10;
        Boolean g4 = g();
        if (g4 != null && !g4.booleanValue()) {
            return false;
        }
        synchronized (l.class) {
            if (l.f27479b == null) {
                l.f27479b = new l();
            }
            lVar = l.f27479b;
        }
        RemoteConfigManager remoteConfigManager = this.f27465a;
        lVar.getClass();
        com.google.firebase.perf.util.f<Boolean> fVar = remoteConfigManager.getBoolean("fpr_enabled");
        if (fVar.b()) {
            if (this.f27465a.isLastFetchFailed()) {
                z10 = false;
            } else {
                this.f27467c.f("com.google.firebase.perf.SdkEnabled", fVar.a().booleanValue());
                z10 = fVar.a().booleanValue();
            }
        } else {
            com.google.firebase.perf.util.f<Boolean> a10 = a(lVar);
            if (a10.b()) {
                z10 = a10.a().booleanValue();
            } else {
                z10 = true;
            }
        }
        if (z10) {
            synchronized (k.class) {
                if (k.f27478b == null) {
                    k.f27478b = new k();
                }
                kVar = k.f27478b;
            }
            RemoteConfigManager remoteConfigManager2 = this.f27465a;
            kVar.getClass();
            com.google.firebase.perf.util.f<String> string = remoteConfigManager2.getString("fpr_disabled_android_versions");
            if (string.b()) {
                this.f27467c.e("com.google.firebase.perf.SdkDisabledVersions", string.a());
                n10 = n(string.a());
            } else {
                com.google.firebase.perf.util.f<String> d5 = d(kVar);
                if (d5.b()) {
                    n10 = n(d5.a());
                } else {
                    n10 = n("");
                }
            }
            if (!n10) {
                z11 = true;
                if (z11) {
                    return false;
                }
                return true;
            }
        }
        z11 = false;
        if (z11) {
        }
    }
}
