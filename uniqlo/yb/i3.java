package yb;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import ce.d;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import kotlin.Unit;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class i3 extends h1 {
    public boolean A;
    public p3 B;
    public m3 C;
    public s3 D;
    public final l2.m E;

    /* renamed from: d, reason: collision with root package name */
    public b4 f37005d;

    /* renamed from: e, reason: collision with root package name */
    public f3 f37006e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f37007f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f37008i;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicReference<String> f37009p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f37010q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f37011r;

    /* renamed from: s, reason: collision with root package name */
    public int f37012s;

    /* renamed from: t, reason: collision with root package name */
    public p3 f37013t;
    public PriorityQueue<m5> u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f37014v;

    /* renamed from: w, reason: collision with root package name */
    public z2 f37015w;

    /* renamed from: x, reason: collision with root package name */
    public final AtomicLong f37016x;

    /* renamed from: y, reason: collision with root package name */
    public long f37017y;

    /* renamed from: z, reason: collision with root package name */
    public final h6 f37018z;

    public i3(d2 d2Var) {
        super(d2Var);
        this.f37007f = new CopyOnWriteArraySet();
        this.f37010q = new Object();
        this.f37011r = false;
        this.f37012s = 1;
        this.A = true;
        this.E = new l2.m(this);
        this.f37009p = new AtomicReference<>();
        this.f37015w = z2.f37463c;
        this.f37017y = -1L;
        this.f37016x = new AtomicLong(0L);
        this.f37018z = new h6(d2Var);
    }

    public static void F(i3 i3Var, z2 z2Var, long j10, boolean z10, boolean z11) {
        boolean z12;
        i3Var.i();
        i3Var.p();
        z2 w10 = i3Var.g().w();
        if (j10 <= i3Var.f37017y) {
            if (z2.i(w10.f37465b, z2Var.f37465b)) {
                i3Var.zzj().u.b("Dropped out-of-date consent setting, proposed settings", z2Var);
                return;
            }
        }
        i1 g4 = i3Var.g();
        g4.i();
        int i10 = z2Var.f37465b;
        int i11 = 1;
        if (g4.o(i10)) {
            SharedPreferences.Editor edit = g4.t().edit();
            edit.putString("consent_settings", z2Var.o());
            edit.putInt("consent_source", i10);
            edit.apply();
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            i3Var.zzj().f37411w.b("Setting storage consent(FE)", z2Var);
            i3Var.f37017y = j10;
            if (i3Var.n().B()) {
                m4 n10 = i3Var.n();
                n10.i();
                n10.p();
                if ((!zznm.zza() || !n10.e().v(null, b0.W0)) && z10) {
                    n10.k().u();
                }
                n10.s(new eb.p(n10, i11));
            } else {
                i3Var.n().w(z10);
            }
            if (z11) {
                i3Var.n().t(new AtomicReference<>());
                return;
            }
            return;
        }
        i3Var.zzj().u.b("Lower precedence consent source ignored, proposed source", Integer.valueOf(z2Var.f37465b));
    }

    public static void G(i3 i3Var, z2 z2Var, z2 z2Var2) {
        boolean z10;
        if (!zznm.zza() || !i3Var.e().v(null, b0.W0)) {
            z2.a[] aVarArr = {z2.a.ANALYTICS_STORAGE, z2.a.AD_STORAGE};
            z2Var.getClass();
            int i10 = 0;
            while (true) {
                if (i10 < 2) {
                    z2.a aVar = aVarArr[i10];
                    if (!z2Var2.j(aVar) && z2Var.j(aVar)) {
                        z10 = true;
                        break;
                    }
                    i10++;
                } else {
                    z10 = false;
                    break;
                }
            }
            boolean m4 = z2Var.m(z2Var2, z2.a.ANALYTICS_STORAGE, z2.a.AD_STORAGE);
            if (z10 || m4) {
                i3Var.j().u();
            }
        }
    }

    public final void A(String str, String str2, Object obj, boolean z10, long j10) {
        String str3;
        int i10;
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        int i11 = 0;
        if (z10) {
            i10 = h().a0(str2);
        } else {
            e6 h = h();
            if (h.i0("user property", str2)) {
                if (!h.W("user property", d3.f36903a, null, str2)) {
                    i10 = 15;
                } else if (h.O(24, "user property", str2)) {
                    i10 = 0;
                }
            }
            i10 = 6;
        }
        l2.m mVar = this.E;
        if (i10 != 0) {
            h();
            String w10 = e6.w(str2, 24, true);
            if (str2 != null) {
                i11 = str2.length();
            }
            ((d2) this.f15764b).m();
            e6.M(mVar, null, i10, "_ev", w10, i11);
            return;
        }
        if (obj != null) {
            int m4 = h().m(obj, str2);
            if (m4 != 0) {
                h();
                String w11 = e6.w(str2, 24, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i11 = String.valueOf(obj).length();
                }
                ((d2) this.f15764b).m();
                e6.M(mVar, null, m4, "_ev", w11, i11);
                return;
            }
            Object h02 = h().h0(obj, str2);
            if (h02 != null) {
                zzl().r(new u3(this, str3, str2, h02, j10, 0));
                return;
            }
            return;
        }
        zzl().r(new u3(this, str3, str2, null, j10, 0));
    }

    public final void B(String str, String str2, String str3, boolean z10) {
        ((mp.t) zzb()).getClass();
        A(str, str2, str3, z10, System.currentTimeMillis());
    }

    public final void C(r rVar, boolean z10) {
        sa.q qVar = new sa.q(7, this, rVar);
        if (z10) {
            i();
            qVar.run();
        } else {
            zzl().r(qVar);
        }
    }

    public final void D(z2 z2Var) {
        boolean z10;
        Boolean bool;
        i();
        if ((z2Var.q() && z2Var.p()) || n().A()) {
            z10 = true;
        } else {
            z10 = false;
        }
        d2 d2Var = (d2) this.f15764b;
        a2 a2Var = d2Var.f36895r;
        d2.d(a2Var);
        a2Var.i();
        if (z10 != d2Var.L) {
            d2 d2Var2 = (d2) this.f15764b;
            a2 a2Var2 = d2Var2.f36895r;
            d2.d(a2Var2);
            a2Var2.i();
            d2Var2.L = z10;
            i1 g4 = g();
            g4.i();
            if (g4.t().contains("measurement_enabled_from_api")) {
                bool = Boolean.valueOf(g4.t().getBoolean("measurement_enabled_from_api", true));
            } else {
                bool = null;
            }
            if (!z10 || bool == null || bool.booleanValue()) {
                u(Boolean.valueOf(z10), false);
            }
        }
    }

    public final void E(z2 z2Var, long j10, boolean z10) {
        z2 z2Var2;
        boolean z11;
        boolean z12;
        boolean z13;
        z2 z2Var3 = z2Var;
        p();
        int i10 = z2Var3.f37465b;
        if (i10 != -10) {
            c3 c3Var = z2Var3.f37464a.get(z2.a.AD_STORAGE);
            if (c3Var == null) {
                c3Var = c3.UNINITIALIZED;
            }
            c3 c3Var2 = c3.UNINITIALIZED;
            if (c3Var == c3Var2) {
                c3 c3Var3 = z2Var3.f37464a.get(z2.a.ANALYTICS_STORAGE);
                if (c3Var3 == null) {
                    c3Var3 = c3Var2;
                }
                if (c3Var3 == c3Var2) {
                    zzj().f37409t.a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.f37010q) {
            try {
                z2Var2 = this.f37015w;
                z11 = false;
                if (z2.i(i10, z2Var2.f37465b)) {
                    z12 = z2Var.m(this.f37015w, (z2.a[]) z2Var3.f37464a.keySet().toArray(new z2.a[0]));
                    if (z2Var.q() && !this.f37015w.q()) {
                        z11 = true;
                    }
                    z2Var3 = z2Var.l(this.f37015w);
                    this.f37015w = z2Var3;
                    z13 = z11;
                    z11 = true;
                } else {
                    z12 = false;
                    z13 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z11) {
            zzj().u.b("Ignoring lower-priority consent settings, proposed settings", z2Var3);
            return;
        }
        long andIncrement = this.f37016x.getAndIncrement();
        if (z12) {
            P(null);
            a4 a4Var = new a4(this, z2Var3, j10, andIncrement, z13, z2Var2);
            if (z10) {
                i();
                a4Var.run();
                return;
            } else {
                zzl().s(a4Var);
                return;
            }
        }
        c4 c4Var = new c4(this, z2Var3, andIncrement, z13, z2Var2);
        if (z10) {
            i();
            c4Var.run();
        } else if (i10 != 30 && i10 != -10) {
            zzl().r(c4Var);
        } else {
            zzl().s(c4Var);
        }
    }

    public final PriorityQueue<m5> H() {
        if (this.u == null) {
            this.u = new PriorityQueue<>(Comparator.comparing(new Function() { // from class: yb.h3
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(((m5) obj).f37152b);
                }
            }, new Comparator() { // from class: yb.k3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.u;
    }

    public final void I() {
        boolean z10;
        i();
        p();
        if (!((d2) this.f15764b).f()) {
            return;
        }
        Boolean t7 = e().t("google_analytics_deferred_deep_link_enabled");
        int i10 = 1;
        if (t7 != null && t7.booleanValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            zzj().f37410v.a("Deferred Deep Link feature enabled.");
            zzl().r(new eb.d(this, i10));
        }
        m4 n10 = n();
        n10.i();
        n10.p();
        u5 F = n10.F(true);
        n10.k().t(new byte[0], 3);
        n10.s(new eb.n(n10, F, 4));
        this.A = false;
        i1 g4 = g();
        g4.i();
        String string = g4.t().getString("previous_os_version", null);
        ((d2) g4.f15764b).i().j();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor edit = g4.t().edit();
            edit.putString("previous_os_version", str);
            edit.apply();
        }
        if (!TextUtils.isEmpty(string)) {
            ((d2) this.f15764b).i().j();
            if (!string.equals(str)) {
                Bundle bundle = new Bundle();
                bundle.putString("_po", string);
                Q("auto", "_ou", bundle);
            }
        }
    }

    public final void J() {
        if ((zza().getApplicationContext() instanceof Application) && this.f37005d != null) {
            ((Application) zza().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f37005d);
        }
    }

    public final void K() {
        if (zzpn.zza() && e().v(null, b0.H0)) {
            if (zzl().t()) {
                zzj().f37404i.a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (o1.d.b()) {
                zzj().f37404i.a("Cannot get trigger URIs from main thread");
                return;
            }
            p();
            zzj().f37411w.a("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            zzl().m(atomicReference, 5000L, "get trigger URIs", new j3(this, atomicReference, 0));
            List list = (List) atomicReference.get();
            if (list == null) {
                zzj().f37404i.a("Timed out waiting for get trigger URIs");
            } else {
                zzl().r(new sa.q(this, list, 4));
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:43|(1:131)|49|(1:51)(5:91|92|(2:94|(1:96)(2:97|(1:99)(29:100|(3:102|(1:104)(1:106)|105)|107|(3:109|(1:115)(1:113)|114)|116|(1:127)(3:120|(1:126)|124)|125|53|(1:55)|56|57|58|(15:60|61|(1:87)(1:65)|66|67|(8:69|(1:83)(1:72)|73|(1:75)(1:82)|76|(1:78)|79|80)|85|(0)|83|73|(0)(0)|76|(0)|79|80)|89|61|(1:63)|87|66|67|(0)|85|(0)|83|73|(0)(0)|76|(0)|79|80)))|129|(0)(0))|52|53|(0)|56|57|58|(0)|89|61|(0)|87|66|67|(0)|85|(0)|83|73|(0)(0)|76|(0)|79|80) */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d1 A[Catch: NumberFormatException -> 0x01d6, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x01d6, blocks: (B:58:0x01c5, B:60:0x01d1), top: B:57:0x01c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0205 A[Catch: NumberFormatException -> 0x020a, TRY_LEAVE, TryCatch #7 {NumberFormatException -> 0x020a, blocks: (B:67:0x01f9, B:69:0x0205), top: B:66:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L() {
        String str;
        int i10;
        int i11;
        int i12;
        String str2;
        int i13;
        boolean z10;
        int i14;
        int i15;
        Bundle bundle;
        String str3;
        String str4;
        String str5;
        int i16;
        int i17;
        int i18;
        String str6;
        String str7;
        i();
        zzj().f37410v.a("Handle tcf update.");
        SharedPreferences s10 = g().s();
        HashMap hashMap = new HashMap();
        try {
            str = s10.getString("IABTCF_VendorConsents", "\u0000");
        } catch (ClassCastException unused) {
            str = "\u0000";
        }
        if (!"\u0000".equals(str) && str.length() > 754) {
            hashMap.put("GoogleConsent", String.valueOf(str.charAt(754)));
        }
        try {
            i10 = s10.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException unused2) {
            i10 = -1;
        }
        if (i10 != -1) {
            hashMap.put("gdprApplies", String.valueOf(i10));
        }
        try {
            i11 = s10.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        } catch (ClassCastException unused3) {
            i11 = -1;
        }
        if (i11 != -1) {
            hashMap.put("EnableAdvertiserConsentMode", String.valueOf(i11));
        }
        try {
            i12 = s10.getInt("IABTCF_PolicyVersion", -1);
        } catch (ClassCastException unused4) {
            i12 = -1;
        }
        if (i12 != -1) {
            hashMap.put("PolicyVersion", String.valueOf(i12));
        }
        try {
            str2 = s10.getString("IABTCF_PurposeConsents", "\u0000");
        } catch (ClassCastException unused5) {
            str2 = "\u0000";
        }
        if (!"\u0000".equals(str2)) {
            hashMap.put("PurposeConsents", str2);
        }
        try {
            i13 = s10.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused6) {
            i13 = -1;
        }
        if (i13 != -1) {
            hashMap.put("CmpSdkID", String.valueOf(i13));
        }
        k5 k5Var = new k5(hashMap);
        zzj().f37411w.b("Tcf preferences read", k5Var);
        i1 g4 = g();
        g4.i();
        String string = g4.t().getString("stored_tcf_param", "");
        String a10 = k5Var.a();
        boolean z11 = true;
        if (!a10.equals(string)) {
            SharedPreferences.Editor edit = g4.t().edit();
            edit.putString("stored_tcf_param", a10);
            edit.apply();
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            HashMap hashMap2 = k5Var.f37082a;
            if (!"1".equals(hashMap2.get("GoogleConsent")) || !"1".equals(hashMap2.get("gdprApplies")) || !"1".equals(hashMap2.get("EnableAdvertiserConsentMode"))) {
                z11 = false;
            }
            if (!z11) {
                bundle = Bundle.EMPTY;
            } else {
                try {
                    str5 = (String) hashMap2.get("PolicyVersion");
                } catch (NumberFormatException unused7) {
                }
                if (!TextUtils.isEmpty(str5)) {
                    i14 = Integer.parseInt(str5);
                    if (i14 >= 0) {
                        bundle = Bundle.EMPTY;
                    } else {
                        String str8 = (String) hashMap2.get("PurposeConsents");
                        if (TextUtils.isEmpty(str8)) {
                            bundle = Bundle.EMPTY;
                        } else {
                            Bundle bundle2 = new Bundle();
                            String str9 = "granted";
                            if (str8.length() > 0) {
                                String str10 = z2.a.AD_STORAGE.zze;
                                if (str8.charAt(0) == '1') {
                                    str4 = "granted";
                                } else {
                                    str4 = "denied";
                                }
                                bundle2.putString(str10, str4);
                            }
                            if (str8.length() > 3) {
                                String str11 = z2.a.AD_PERSONALIZATION.zze;
                                if (str8.charAt(2) == '1' && str8.charAt(3) == '1') {
                                    str3 = "granted";
                                } else {
                                    str3 = "denied";
                                }
                                bundle2.putString(str11, str3);
                            }
                            if (str8.length() > 6 && i14 >= 4) {
                                String str12 = z2.a.AD_USER_DATA.zze;
                                i15 = 0;
                                if (str8.charAt(0) != '1' || str8.charAt(6) != '1') {
                                    str9 = "denied";
                                }
                                bundle2.putString(str12, str9);
                            } else {
                                i15 = 0;
                            }
                            bundle = bundle2;
                            zzj().f37411w.b("Consent generated from Tcf", bundle);
                            if (bundle != Bundle.EMPTY) {
                                ((mp.t) zzb()).getClass();
                                t(bundle, -30, System.currentTimeMillis());
                            }
                            Bundle bundle3 = new Bundle();
                            StringBuilder sb2 = new StringBuilder("1");
                            str7 = (String) hashMap2.get("CmpSdkID");
                            if (!TextUtils.isEmpty(str7)) {
                                i16 = Integer.parseInt(str7);
                                if (i16 < 0 && i16 <= 4095) {
                                    sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((i16 >> 6) & 63));
                                    sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i16 & 63));
                                } else {
                                    sb2.append("00");
                                }
                                str6 = (String) hashMap2.get("PolicyVersion");
                                if (!TextUtils.isEmpty(str6)) {
                                    i17 = Integer.parseInt(str6);
                                    if (i17 < 0 && i17 <= 63) {
                                        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i17));
                                    } else {
                                        sb2.append("0");
                                    }
                                    if (!"1".equals(hashMap2.get("gdprApplies"))) {
                                        i18 = 2;
                                    } else {
                                        i18 = i15;
                                    }
                                    int i19 = 4 | i18;
                                    if ("1".equals(hashMap2.get("EnableAdvertiserConsentMode"))) {
                                        i19 |= 8;
                                    }
                                    sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i19));
                                    bundle3.putString("_tcfd", sb2.toString());
                                    Q("auto", "_tcf", bundle3);
                                }
                                i17 = -1;
                                if (i17 < 0) {
                                }
                                sb2.append("0");
                                if (!"1".equals(hashMap2.get("gdprApplies"))) {
                                }
                                int i192 = 4 | i18;
                                if ("1".equals(hashMap2.get("EnableAdvertiserConsentMode"))) {
                                }
                                sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i192));
                                bundle3.putString("_tcfd", sb2.toString());
                                Q("auto", "_tcf", bundle3);
                            }
                            i16 = -1;
                            if (i16 < 0) {
                            }
                            sb2.append("00");
                            str6 = (String) hashMap2.get("PolicyVersion");
                            if (!TextUtils.isEmpty(str6)) {
                            }
                            i17 = -1;
                            if (i17 < 0) {
                            }
                            sb2.append("0");
                            if (!"1".equals(hashMap2.get("gdprApplies"))) {
                            }
                            int i1922 = 4 | i18;
                            if ("1".equals(hashMap2.get("EnableAdvertiserConsentMode"))) {
                            }
                            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i1922));
                            bundle3.putString("_tcfd", sb2.toString());
                            Q("auto", "_tcf", bundle3);
                        }
                    }
                }
                i14 = -1;
                if (i14 >= 0) {
                }
            }
            i15 = 0;
            zzj().f37411w.b("Consent generated from Tcf", bundle);
            if (bundle != Bundle.EMPTY) {
            }
            Bundle bundle32 = new Bundle();
            StringBuilder sb22 = new StringBuilder("1");
            str7 = (String) hashMap2.get("CmpSdkID");
            if (!TextUtils.isEmpty(str7)) {
            }
            i16 = -1;
            if (i16 < 0) {
            }
            sb22.append("00");
            str6 = (String) hashMap2.get("PolicyVersion");
            if (!TextUtils.isEmpty(str6)) {
            }
            i17 = -1;
            if (i17 < 0) {
            }
            sb22.append("0");
            if (!"1".equals(hashMap2.get("gdprApplies"))) {
            }
            int i19222 = 4 | i18;
            if ("1".equals(hashMap2.get("EnableAdvertiserConsentMode"))) {
            }
            sb22.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i19222));
            bundle32.putString("_tcfd", sb22.toString());
            Q("auto", "_tcf", bundle32);
        }
    }

    public final void M() {
        m5 poll;
        j4.a w02;
        i();
        this.f37014v = false;
        if (H().isEmpty() || this.f37011r || (poll = H().poll()) == null || (w02 = h().w0()) == null) {
            return;
        }
        this.f37011r = true;
        y0 y0Var = zzj().f37411w;
        String str = poll.f37151a;
        y0Var.b("Registering trigger URI", str);
        ce.e<Unit> b9 = w02.b(Uri.parse(str));
        if (b9 == null) {
            this.f37011r = false;
            H().add(poll);
            return;
        }
        if (!e().v(null, b0.M0)) {
            SparseArray<Long> u = g().u();
            u.put(poll.f37153c, Long.valueOf(poll.f37152b));
            g().m(u);
        }
        b9.d(new d.a(b9, new q3(this, poll)), new n3(this));
    }

    public final void N() {
        long j10;
        i();
        String a10 = g().f36998w.a();
        if (a10 != null) {
            if ("unset".equals(a10)) {
                ((mp.t) zzb()).getClass();
                z("app", "_npa", null, System.currentTimeMillis());
            } else {
                if ("true".equals(a10)) {
                    j10 = 1;
                } else {
                    j10 = 0;
                }
                Long valueOf = Long.valueOf(j10);
                ((mp.t) zzb()).getClass();
                z("app", "_npa", valueOf, System.currentTimeMillis());
            }
        }
        int i10 = 1;
        if (((d2) this.f15764b).e() && this.A) {
            zzj().f37410v.a("Recording app launch after enabling measurement for the first time (FE)");
            I();
            o().f36866f.a();
            zzl().r(new g2(this, i10));
            return;
        }
        zzj().f37410v.a("Updating Scion state (FE)");
        m4 n10 = n();
        n10.i();
        n10.p();
        n10.s(new j2(3, n10, n10.F(true)));
    }

    public final void O(Bundle bundle, long j10) {
        com.google.android.gms.common.internal.r.j(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            zzj().f37407r.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        a3.b(bundle2, "app_id", String.class, null);
        a3.b(bundle2, "origin", String.class, null);
        a3.b(bundle2, "name", String.class, null);
        a3.b(bundle2, "value", Object.class, null);
        a3.b(bundle2, "trigger_event_name", String.class, null);
        a3.b(bundle2, "trigger_timeout", Long.class, 0L);
        a3.b(bundle2, "timed_out_event_name", String.class, null);
        a3.b(bundle2, "timed_out_event_params", Bundle.class, null);
        a3.b(bundle2, "triggered_event_name", String.class, null);
        a3.b(bundle2, "triggered_event_params", Bundle.class, null);
        a3.b(bundle2, "time_to_live", Long.class, 0L);
        a3.b(bundle2, "expired_event_name", String.class, null);
        a3.b(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.r.f(bundle2.getString("name"));
        com.google.android.gms.common.internal.r.f(bundle2.getString("origin"));
        com.google.android.gms.common.internal.r.j(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (h().a0(string) != 0) {
            w0 zzj = zzj();
            zzj.f37404i.b("Invalid conditional user property name", f().g(string));
            return;
        }
        if (h().m(obj, string) != 0) {
            w0 zzj2 = zzj();
            zzj2.f37404i.c("Invalid conditional user property value", f().g(string), obj);
            return;
        }
        Object h02 = h().h0(obj, string);
        if (h02 == null) {
            w0 zzj3 = zzj();
            zzj3.f37404i.c("Unable to normalize conditional user property value", f().g(string), obj);
            return;
        }
        a3.c(bundle2, h02);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j11 > 15552000000L || j11 < 1)) {
            w0 zzj4 = zzj();
            zzj4.f37404i.c("Invalid conditional user property timeout", f().g(string), Long.valueOf(j11));
            return;
        }
        long j12 = bundle2.getLong("time_to_live");
        if (j12 <= 15552000000L && j12 >= 1) {
            zzl().r(new sa.q(5, this, bundle2));
            return;
        }
        w0 zzj5 = zzj();
        zzj5.f37404i.c("Invalid conditional user property time to live", f().g(string), Long.valueOf(j12));
    }

    public final void P(String str) {
        this.f37009p.set(str);
    }

    public final void Q(String str, String str2, Bundle bundle) {
        i();
        ((mp.t) zzb()).getClass();
        x(str, str2, bundle, System.currentTimeMillis());
    }

    @Override // yb.h1
    public final boolean r() {
        return false;
    }

    public final void s(long j10, boolean z10) {
        i();
        p();
        zzj().f37410v.a("Resetting analytics data (FE)");
        c5 o10 = o();
        o10.i();
        g5 g5Var = o10.f36867i;
        g5Var.f36967c.a();
        c5 c5Var = g5Var.f36968d;
        if (c5Var.e().v(null, b0.f36780a1)) {
            ((mp.t) c5Var.zzb()).getClass();
            g5Var.f36965a = SystemClock.elapsedRealtime();
        } else {
            g5Var.f36965a = 0L;
        }
        g5Var.f36966b = g5Var.f36965a;
        j().u();
        boolean e10 = ((d2) this.f15764b).e();
        i1 g4 = g();
        g4.f36992p.b(j10);
        if (!TextUtils.isEmpty(g4.g().F.a())) {
            g4.F.b(null);
        }
        g4.f37001z.b(0L);
        g4.A.b(0L);
        if (!g4.e().z()) {
            g4.r(!e10);
        }
        g4.G.b(null);
        g4.H.b(0L);
        g4.I.b(null);
        if (z10) {
            m4 n10 = n();
            n10.i();
            n10.p();
            u5 F = n10.F(false);
            n10.k().u();
            n10.s(new r4(n10, F, 0));
        }
        o().f36866f.a();
        this.A = !e10;
    }

    public final void t(Bundle bundle, int i10, long j10) {
        z2.a[] aVarArr;
        String str;
        String str2;
        Boolean bool;
        p();
        z2 z2Var = z2.f37463c;
        aVarArr = b3.STORAGE.zzd;
        int length = aVarArr.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                z2.a aVar = aVarArr[i11];
                if (bundle.containsKey(aVar.zze) && (str = bundle.getString(aVar.zze)) != null) {
                    if (str.equals("granted")) {
                        bool = Boolean.TRUE;
                    } else if (str.equals("denied")) {
                        bool = Boolean.FALSE;
                    } else {
                        bool = null;
                    }
                    if (bool == null) {
                        break;
                    }
                }
                i11++;
            } else {
                str = null;
                break;
            }
        }
        if (str != null) {
            zzj().f37409t.b("Ignoring invalid consent setting", str);
            zzj().f37409t.a("Valid consent values are 'granted', 'denied'");
        }
        boolean t7 = zzl().t();
        z2 c10 = z2.c(i10, bundle);
        if (c10.r()) {
            E(c10, j10, t7);
        }
        r b9 = r.b(i10, bundle);
        if (b9.e()) {
            C(b9, t7);
        }
        Boolean a10 = r.a(bundle);
        if (a10 != null) {
            if (i10 == -30) {
                str2 = "tcf";
            } else {
                str2 = "app";
            }
            String str3 = str2;
            if (e().v(null, b0.R0) && t7) {
                z(str3, "allow_personalized_ads", a10.toString(), j10);
            } else {
                A(str3, "allow_personalized_ads", a10.toString(), false, j10);
            }
        }
    }

    public final void u(Boolean bool, boolean z10) {
        i();
        p();
        zzj().f37410v.b("Setting app measurement enabled (FE)", bool);
        g().n(bool);
        if (z10) {
            i1 g4 = g();
            g4.i();
            SharedPreferences.Editor edit = g4.t().edit();
            if (bool != null) {
                edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit.remove("measurement_enabled_from_api");
            }
            edit.apply();
        }
        d2 d2Var = (d2) this.f15764b;
        a2 a2Var = d2Var.f36895r;
        d2.d(a2Var);
        a2Var.i();
        if (d2Var.L || (bool != null && !bool.booleanValue())) {
            N();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        boolean z13;
        boolean z14;
        boolean b9;
        long j11;
        boolean z15;
        String str4;
        String str5;
        boolean t7;
        Bundle[] bundleArr;
        boolean z16;
        int i10;
        Class<?> cls;
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.j(bundle);
        i();
        p();
        if (!((d2) this.f15764b).e()) {
            zzj().f37410v.a("Event not sent since app measurement is disabled");
            return;
        }
        List<String> list = j().f37211r;
        if (list != null && !list.contains(str2)) {
            zzj().f37410v.c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        int i11 = 0;
        if (!this.f37008i) {
            this.f37008i = true;
            try {
                if (!((d2) this.f15764b).f36890e) {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, zza().getClassLoader());
                } else {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                }
                try {
                    cls.getDeclaredMethod("initialize", Context.class).invoke(null, zza());
                } catch (Exception e10) {
                    zzj().f37407r.b("Failed to invoke Tag Manager's initialize() method", e10);
                }
            } catch (ClassNotFoundException unused) {
                zzj().u.a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            ((mp.t) zzb()).getClass();
            z13 = true;
            z("auto", "_lgclid", string, System.currentTimeMillis());
        } else {
            z13 = true;
        }
        if (z10 && (e6.f36923s[0].equals(str2) ^ z13)) {
            h().A(bundle, g().I.a());
        }
        l2.m mVar = this.E;
        if (!z12 && !"_iap".equals(str2)) {
            e6 e6Var = ((d2) this.f15764b).f36897t;
            d2.c(e6Var);
            if (e6Var.i0("event", str2)) {
                if (!e6Var.W("event", mp.t.f23589y0, mp.t.f23591z0, str2)) {
                    i10 = 13;
                } else if (e6Var.O(40, "event", str2)) {
                    i10 = 0;
                }
                if (i10 != 0) {
                    zzj().f37406q.b("Invalid public event name. Event will not be logged (FE)", f().b(str2));
                    ((d2) this.f15764b).m();
                    String w10 = e6.w(str2, 40, z13);
                    if (str2 != null) {
                        i11 = str2.length();
                    }
                    ((d2) this.f15764b).m();
                    e6.M(mVar, null, i10, "_ev", w10, i11);
                    return;
                }
            }
            i10 = 2;
            if (i10 != 0) {
            }
        }
        k4 t10 = m().t(false);
        if (t10 != null && !bundle.containsKey("_sc")) {
            t10.f37078d = z13;
        }
        if (z10 && !z12) {
            z14 = z13;
        } else {
            z14 = false;
        }
        e6.L(t10, bundle, z14);
        boolean equals = "am".equals(str);
        boolean o02 = e6.o0(str2);
        if (z10 && this.f37006e != null && !o02 && !equals) {
            zzj().f37410v.c("Passing event to registered event handler (FE)", f().b(str2), f().a(bundle));
            com.google.android.gms.common.internal.r.j(this.f37006e);
            ((AppMeasurementDynamiteService.a) this.f37006e).a(str, str2, bundle, j10);
            return;
        }
        if (!((d2) this.f15764b).f()) {
            return;
        }
        int n10 = h().n(str2);
        if (n10 != 0) {
            zzj().f37406q.b("Invalid event name. Event will not be logged (FE)", f().b(str2));
            h();
            String w11 = e6.w(str2, 40, z13);
            if (str2 != null) {
                i11 = str2.length();
            }
            ((d2) this.f15764b).m();
            e6.M(mVar, str3, n10, "_ev", w11, i11);
            return;
        }
        Bundle s10 = h().s(str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z12);
        com.google.android.gms.common.internal.r.j(s10);
        if (m().t(false) != null && "_ae".equals(str2)) {
            g5 g5Var = o().f36867i;
            ((mp.t) g5Var.f36968d.zzb()).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j12 = elapsedRealtime - g5Var.f36966b;
            g5Var.f36966b = elapsedRealtime;
            if (j12 > 0) {
                h().z(s10, j12);
            }
        }
        if (!"auto".equals(str) && "_ssr".equals(str2)) {
            e6 h = h();
            String string2 = s10.getString("_ffr");
            if (mb.j.b(string2)) {
                string2 = null;
            } else if (string2 != null) {
                string2 = string2.trim();
            }
            if (Objects.equals(string2, h.g().F.a())) {
                h.zzj().f37410v.a("Not logging duplicate session_start_with_rollout event");
                z16 = false;
            } else {
                h.g().F.b(string2);
                z16 = true;
            }
            if (!z16) {
                return;
            }
        } else if ("_ae".equals(str2)) {
            String a10 = h().g().F.a();
            if (!TextUtils.isEmpty(a10)) {
                s10.putString("_ffr", a10);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(s10);
        if (e().v(null, b0.N0)) {
            c5 o10 = o();
            o10.i();
            b9 = o10.f36865e;
        } else {
            b9 = g().C.b();
        }
        if (g().f37001z.a() > 0 && g().p(j10) && b9) {
            zzj().f37411w.a("Current session is expired, remove the session number, ID, and engagement time");
            ((mp.t) zzb()).getClass();
            j11 = 0;
            z("auto", "_sid", null, System.currentTimeMillis());
            ((mp.t) zzb()).getClass();
            z("auto", "_sno", null, System.currentTimeMillis());
            ((mp.t) zzb()).getClass();
            z("auto", "_se", null, System.currentTimeMillis());
            g().A.b(0L);
        } else {
            j11 = 0;
        }
        if (s10.getLong("extend_session", j11) == 1) {
            zzj().f37411w.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
            c5 c5Var = ((d2) this.f15764b).f36896s;
            d2.b(c5Var);
            c5Var.f36866f.b(j10, true);
        }
        ArrayList arrayList2 = new ArrayList(s10.keySet());
        Collections.sort(arrayList2);
        int size = arrayList2.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList2.get(i12);
            i12++;
            String str6 = (String) obj;
            if (str6 != null) {
                h();
                Object obj2 = s10.get(str6);
                if (obj2 instanceof Bundle) {
                    bundleArr = new Bundle[]{(Bundle) obj2};
                } else if (obj2 instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj2;
                    bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                } else if (obj2 instanceof ArrayList) {
                    ArrayList arrayList3 = (ArrayList) obj2;
                    bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                } else {
                    bundleArr = null;
                }
                if (bundleArr != null) {
                    s10.putParcelableArray(str6, bundleArr);
                }
            }
        }
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            Bundle bundle2 = (Bundle) arrayList.get(i13);
            if (i13 != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                str5 = "_ep";
                str4 = str;
            } else {
                str4 = str;
                str5 = str2;
            }
            bundle2.putString("_o", str4);
            if (z11) {
                bundle2 = h().r(bundle2);
            }
            Bundle bundle3 = bundle2;
            z zVar = new z(str5, new y(bundle3), str, j10);
            m4 n11 = n();
            n11.getClass();
            n11.i();
            n11.p();
            p0 k10 = n11.k();
            k10.getClass();
            Parcel obtain = Parcel.obtain();
            zVar.writeToParcel(obtain, 0);
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            if (marshall.length > 131072) {
                k10.zzj().f37405p.a("Event is too long for local database. Sending event directly to service");
                t7 = false;
            } else {
                t7 = k10.t(marshall, 0);
            }
            n11.s(new s4(n11, n11.F(true), t7, zVar, str3));
            if (!equals) {
                Iterator it = this.f37007f.iterator();
                while (it.hasNext()) {
                    ((e3) it.next()).a(str, str2, new Bundle(bundle3), j10);
                }
            }
        }
        if (m().t(false) != null && "_ae".equals(str2)) {
            c5 o11 = o();
            ((mp.t) zzb()).getClass();
            o11.f36867i.a(SystemClock.elapsedRealtime(), true, true);
        }
    }

    public final void w(String str, String str2, Bundle bundle) {
        ((mp.t) zzb()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        com.google.android.gms.common.internal.r.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        zzl().r(new l3(this, bundle2, 1));
    }

    public final void x(String str, String str2, Bundle bundle, long j10) {
        boolean z10;
        i();
        if (this.f37006e != null && !e6.o0(str2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        v(str, str2, j10, bundle, true, z10, true, null);
    }

    public final void y(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        String str3;
        Bundle bundle2;
        boolean z12;
        String str4;
        String str5;
        String str6;
        k4 k4Var;
        String str7;
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        if (Objects.equals(str2, "screen_view")) {
            j4 m4 = m();
            synchronized (m4.u) {
                if (!m4.f37057t) {
                    m4.zzj().f37409t.a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle2.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > m4.e().l(null, false))) {
                    m4.zzj().f37409t.b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle2.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > m4.e().l(null, false))) {
                    m4.zzj().f37409t.b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    Activity activity = m4.f37053p;
                    if (activity != null) {
                        str7 = m4.s(activity.getClass());
                    } else {
                        str7 = "Activity";
                    }
                    str4 = str7;
                } else {
                    str4 = string2;
                }
                k4 k4Var2 = m4.f37049d;
                if (m4.f37054q && k4Var2 != null) {
                    m4.f37054q = false;
                    boolean equals = Objects.equals(k4Var2.f37076b, str4);
                    boolean equals2 = Objects.equals(k4Var2.f37075a, string);
                    if (equals && equals2) {
                        m4.zzj().f37409t.a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                y0 y0Var = m4.zzj().f37411w;
                if (string == null) {
                    str5 = "null";
                } else {
                    str5 = string;
                }
                if (str4 == null) {
                    str6 = "null";
                } else {
                    str6 = str4;
                }
                y0Var.c("Logging screen view with name, class", str5, str6);
                if (m4.f37049d == null) {
                    k4Var = m4.f37050e;
                } else {
                    k4Var = m4.f37049d;
                }
                k4 k4Var3 = new k4(string, str4, m4.h().v0(), true, j10);
                m4.f37049d = k4Var3;
                m4.f37050e = k4Var;
                m4.f37055r = k4Var3;
                ((mp.t) m4.zzb()).getClass();
                m4.zzl().r(new u3(m4, bundle2, k4Var3, k4Var, SystemClock.elapsedRealtime(), 1));
                return;
            }
        }
        if (z11 && this.f37006e != null && !e6.o0(str2)) {
            z12 = false;
        } else {
            z12 = true;
        }
        Bundle bundle3 = new Bundle(bundle2);
        for (String str8 : bundle3.keySet()) {
            Object obj = bundle3.get(str8);
            if (obj instanceof Bundle) {
                bundle3.putBundle(str8, new Bundle((Bundle) obj));
            } else if (obj instanceof Parcelable[]) {
                Parcelable[] parcelableArr = (Parcelable[]) obj;
                for (int i10 = 0; i10 < parcelableArr.length; i10++) {
                    if (parcelableArr[i10] instanceof Bundle) {
                        parcelableArr[i10] = new Bundle((Bundle) parcelableArr[i10]);
                    }
                }
            } else if (obj instanceof List) {
                List list = (List) obj;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    Object obj2 = list.get(i11);
                    if (obj2 instanceof Bundle) {
                        list.set(i11, new Bundle((Bundle) obj2));
                    }
                }
            }
        }
        zzl().r(new v3(this, str3, str2, j10, bundle3, z11, z12, z10));
    }

    public final void z(String str, String str2, Object obj, long j10) {
        long j11;
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f(str2);
        i();
        p();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    String str4 = "false";
                    if ("false".equals(str3.toLowerCase(Locale.ENGLISH))) {
                        j11 = 1;
                    } else {
                        j11 = 0;
                    }
                    Long valueOf = Long.valueOf(j11);
                    i1 g4 = g();
                    if (valueOf.longValue() == 1) {
                        str4 = "true";
                    }
                    g4.f36998w.b(str4);
                    obj = valueOf;
                    str2 = "_npa";
                    zzj().f37411w.c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
                }
            }
            if (obj == null) {
                g().f36998w.b("unset");
                str2 = "_npa";
            }
            zzj().f37411w.c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
        }
        String str5 = str2;
        Object obj2 = obj;
        if (!((d2) this.f15764b).e()) {
            zzj().f37411w.a("User property not set since app measurement is disabled");
            return;
        }
        if (!((d2) this.f15764b).f()) {
            return;
        }
        z5 z5Var = new z5(str5, str, j10, obj2);
        m4 n10 = n();
        n10.i();
        n10.p();
        p0 k10 = n10.k();
        k10.getClass();
        Parcel obtain = Parcel.obtain();
        boolean z10 = false;
        z5Var.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length > 131072) {
            k10.zzj().f37405p.a("User property too long for local database. Sending directly to service");
        } else {
            z10 = k10.t(marshall, 1);
        }
        n10.s(new p4(n10, n10.F(true), z10, z5Var));
    }
}
