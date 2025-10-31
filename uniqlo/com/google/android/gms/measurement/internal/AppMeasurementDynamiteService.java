package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.p0;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.zzdm;
import com.google.android.gms.internal.measurement.zzdo;
import com.google.android.gms.internal.measurement.zzdp;
import com.google.android.gms.internal.measurement.zzdu;
import com.google.android.gms.internal.measurement.zzdw;
import com.google.android.gms.internal.measurement.zzpu;
import eb.n;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import sa.q;
import yb.a2;
import yb.b0;
import yb.b4;
import yb.d2;
import yb.e3;
import yb.e6;
import yb.f2;
import yb.f3;
import yb.h0;
import yb.i3;
import yb.j2;
import yb.j3;
import yb.j4;
import yb.k4;
import yb.l3;
import yb.o3;
import yb.r3;
import yb.t3;
import yb.v2;
import yb.w0;
import yb.w3;
import yb.x3;
import yb.y;
import yb.y0;
import yb.y1;
import yb.z;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.1.2 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends zzdm {

    /* renamed from: a, reason: collision with root package name */
    public d2 f8906a = null;

    /* renamed from: b, reason: collision with root package name */
    public final w.b f8907b = new w.b();

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.1.2 */
    /* loaded from: classes.dex */
    public class a implements f3 {

        /* renamed from: a, reason: collision with root package name */
        public final zzdp f8908a;

        public a(zzdp zzdpVar) {
            this.f8908a = zzdpVar;
        }

        public final void a(String str, String str2, Bundle bundle, long j10) {
            try {
                this.f8908a.zza(str, str2, bundle, j10);
            } catch (RemoteException e10) {
                d2 d2Var = AppMeasurementDynamiteService.this.f8906a;
                if (d2Var != null) {
                    w0 w0Var = d2Var.f36894q;
                    d2.d(w0Var);
                    w0Var.f37407r.b("Event interceptor threw exception", e10);
                }
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.1.2 */
    /* loaded from: classes.dex */
    public class b implements e3 {

        /* renamed from: a, reason: collision with root package name */
        public final zzdp f8910a;

        public b(zzdp zzdpVar) {
            this.f8910a = zzdpVar;
        }

        @Override // yb.e3
        public final void a(String str, String str2, Bundle bundle, long j10) {
            try {
                this.f8910a.zza(str, str2, bundle, j10);
            } catch (RemoteException e10) {
                d2 d2Var = AppMeasurementDynamiteService.this.f8906a;
                if (d2Var != null) {
                    w0 w0Var = d2Var.f36894q;
                    d2.d(w0Var);
                    w0Var.f37407r.b("Event listener threw exception", e10);
                }
            }
        }
    }

    public final void b() {
        if (this.f8906a != null) {
        } else {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void beginAdUnitExposure(@NonNull String str, long j10) {
        b();
        this.f8906a.h().q(j10, str);
    }

    public final void c(String str, zzdo zzdoVar) {
        b();
        e6 e6Var = this.f8906a.f36897t;
        d2.c(e6Var);
        e6Var.I(str, zzdoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.w(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void clearMeasurementEnabled(long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.p();
        i3Var.zzl().r(new n(i3Var, (Object) null, 3));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void endAdUnitExposure(@NonNull String str, long j10) {
        b();
        this.f8906a.h().u(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void generateEventId(zzdo zzdoVar) {
        b();
        e6 e6Var = this.f8906a.f36897t;
        d2.c(e6Var);
        long v02 = e6Var.v0();
        b();
        e6 e6Var2 = this.f8906a.f36897t;
        d2.c(e6Var2);
        e6Var2.D(zzdoVar, v02);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getAppInstanceId(zzdo zzdoVar) {
        b();
        a2 a2Var = this.f8906a.f36895r;
        d2.d(a2Var);
        a2Var.r(new f2(this, zzdoVar, 0));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getCachedAppInstanceId(zzdo zzdoVar) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        c(i3Var.f37009p.get(), zzdoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getConditionalUserProperties(String str, String str2, zzdo zzdoVar) {
        b();
        a2 a2Var = this.f8906a.f36895r;
        d2.d(a2Var);
        a2Var.r(new o3(this, zzdoVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getCurrentScreenClass(zzdo zzdoVar) {
        String str;
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        j4 j4Var = ((d2) i3Var.f15764b).f36899w;
        d2.b(j4Var);
        k4 k4Var = j4Var.f37049d;
        if (k4Var != null) {
            str = k4Var.f37076b;
        } else {
            str = null;
        }
        c(str, zzdoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getCurrentScreenName(zzdo zzdoVar) {
        String str;
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        j4 j4Var = ((d2) i3Var.f15764b).f36899w;
        d2.b(j4Var);
        k4 k4Var = j4Var.f37049d;
        if (k4Var != null) {
            str = k4Var.f37075a;
        } else {
            str = null;
        }
        c(str, zzdoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getGmpAppId(zzdo zzdoVar) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        String str = ((d2) i3Var.f15764b).f36887b;
        if (str == null) {
            try {
                Context zza = i3Var.zza();
                String str2 = ((d2) i3Var.f15764b).A;
                r.j(zza);
                Resources resources = zza.getResources();
                if (TextUtils.isEmpty(str2)) {
                    str2 = y1.a(zza);
                }
                int identifier = resources.getIdentifier("google_app_id", "string", str2);
                if (identifier != 0) {
                    try {
                        str = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            } catch (IllegalStateException e10) {
                w0 w0Var = ((d2) i3Var.f15764b).f36894q;
                d2.d(w0Var);
                w0Var.f37404i.b("getGoogleAppId failed with exception", e10);
            }
            str = null;
        }
        c(str, zzdoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getMaxUserProperties(String str, zzdo zzdoVar) {
        b();
        d2.b(this.f8906a.f36900x);
        r.f(str);
        b();
        e6 e6Var = this.f8906a.f36897t;
        d2.c(e6Var);
        e6Var.C(zzdoVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getSessionId(zzdo zzdoVar) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.zzl().r(new p0(2, i3Var, zzdoVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getTestFlag(zzdo zzdoVar, int i10) {
        b();
        if (i10 != 0) {
            int i11 = 1;
            if (i10 != 1) {
                int i12 = 2;
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            e6 e6Var = this.f8906a.f36897t;
                            d2.c(e6Var);
                            i3 i3Var = this.f8906a.f36900x;
                            d2.b(i3Var);
                            AtomicReference atomicReference = new AtomicReference();
                            e6Var.G(zzdoVar, ((Boolean) i3Var.zzl().m(atomicReference, 15000L, "boolean test flag value", new j3(i3Var, atomicReference, i11))).booleanValue());
                            return;
                        }
                        return;
                    }
                    e6 e6Var2 = this.f8906a.f36897t;
                    d2.c(e6Var2);
                    i3 i3Var2 = this.f8906a.f36900x;
                    d2.b(i3Var2);
                    AtomicReference atomicReference2 = new AtomicReference();
                    e6Var2.C(zzdoVar, ((Integer) i3Var2.zzl().m(atomicReference2, 15000L, "int test flag value", new q(6, i3Var2, atomicReference2))).intValue());
                    return;
                }
                e6 e6Var3 = this.f8906a.f36897t;
                d2.c(e6Var3);
                i3 i3Var3 = this.f8906a.f36900x;
                d2.b(i3Var3);
                AtomicReference atomicReference3 = new AtomicReference();
                double doubleValue = ((Double) i3Var3.zzl().m(atomicReference3, 15000L, "double test flag value", new j2(i3Var3, atomicReference3, i12))).doubleValue();
                Bundle bundle = new Bundle();
                bundle.putDouble("r", doubleValue);
                try {
                    zzdoVar.zza(bundle);
                    return;
                } catch (RemoteException e10) {
                    w0 w0Var = ((d2) e6Var3.f15764b).f36894q;
                    d2.d(w0Var);
                    w0Var.f37407r.b("Error returning double value to wrapper", e10);
                    return;
                }
            }
            e6 e6Var4 = this.f8906a.f36897t;
            d2.c(e6Var4);
            i3 i3Var4 = this.f8906a.f36900x;
            d2.b(i3Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            e6Var4.D(zzdoVar, ((Long) i3Var4.zzl().m(atomicReference4, 15000L, "long test flag value", new w3(i3Var4, atomicReference4, i11))).longValue());
            return;
        }
        e6 e6Var5 = this.f8906a.f36897t;
        d2.c(e6Var5);
        i3 i3Var5 = this.f8906a.f36900x;
        d2.b(i3Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        e6Var5.I((String) i3Var5.zzl().m(atomicReference5, 15000L, "String test flag value", new w3(i3Var5, atomicReference5, 0)), zzdoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void getUserProperties(String str, String str2, boolean z10, zzdo zzdoVar) {
        b();
        a2 a2Var = this.f8906a.f36895r;
        d2.d(a2Var);
        a2Var.r(new v2(this, zzdoVar, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void initForTests(@NonNull Map map) {
        b();
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void initialize(pb.a aVar, zzdw zzdwVar, long j10) {
        d2 d2Var = this.f8906a;
        if (d2Var == null) {
            Context context = (Context) pb.b.c(aVar);
            r.j(context);
            this.f8906a = d2.a(context, zzdwVar, Long.valueOf(j10));
        } else {
            w0 w0Var = d2Var.f36894q;
            d2.d(w0Var);
            w0Var.f37407r.a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void isDataCollectionEnabled(zzdo zzdoVar) {
        b();
        a2 a2Var = this.f8906a.f36895r;
        d2.d(a2Var);
        a2Var.r(new f2(this, zzdoVar, 1));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z10, boolean z11, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.y(str, str2, bundle, z10, z11, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzdo zzdoVar, long j10) {
        Bundle bundle2;
        b();
        r.f(str2);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        z zVar = new z(str2, new y(bundle), "app", j10);
        a2 a2Var = this.f8906a.f36895r;
        d2.d(a2Var);
        a2Var.r(new o3(this, zzdoVar, zVar, str));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void logHealthData(int i10, @NonNull String str, @NonNull pb.a aVar, @NonNull pb.a aVar2, @NonNull pb.a aVar3) {
        Object c10;
        Object c11;
        b();
        Object obj = null;
        if (aVar == null) {
            c10 = null;
        } else {
            c10 = pb.b.c(aVar);
        }
        if (aVar2 == null) {
            c11 = null;
        } else {
            c11 = pb.b.c(aVar2);
        }
        if (aVar3 != null) {
            obj = pb.b.c(aVar3);
        }
        w0 w0Var = this.f8906a.f36894q;
        d2.d(w0Var);
        w0Var.p(i10, true, false, str, c10, c11, obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void onActivityCreated(@NonNull pb.a aVar, @NonNull Bundle bundle, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        b4 b4Var = i3Var.f37005d;
        if (b4Var != null) {
            i3 i3Var2 = this.f8906a.f36900x;
            d2.b(i3Var2);
            i3Var2.J();
            b4Var.onActivityCreated((Activity) pb.b.c(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void onActivityDestroyed(@NonNull pb.a aVar, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        b4 b4Var = i3Var.f37005d;
        if (b4Var != null) {
            i3 i3Var2 = this.f8906a.f36900x;
            d2.b(i3Var2);
            i3Var2.J();
            b4Var.onActivityDestroyed((Activity) pb.b.c(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void onActivityPaused(@NonNull pb.a aVar, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        b4 b4Var = i3Var.f37005d;
        if (b4Var != null) {
            i3 i3Var2 = this.f8906a.f36900x;
            d2.b(i3Var2);
            i3Var2.J();
            b4Var.onActivityPaused((Activity) pb.b.c(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void onActivityResumed(@NonNull pb.a aVar, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        b4 b4Var = i3Var.f37005d;
        if (b4Var != null) {
            i3 i3Var2 = this.f8906a.f36900x;
            d2.b(i3Var2);
            i3Var2.J();
            b4Var.onActivityResumed((Activity) pb.b.c(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void onActivitySaveInstanceState(pb.a aVar, zzdo zzdoVar, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        b4 b4Var = i3Var.f37005d;
        Bundle bundle = new Bundle();
        if (b4Var != null) {
            i3 i3Var2 = this.f8906a.f36900x;
            d2.b(i3Var2);
            i3Var2.J();
            b4Var.onActivitySaveInstanceState((Activity) pb.b.c(aVar), bundle);
        }
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = this.f8906a.f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning bundle value to wrapper", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void onActivityStarted(@NonNull pb.a aVar, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        if (i3Var.f37005d != null) {
            i3 i3Var2 = this.f8906a.f36900x;
            d2.b(i3Var2);
            i3Var2.J();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void onActivityStopped(@NonNull pb.a aVar, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        if (i3Var.f37005d != null) {
            i3 i3Var2 = this.f8906a.f36900x;
            d2.b(i3Var2);
            i3Var2.J();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void performAction(Bundle bundle, zzdo zzdoVar, long j10) {
        b();
        zzdoVar.zza(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void registerOnMeasurementEventListener(zzdp zzdpVar) {
        Object obj;
        b();
        synchronized (this.f8907b) {
            obj = (e3) this.f8907b.getOrDefault(Integer.valueOf(zzdpVar.zza()), null);
            if (obj == null) {
                obj = new b(zzdpVar);
                this.f8907b.put(Integer.valueOf(zzdpVar.zza()), obj);
            }
        }
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.p();
        if (!i3Var.f37007f.add(obj)) {
            i3Var.zzj().f37407r.a("OnEventListener already registered");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void resetAnalyticsData(long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.P(null);
        i3Var.zzl().r(new x3(i3Var, j10, 0));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j10) {
        b();
        if (bundle == null) {
            w0 w0Var = this.f8906a.f36894q;
            d2.d(w0Var);
            w0Var.f37404i.a("Conditional user property must not be null");
        } else {
            i3 i3Var = this.f8906a.f36900x;
            d2.b(i3Var);
            i3Var.O(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setConsent(@NonNull Bundle bundle, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.zzl().s(new h0(i3Var, bundle, j10));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setConsentThirdParty(@NonNull Bundle bundle, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.t(bundle, -20, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setCurrentScreen(@NonNull pb.a aVar, @NonNull String str, @NonNull String str2, long j10) {
        String str3;
        b();
        j4 j4Var = this.f8906a.f36899w;
        d2.b(j4Var);
        Activity activity = (Activity) pb.b.c(aVar);
        if (!j4Var.e().y()) {
            j4Var.zzj().f37409t.a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        k4 k4Var = j4Var.f37049d;
        if (k4Var == null) {
            j4Var.zzj().f37409t.a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (j4Var.f37052i.get(Integer.valueOf(activity.hashCode())) == null) {
            j4Var.zzj().f37409t.a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = j4Var.s(activity.getClass());
        }
        boolean equals = Objects.equals(k4Var.f37076b, str2);
        boolean equals2 = Objects.equals(k4Var.f37075a, str);
        if (equals && equals2) {
            j4Var.zzj().f37409t.a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > j4Var.e().l(null, false))) {
            j4Var.zzj().f37409t.b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > j4Var.e().l(null, false))) {
            j4Var.zzj().f37409t.b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        y0 y0Var = j4Var.zzj().f37411w;
        if (str == null) {
            str3 = "null";
        } else {
            str3 = str;
        }
        y0Var.c("Setting current screen to name, class", str3, str2);
        k4 k4Var2 = new k4(str, str2, j4Var.h().v0());
        j4Var.f37052i.put(Integer.valueOf(activity.hashCode()), k4Var2);
        j4Var.v(activity, k4Var2, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setDataCollectionEnabled(boolean z10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.p();
        i3Var.zzl().r(new r3(i3Var, z10));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        Bundle bundle2;
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle);
        }
        i3Var.zzl().r(new l3(i3Var, bundle2, 0));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setEventInterceptor(zzdp zzdpVar) {
        boolean z10;
        b();
        a aVar = new a(zzdpVar);
        a2 a2Var = this.f8906a.f36895r;
        d2.d(a2Var);
        if (a2Var.t()) {
            i3 i3Var = this.f8906a.f36900x;
            d2.b(i3Var);
            i3Var.i();
            i3Var.p();
            f3 f3Var = i3Var.f37006e;
            if (aVar != f3Var) {
                if (f3Var == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                r.l("EventInterceptor already set.", z10);
            }
            i3Var.f37006e = aVar;
            return;
        }
        a2 a2Var2 = this.f8906a.f36895r;
        d2.d(a2Var2);
        a2Var2.r(new com.google.android.gms.measurement.internal.a(this, aVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setInstanceIdProvider(zzdu zzduVar) {
        b();
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setMeasurementEnabled(boolean z10, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        Boolean valueOf = Boolean.valueOf(z10);
        i3Var.p();
        i3Var.zzl().r(new n(i3Var, valueOf, 3));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setMinimumSessionDuration(long j10) {
        b();
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setSessionTimeoutDuration(long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.zzl().r(new t3(i3Var, j10));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setSgtmDebugInfo(@NonNull Intent intent) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        if (zzpu.zza() && i3Var.e().v(null, b0.f36832x0)) {
            Uri data = intent.getData();
            if (data == null) {
                i3Var.zzj().u.a("Activity intent has no data. Preview Mode was not enabled.");
                return;
            }
            String queryParameter = data.getQueryParameter("sgtm_debug_enable");
            if (queryParameter != null && queryParameter.equals("1")) {
                String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    i3Var.zzj().u.b("Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
                    i3Var.e().f36906d = queryParameter2;
                    return;
                }
                return;
            }
            i3Var.zzj().u.a("Preview Mode was not enabled.");
            i3Var.e().f36906d = null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setUserId(@NonNull String str, long j10) {
        b();
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        if (str != null && TextUtils.isEmpty(str)) {
            w0 w0Var = ((d2) i3Var.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.a("User ID must be non-empty or null");
        } else {
            i3Var.zzl().r(new j2(1, i3Var, str));
            i3Var.A(null, "_id", str, true, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull pb.a aVar, boolean z10, long j10) {
        b();
        Object c10 = pb.b.c(aVar);
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.A(str, str2, c10, z10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public void unregisterOnMeasurementEventListener(zzdp zzdpVar) {
        Object obj;
        b();
        synchronized (this.f8907b) {
            obj = (e3) this.f8907b.remove(Integer.valueOf(zzdpVar.zza()));
        }
        if (obj == null) {
            obj = new b(zzdpVar);
        }
        i3 i3Var = this.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.p();
        if (!i3Var.f37007f.remove(obj)) {
            i3Var.zzj().f37407r.a("OnEventListener had not been registered");
        }
    }
}
