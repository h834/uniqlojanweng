package yb;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class i1 extends y2 {
    public static final Pair<String, Long> J = new Pair<>("", 0L);
    public final j1 A;
    public boolean B;
    public final g1 C;
    public final g1 D;
    public final j1 E;
    public final l1 F;
    public final l1 G;
    public final j1 H;
    public final k1 I;

    /* renamed from: d, reason: collision with root package name */
    public SharedPreferences f36988d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f36989e;

    /* renamed from: f, reason: collision with root package name */
    public SharedPreferences f36990f;

    /* renamed from: i, reason: collision with root package name */
    public m1 f36991i;

    /* renamed from: p, reason: collision with root package name */
    public final j1 f36992p;

    /* renamed from: q, reason: collision with root package name */
    public final l1 f36993q;

    /* renamed from: r, reason: collision with root package name */
    public String f36994r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f36995s;

    /* renamed from: t, reason: collision with root package name */
    public long f36996t;
    public final j1 u;

    /* renamed from: v, reason: collision with root package name */
    public final g1 f36997v;

    /* renamed from: w, reason: collision with root package name */
    public final l1 f36998w;

    /* renamed from: x, reason: collision with root package name */
    public final k1 f36999x;

    /* renamed from: y, reason: collision with root package name */
    public final g1 f37000y;

    /* renamed from: z, reason: collision with root package name */
    public final j1 f37001z;

    public i1(d2 d2Var) {
        super(d2Var);
        this.f36989e = new Object();
        this.u = new j1(this, "session_timeout", 1800000L);
        this.f36997v = new g1(this, "start_new_session", true);
        this.f37001z = new j1(this, "last_pause_time", 0L);
        this.A = new j1(this, "session_id", 0L);
        this.f36998w = new l1(this, "non_personalized_ads");
        this.f36999x = new k1(this, "last_received_uri_timestamps_by_source");
        this.f37000y = new g1(this, "allow_remote_dynamite", false);
        this.f36992p = new j1(this, "first_open_time", 0L);
        com.google.android.gms.common.internal.r.f("app_install_time");
        this.f36993q = new l1(this, "app_instance_id");
        this.C = new g1(this, "app_backgrounded", false);
        this.D = new g1(this, "deep_link_retrieval_complete", false);
        this.E = new j1(this, "deep_link_retrieval_attempts", 0L);
        this.F = new l1(this, "firebase_feature_rollouts");
        this.G = new l1(this, "deferred_attribution_cache");
        this.H = new j1(this, "deferred_attribution_cache_timestamp", 0L);
        this.I = new k1(this, "default_event_parameters");
    }

    @Override // yb.y2
    public final boolean l() {
        return true;
    }

    public final void m(SparseArray<Long> sparseArray) {
        int[] iArr = new int[sparseArray.size()];
        long[] jArr = new long[sparseArray.size()];
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            iArr[i10] = sparseArray.keyAt(i10);
            jArr[i10] = sparseArray.valueAt(i10).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        this.f36999x.b(bundle);
    }

    public final void n(Boolean bool) {
        i();
        SharedPreferences.Editor edit = t().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    public final boolean o(int i10) {
        return z2.i(i10, t().getInt("consent_source", 100));
    }

    public final boolean p(long j10) {
        if (j10 - this.u.a() > this.f37001z.a()) {
            return true;
        }
        return false;
    }

    public final void q() {
        SharedPreferences sharedPreferences = zza().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f36988d = sharedPreferences;
        boolean z10 = sharedPreferences.getBoolean("has_been_opened", false);
        this.B = z10;
        if (!z10) {
            SharedPreferences.Editor edit = this.f36988d.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.f36991i = new m1(this, Math.max(0L, b0.f36787d.a(null).longValue()));
    }

    public final void r(boolean z10) {
        i();
        w0 zzj = zzj();
        zzj.f37411w.b("App measurement setting deferred collection", Boolean.valueOf(z10));
        SharedPreferences.Editor edit = t().edit();
        edit.putBoolean("deferred_analytics_collection", z10);
        edit.apply();
    }

    public final SharedPreferences s() {
        i();
        j();
        if (this.f36990f == null) {
            synchronized (this.f36989e) {
                if (this.f36990f == null) {
                    String str = zza().getPackageName() + "_preferences";
                    zzj().f37411w.b("Default prefs file", str);
                    this.f36990f = zza().getSharedPreferences(str, 0);
                }
            }
        }
        return this.f36990f;
    }

    public final SharedPreferences t() {
        i();
        j();
        com.google.android.gms.common.internal.r.j(this.f36988d);
        return this.f36988d;
    }

    public final SparseArray<Long> u() {
        Bundle a10 = this.f36999x.a();
        int[] intArray = a10.getIntArray("uriSources");
        long[] longArray = a10.getLongArray("uriTimestamps");
        if (intArray != null && longArray != null) {
            if (intArray.length != longArray.length) {
                zzj().f37404i.a("Trigger URI source and timestamp array lengths do not match");
                return new SparseArray<>();
            }
            SparseArray<Long> sparseArray = new SparseArray<>();
            for (int i10 = 0; i10 < intArray.length; i10++) {
                sparseArray.put(intArray[i10], Long.valueOf(longArray[i10]));
            }
            return sparseArray;
        }
        return new SparseArray<>();
    }

    public final r v() {
        i();
        return r.c(t().getString("dma_consent_settings", null));
    }

    public final z2 w() {
        i();
        return z2.d(t().getInt("consent_source", 100), t().getString("consent_settings", "G1"));
    }

    public final Boolean x() {
        i();
        if (t().contains("measurement_enabled")) {
            return Boolean.valueOf(t().getBoolean("measurement_enabled", true));
        }
        return null;
    }
}
