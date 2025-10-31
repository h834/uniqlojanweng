package yb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.zzdo;
import com.google.android.gms.internal.measurement.zzpu;
import j4.a;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import k4.e;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class e6 extends y2 {

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f36922r = {"firebase_", "google_", "ga_"};

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f36923s = {"_err"};

    /* renamed from: d, reason: collision with root package name */
    public SecureRandom f36924d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f36925e;

    /* renamed from: f, reason: collision with root package name */
    public int f36926f;

    /* renamed from: i, reason: collision with root package name */
    public a.C0253a f36927i;

    /* renamed from: p, reason: collision with root package name */
    public Boolean f36928p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f36929q;

    public e6(d2 d2Var) {
        super(d2Var);
        this.f36929q = null;
        this.f36925e = new AtomicLong(0L);
    }

    public static void L(k4 k4Var, Bundle bundle, boolean z10) {
        if (bundle != null && k4Var != null && (!bundle.containsKey("_sc") || z10)) {
            String str = k4Var.f37075a;
            if (str != null) {
                bundle.putString("_sn", str);
            } else {
                bundle.remove("_sn");
            }
            String str2 = k4Var.f37076b;
            if (str2 != null) {
                bundle.putString("_sc", str2);
            } else {
                bundle.remove("_sc");
            }
            bundle.putLong("_si", k4Var.f37077c);
            return;
        }
        if (bundle != null && k4Var == null && z10) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static void M(d6 d6Var, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        d0(i10, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        d6Var.d(str, "_err", bundle);
    }

    public static boolean P(Context context) {
        ActivityInfo receiverInfo;
        com.google.android.gms.common.internal.r.j(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean Q(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (!"android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) && !"https://www.google.com".equals(stringExtra) && !"android-app://com.google.appcrawler".equals(stringExtra)) {
            return false;
        }
        return true;
    }

    public static boolean R(Object obj) {
        if (!(obj instanceof Parcelable[]) && !(obj instanceof ArrayList) && !(obj instanceof Bundle)) {
            return false;
        }
        return true;
    }

    public static boolean U(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            com.google.android.gms.common.internal.r.j(str);
            if (!str.equals(str2)) {
                return true;
            }
            return false;
        }
        if (isEmpty && isEmpty2) {
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                if (!str3.equals(str4)) {
                    return true;
                }
                return false;
            }
            if (!TextUtils.isEmpty(str4)) {
                return true;
            }
            return false;
        }
        if (!isEmpty && isEmpty2) {
            if (TextUtils.isEmpty(str4)) {
                return false;
            }
            if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
                return true;
            }
            return false;
        }
        if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
            return true;
        }
        return false;
    }

    public static boolean V(String str, String[] strArr) {
        com.google.android.gms.common.internal.r.j(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] X(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList<Bundle> c0(List<d> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (d dVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", dVar.f36869a);
            bundle.putString("origin", dVar.f36870b);
            bundle.putLong("creation_timestamp", dVar.f36872d);
            bundle.putString("name", dVar.f36871c.f37478b);
            Object X = dVar.f36871c.X();
            com.google.android.gms.common.internal.r.j(X);
            a3.c(bundle, X);
            bundle.putBoolean("active", dVar.f36873e);
            String str = dVar.f36874f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            z zVar = dVar.f36875i;
            if (zVar != null) {
                bundle.putString("timed_out_event_name", zVar.f37456a);
                y yVar = zVar.f37457b;
                if (yVar != null) {
                    bundle.putBundle("timed_out_event_params", yVar.Y());
                }
            }
            bundle.putLong("trigger_timeout", dVar.f36876p);
            z zVar2 = dVar.f36877q;
            if (zVar2 != null) {
                bundle.putString("triggered_event_name", zVar2.f37456a);
                y yVar2 = zVar2.f37457b;
                if (yVar2 != null) {
                    bundle.putBundle("triggered_event_params", yVar2.Y());
                }
            }
            bundle.putLong("triggered_timestamp", dVar.f36871c.f37479c);
            bundle.putLong("time_to_live", dVar.f36878r);
            z zVar3 = dVar.f36879s;
            if (zVar3 != null) {
                bundle.putString("expired_event_name", zVar3.f37456a);
                y yVar3 = zVar3.f37457b;
                if (yVar3 != null) {
                    bundle.putBundle("expired_event_params", yVar3.Y());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean d0(int i10, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    public static int g0() {
        if (Build.VERSION.SDK_INT >= 30 && SdkExtensions.getExtensionVersion(30) > 3) {
            return SdkExtensions.getExtensionVersion(1000000);
        }
        return 0;
    }

    public static boolean l0(String str, String str2) {
        if (!str.equals("*") && !Arrays.asList(str.split(",")).contains(str2)) {
            return false;
        }
        return true;
    }

    public static boolean m0(String str) {
        return l0(b0.f36836z0.a(null), str);
    }

    public static boolean o0(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("_")) {
            return true;
        }
        return false;
    }

    public static long p(y yVar) {
        long j10 = 0;
        if (yVar == null) {
            return 0L;
        }
        Bundle bundle = yVar.f37441a;
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            if (bundle.get(it.next()) instanceof Parcelable[]) {
                j10 += ((Parcelable[]) r3).length;
            }
        }
        return j10;
    }

    public static boolean p0(String str) {
        com.google.android.gms.common.internal.r.f(str);
        if (str.charAt(0) == '_' && !str.equals("_ep")) {
            return false;
        }
        return true;
    }

    public static long q(byte[] bArr) {
        boolean z10;
        com.google.android.gms.common.internal.r.j(bArr);
        int i10 = 0;
        if (bArr.length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long j10 = 0;
            for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
                j10 += (bArr[length] & 255) << i10;
                i10 += 8;
            }
            return j10;
        }
        throw new IllegalStateException();
    }

    public static Bundle t(List<z5> list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        for (z5 z5Var : list) {
            String str = z5Var.f37481e;
            String str2 = z5Var.f37478b;
            if (str != null) {
                bundle.putString(str2, str);
            } else {
                Long l10 = z5Var.f37480d;
                if (l10 != null) {
                    bundle.putLong(str2, l10.longValue());
                } else {
                    Double d5 = z5Var.f37483i;
                    if (d5 != null) {
                        bundle.putDouble(str2, d5.doubleValue());
                    }
                }
            }
        }
        return bundle;
    }

    public static int t0(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        if ("_lgclid".equals(str)) {
            return 100;
        }
        return 36;
    }

    public static String w(String str, int i10, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) > i10) {
            if (!z10) {
                return null;
            }
            return a0.f.h(str.substring(0, str.offsetByCodePoints(0, i10)), "...");
        }
        return str;
    }

    public static void y(Bundle bundle, int i10, String str, Object obj) {
        if (d0(i10, bundle)) {
            bundle.putString("_ev", w(str, 40, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static MessageDigest y0() {
        MessageDigest messageDigest;
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public final void A(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                h().B(bundle, str, bundle2.get(str));
            }
        }
    }

    public final boolean A0() {
        i();
        if (u0() == 1) {
            return true;
        }
        return false;
    }

    public final void B(Bundle bundle, String str, Object obj) {
        String str2;
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            if (obj != null) {
                str2 = obj.getClass().getSimpleName();
            } else {
                str2 = null;
            }
            w0 zzj = zzj();
            zzj.f37409t.c("Not putting event parameter. Invalid value type. name, type", f().f(str), str2);
        }
    }

    public final void C(zzdo zzdoVar, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i10);
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = ((d2) this.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning int value to wrapper", e10);
        }
    }

    public final void D(zzdo zzdoVar, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = ((d2) this.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning long value to wrapper", e10);
        }
    }

    public final void E(zzdo zzdoVar, Bundle bundle) {
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = ((d2) this.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning bundle value to wrapper", e10);
        }
    }

    public final void F(zzdo zzdoVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = ((d2) this.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning bundle list to wrapper", e10);
        }
    }

    public final void G(zzdo zzdoVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = ((d2) this.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning boolean value to wrapper", e10);
        }
    }

    public final void H(zzdo zzdoVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = ((d2) this.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning byte array to wrapper", e10);
        }
    }

    public final void I(String str, zzdo zzdoVar) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zzdoVar.zza(bundle);
        } catch (RemoteException e10) {
            w0 w0Var = ((d2) this.f15764b).f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Error returning string value to wrapper", e10);
        }
    }

    public final void J(String str, String str2, Bundle bundle, List list, boolean z10) {
        int i10;
        int i11;
        String str3;
        int o10;
        char c10;
        String str4;
        if (bundle == null) {
            return;
        }
        char c11 = 20064;
        if (e().h().Y(231100000)) {
            i10 = 35;
        } else {
            i10 = 0;
        }
        int i12 = i10;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i13 = 0;
        while (it.hasNext()) {
            String str5 = (String) it.next();
            if (list != null && list.contains(str5)) {
                i11 = 0;
            } else {
                if (!z10) {
                    i11 = s0(str5);
                } else {
                    i11 = 0;
                }
                if (i11 == 0) {
                    i11 = r0(str5);
                }
            }
            if (i11 != 0) {
                if (i11 == 3) {
                    str4 = str5;
                } else {
                    str4 = null;
                }
                y(bundle, i11, str5, str4);
                bundle.remove(str5);
                c10 = c11;
            } else {
                if (R(bundle.get(str5))) {
                    zzj().f37409t.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str5);
                    o10 = 22;
                    str3 = str5;
                } else {
                    str3 = str5;
                    o10 = o(str, str5, bundle.get(str5), bundle, list, z10, false);
                }
                if (o10 != 0 && !"_ev".equals(str3)) {
                    y(bundle, o10, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (p0(str3) && !V(str3, aj.t.A)) {
                    i13++;
                    c10 = 20064;
                    if (!Y(231100000)) {
                        zzj().f37406q.c("Item array not supported on client's version of Google Play Services (Android Only)", f().b(str), f().a(bundle));
                        d0(23, bundle);
                        bundle.remove(str3);
                    } else if (i13 > i12) {
                        zzj().f37406q.c(androidx.activity.b.c("Item can't contain more than ", i12, " item-scoped custom params"), f().b(str), f().a(bundle));
                        d0(28, bundle);
                        bundle.remove(str3);
                    }
                }
                c10 = 20064;
            }
            c11 = c10;
        }
    }

    public final void K(a1 a1Var, int i10) {
        Bundle bundle = a1Var.f36756d;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i11 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (p0(str) && (i11 = i11 + 1) > i10) {
                zzj().f37406q.c(androidx.activity.b.c("Event can't contain more than ", i10, " params"), f().b(a1Var.f36753a), f().a(bundle));
                d0(5, bundle);
                bundle.remove(str);
            }
        }
    }

    public final void N(Parcelable[] parcelableArr, int i10) {
        com.google.android.gms.common.internal.r.j(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i11 = 0;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (p0(str) && !V(str, aj.t.A) && (i11 = i11 + 1) > i10) {
                    zzj().f37406q.c(androidx.activity.b.c("Param can't contain more than ", i10, " item-scoped custom parameters"), f().f(str), f().a(bundle));
                    d0(28, bundle);
                    bundle.remove(str);
                }
            }
        }
    }

    public final boolean O(int i10, String str, String str2) {
        if (str2 == null) {
            zzj().f37406q.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) > i10) {
            w0 zzj = zzj();
            zzj.f37406q.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
            return false;
        }
        return true;
    }

    public final boolean S(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            com.google.android.gms.common.internal.r.j(str);
            if (!str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                if (TextUtils.isEmpty(((d2) this.f15764b).f36887b)) {
                    w0 zzj = zzj();
                    zzj.f37406q.b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", w0.o(str));
                }
                return false;
            }
            return true;
        }
        if (!TextUtils.isEmpty(str2)) {
            com.google.android.gms.common.internal.r.j(str2);
            if (!str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                w0 zzj2 = zzj();
                zzj2.f37406q.b("Invalid admob_app_id. Analytics disabled.", w0.o(str2));
                return false;
            }
            return true;
        }
        if (TextUtils.isEmpty(((d2) this.f15764b).f36887b)) {
            zzj().f37406q.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
        }
        return false;
    }

    public final boolean T(String str, String str2, int i10, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String valueOf = String.valueOf(obj);
            if (valueOf.codePointCount(0, valueOf.length()) > i10) {
                w0 zzj = zzj();
                zzj.f37409t.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(valueOf.length()));
                return false;
            }
        }
        return true;
    }

    public final boolean W(String str, String[] strArr, String[] strArr2, String str2) {
        boolean z10;
        if (str2 == null) {
            zzj().f37406q.b("Name is required and can't be null. Type", str);
            return false;
        }
        String[] strArr3 = f36922r;
        int i10 = 0;
        while (true) {
            if (i10 < 3) {
                if (str2.startsWith(strArr3[i10])) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            zzj().f37406q.c("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        }
        if (strArr == null || !V(str2, strArr) || (strArr2 != null && V(str2, strArr2))) {
            return true;
        }
        zzj().f37406q.c("Name is reserved. Type, name", str, str2);
        return false;
    }

    public final boolean Y(int i10) {
        Boolean bool = ((d2) this.f15764b).l().f37146f;
        if (n0() < i10 / CloseCodes.NORMAL_CLOSURE) {
            if (bool == null || bool.booleanValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void Z() {
        i();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                zzj().f37407r.a("Utils falling back to Random for random id");
            }
        }
        this.f36925e.set(nextLong);
    }

    public final int a0(String str) {
        if (!f0("user property", str)) {
            return 6;
        }
        if (!W("user property", d3.f36903a, null, str)) {
            return 15;
        }
        if (!O(24, "user property", str)) {
            return 6;
        }
        return 0;
    }

    public final Object b0(Object obj, String str) {
        int l10;
        if ("_ev".equals(str)) {
            return v(e().p(null, false), obj, true, true);
        }
        if (o0(str)) {
            l10 = e().p(null, false);
        } else {
            l10 = e().l(null, false);
        }
        return v(l10, obj, false, true);
    }

    public final boolean e0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo b9 = ob.c.a(context).b(64, str);
            if (b9 != null && (signatureArr = b9.signatures) != null && signatureArr.length > 0) {
                return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
            }
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            zzj().f37404i.b("Package name not found", e10);
            return true;
        } catch (CertificateException e11) {
            zzj().f37404i.b("Error obtaining certificate", e11);
            return true;
        }
    }

    public final boolean f0(String str, String str2) {
        if (str2 == null) {
            zzj().f37406q.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().f37406q.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt) && codePointAt != 95) {
            zzj().f37406q.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                zzj().f37406q.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public final Object h0(Object obj, String str) {
        if ("_ldl".equals(str)) {
            return v(t0(str), obj, true, false);
        }
        return v(t0(str), obj, false, false);
    }

    public final boolean i0(String str, String str2) {
        if (str2 == null) {
            zzj().f37406q.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().f37406q.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            zzj().f37406q.c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                zzj().f37406q.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public final boolean j0(String str, String str2) {
        if (zzpu.zza() && e().v(null, b0.f36832x0) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return e().a("debug.firebase.analytics.app", "").equals(str);
    }

    public final boolean k0(String str) {
        i();
        if (ob.c.a(zza()).f25769a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        zzj().f37410v.b("Permission not granted", str);
        return false;
    }

    @Override // yb.y2
    public final boolean l() {
        return true;
    }

    public final int m(Object obj, String str) {
        boolean T;
        if ("_ldl".equals(str)) {
            T = T("user property referrer", str, t0(str), obj);
        } else {
            T = T("user property", str, t0(str), obj);
        }
        if (T) {
            return 0;
        }
        return 7;
    }

    public final int n(String str) {
        if (!f0("event", str)) {
            return 2;
        }
        if (!W("event", mp.t.f23589y0, mp.t.f23591z0, str)) {
            return 13;
        }
        if (!O(40, "event", str)) {
            return 2;
        }
        return 0;
    }

    public final int n0() {
        if (this.f36929q == null) {
            fb.f fVar = fb.f.f13690b;
            Context zza = zza();
            fVar.getClass();
            AtomicBoolean atomicBoolean = fb.h.f13692a;
            int i10 = 0;
            try {
                i10 = zza.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.f36929q = Integer.valueOf(i10 / CloseCodes.NORMAL_CLOSURE);
        }
        return this.f36929q.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o(String str, String str2, Object obj, Bundle bundle, List list, boolean z10, boolean z11) {
        int i10;
        int p10;
        Object obj2;
        boolean z12;
        int size;
        boolean z13;
        i();
        boolean z14 = true;
        if (R(obj)) {
            if (z11) {
                if (!V(str2, aj.t.f1131z)) {
                    return 20;
                }
                m4 l10 = ((d2) this.f15764b).l();
                l10.i();
                l10.p();
                if (!l10.C() || l10.h().n0() >= 200900) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    return 25;
                }
                boolean z15 = obj instanceof Parcelable[];
                if (z15) {
                    size = ((Parcelable[]) obj).length;
                } else {
                    if (obj instanceof ArrayList) {
                        size = ((ArrayList) obj).size();
                    }
                    z13 = true;
                    if (!z13) {
                        if (z15) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj;
                            if (parcelableArr.length > 200) {
                                bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, HttpStatus.HTTP_OK));
                            }
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList = (ArrayList) obj;
                            if (arrayList.size() > 200) {
                                bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, HttpStatus.HTTP_OK)));
                            }
                        }
                        i10 = 17;
                        if (o0(str) && !o0(str2)) {
                            p10 = e().l(null, false);
                        } else {
                            p10 = e().p(null, false);
                        }
                        if (!T("param", str2, p10, obj)) {
                            return i10;
                        }
                        if (z11) {
                            if (obj instanceof Bundle) {
                                J(str, str2, (Bundle) obj, list, z10);
                            } else if (obj instanceof Parcelable[]) {
                                for (Parcelable parcelable : (Parcelable[]) obj) {
                                    if (!(parcelable instanceof Bundle)) {
                                        zzj().f37409t.c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                                        z14 = false;
                                        break;
                                    }
                                    J(str, str2, (Bundle) parcelable, list, z10);
                                }
                            } else {
                                if (obj instanceof ArrayList) {
                                    ArrayList arrayList2 = (ArrayList) obj;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj3 = arrayList2.get(i11);
                                        int i12 = i11 + 1;
                                        if (!(obj3 instanceof Bundle)) {
                                            w0 zzj = zzj();
                                            if (obj3 != null) {
                                                obj2 = obj3.getClass();
                                            } else {
                                                obj2 = "null";
                                            }
                                            zzj.f37409t.c("All ArrayList elements must be of type Bundle. Value type, name", obj2, str2);
                                        } else {
                                            J(str, str2, (Bundle) obj3, list, z10);
                                            i11 = i12;
                                        }
                                    }
                                }
                                z14 = false;
                                break;
                            }
                            if (z14) {
                                return i10;
                            }
                            return 4;
                        }
                        return 4;
                    }
                }
                if (size > 200) {
                    zzj().f37409t.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                    z13 = false;
                    if (!z13) {
                    }
                }
                z13 = true;
                if (!z13) {
                }
            } else {
                return 21;
            }
        }
        i10 = 0;
        if (o0(str)) {
        }
        p10 = e().p(null, false);
        if (!T("param", str2, p10, obj)) {
        }
    }

    public final boolean q0(String str) {
        List<ResolveInfo> queryIntentActivities;
        if (TextUtils.isEmpty(str) || (queryIntentActivities = zza().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || queryIntentActivities.isEmpty()) {
            return false;
        }
        return true;
    }

    public final Bundle r(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object b02 = b0(bundle.get(str), str);
                if (b02 == null) {
                    w0 zzj = zzj();
                    zzj.f37409t.b("Param value can't be null", f().f(str));
                } else {
                    B(bundle2, str, b02);
                }
            }
        }
        return bundle2;
    }

    public final int r0(String str) {
        if (!f0("event param", str)) {
            return 3;
        }
        if (!W("event param", null, null, str)) {
            return 14;
        }
        if (!O(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    public final Bundle s(String str, Bundle bundle, List list, boolean z10) {
        int i10;
        int i11;
        String str2;
        String str3;
        e6 e6Var = this;
        boolean V = V(str, mp.t.B0);
        if (bundle != null) {
            Bundle bundle2 = new Bundle(bundle);
            if (e().h().Y(201500000)) {
                i10 = 100;
            } else {
                i10 = 25;
            }
            int i12 = i10;
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i13 = 0;
            while (it.hasNext()) {
                String str4 = (String) it.next();
                if (list != null && list.contains(str4)) {
                    i11 = 0;
                } else {
                    if (!z10) {
                        i11 = e6Var.s0(str4);
                    } else {
                        i11 = 0;
                    }
                    if (i11 == 0) {
                        i11 = e6Var.r0(str4);
                    }
                }
                if (i11 != 0) {
                    if (i11 == 3) {
                        str2 = str4;
                    } else {
                        str2 = null;
                    }
                    y(bundle2, i11, str4, str2);
                    bundle2.remove(str4);
                } else {
                    int o10 = o(str, str4, bundle.get(str4), bundle2, list, z10, V);
                    if (o10 == 17) {
                        y(bundle2, o10, str4, Boolean.FALSE);
                    } else if (o10 != 0 && !"_ev".equals(str4)) {
                        if (o10 == 21) {
                            str3 = str;
                        } else {
                            str3 = str4;
                        }
                        y(bundle2, o10, str3, bundle.get(str4));
                        bundle2.remove(str4);
                    }
                    if (p0(str4)) {
                        int i14 = i13 + 1;
                        if (i14 > i12) {
                            zzj().f37406q.c(androidx.activity.b.c("Event can't contain more than ", i12, " params"), f().b(str), f().a(bundle));
                            d0(5, bundle2);
                            bundle2.remove(str4);
                        }
                        e6Var = this;
                        i13 = i14;
                    }
                }
                e6Var = this;
            }
            return bundle2;
        }
        return null;
    }

    public final int s0(String str) {
        if (!i0("event param", str)) {
            return 3;
        }
        if (!W("event param", null, null, str)) {
            return 14;
        }
        if (!O(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    public final Bundle u(boolean z10, Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                str = uri.getQueryParameter("utm_campaign");
                str2 = uri.getQueryParameter("utm_source");
                str3 = uri.getQueryParameter("utm_medium");
                str4 = uri.getQueryParameter("gclid");
                if (z10) {
                    str5 = uri.getQueryParameter("gbraid");
                } else {
                    str5 = null;
                }
                str6 = uri.getQueryParameter("utm_id");
                str7 = uri.getQueryParameter("dclid");
                str8 = uri.getQueryParameter("srsltid");
                str9 = uri.getQueryParameter("sfmc_id");
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                str6 = null;
                str7 = null;
                str8 = null;
                str9 = null;
            }
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && ((!z10 || TextUtils.isEmpty(str5)) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8) && TextUtils.isEmpty(str9))) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                str10 = "sfmc_id";
                bundle.putString("campaign", str);
            } else {
                str10 = "sfmc_id";
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("source", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString("medium", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("gclid", str4);
            }
            if (z10 && !TextUtils.isEmpty(str5)) {
                bundle.putString("gbraid", str5);
            }
            String queryParameter = uri.getQueryParameter("gad_source");
            if (z10 && !TextUtils.isEmpty(queryParameter)) {
                bundle.putString("gad_source", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("term", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("content", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("aclid", queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("cp1", queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("anid", queryParameter6);
            }
            if (!TextUtils.isEmpty(str6)) {
                bundle.putString("campaign_id", str6);
            }
            if (!TextUtils.isEmpty(str7)) {
                bundle.putString("dclid", str7);
            }
            String queryParameter7 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("source_platform", queryParameter7);
            }
            String queryParameter8 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("creative_format", queryParameter8);
            }
            String queryParameter9 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("marketing_tactic", queryParameter9);
            }
            if (!TextUtils.isEmpty(str8)) {
                bundle.putString("srsltid", str8);
            }
            if (!TextUtils.isEmpty(str9)) {
                bundle.putString(str10, str9);
            }
            return bundle;
        } catch (UnsupportedOperationException e10) {
            zzj().f37407r.b("Install referrer url isn't a hierarchical URI", e10);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long u0() {
        long j10;
        boolean booleanValue;
        Integer num;
        Object e10;
        i();
        if (!l0(b0.f36788d0.a(null), ((d2) this.f15764b).j().s())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j10 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j10 = 8;
        } else if (g0() < b0.X.a(null).intValue()) {
            j10 = 16;
        } else {
            j10 = 0;
        }
        if (!k0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j10 |= 2;
        }
        if (j10 == 0) {
            if (this.f36928p == null) {
                j4.a w02 = w0();
                booleanValue = false;
                if (w02 != null) {
                    try {
                        num = w02.a().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    booleanValue = true;
                                }
                            } catch (InterruptedException e11) {
                                e10 = e11;
                                zzj().f37407r.b("Measurement manager api exception", e10);
                                this.f36928p = Boolean.FALSE;
                                zzj().f37411w.b("Measurement manager api status result", num);
                                booleanValue = this.f36928p.booleanValue();
                                if (!booleanValue) {
                                }
                                if (j10 == 0) {
                                }
                            } catch (CancellationException e12) {
                                e10 = e12;
                                zzj().f37407r.b("Measurement manager api exception", e10);
                                this.f36928p = Boolean.FALSE;
                                zzj().f37411w.b("Measurement manager api status result", num);
                                booleanValue = this.f36928p.booleanValue();
                                if (!booleanValue) {
                                }
                                if (j10 == 0) {
                                }
                            } catch (ExecutionException e13) {
                                e10 = e13;
                                zzj().f37407r.b("Measurement manager api exception", e10);
                                this.f36928p = Boolean.FALSE;
                                zzj().f37411w.b("Measurement manager api status result", num);
                                booleanValue = this.f36928p.booleanValue();
                                if (!booleanValue) {
                                }
                                if (j10 == 0) {
                                }
                            } catch (TimeoutException e14) {
                                e10 = e14;
                                zzj().f37407r.b("Measurement manager api exception", e10);
                                this.f36928p = Boolean.FALSE;
                                zzj().f37411w.b("Measurement manager api status result", num);
                                booleanValue = this.f36928p.booleanValue();
                                if (!booleanValue) {
                                }
                                if (j10 == 0) {
                                }
                            }
                        }
                        this.f36928p = Boolean.valueOf(booleanValue);
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e15) {
                        num = null;
                        e10 = e15;
                    }
                    zzj().f37411w.b("Measurement manager api status result", num);
                }
                if (!booleanValue) {
                    j10 |= 64;
                }
            }
            booleanValue = this.f36928p.booleanValue();
            if (!booleanValue) {
            }
        }
        if (j10 == 0) {
            return 1L;
        }
        return j10;
    }

    public final Object v(int i10, Object obj, boolean z10, boolean z11) {
        long j10;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Long) && !(obj instanceof Double)) {
            if (obj instanceof Integer) {
                return Long.valueOf(((Integer) obj).intValue());
            }
            if (obj instanceof Byte) {
                return Long.valueOf(((Byte) obj).byteValue());
            }
            if (obj instanceof Short) {
                return Long.valueOf(((Short) obj).shortValue());
            }
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    j10 = 1;
                } else {
                    j10 = 0;
                }
                return Long.valueOf(j10);
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Float) obj).doubleValue());
            }
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                if (!z11 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (parcelable instanceof Bundle) {
                        Bundle r10 = r((Bundle) parcelable);
                        if (!r10.isEmpty()) {
                            arrayList.add(r10);
                        }
                    }
                }
                return arrayList.toArray(new Bundle[arrayList.size()]);
            }
            return w(String.valueOf(obj), i10, z10);
        }
        return obj;
    }

    public final long v0() {
        long andIncrement;
        long j10;
        if (this.f36925e.get() == 0) {
            synchronized (this.f36925e) {
                long nanoTime = System.nanoTime();
                ((mp.t) zzb()).getClass();
                long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
                int i10 = this.f36926f + 1;
                this.f36926f = i10;
                j10 = nextLong + i10;
            }
            return j10;
        }
        synchronized (this.f36925e) {
            this.f36925e.compareAndSet(-1L, 1L);
            andIncrement = this.f36925e.getAndIncrement();
        }
        return andIncrement;
    }

    public final j4.a w0() {
        int i10;
        e.a aVar;
        if (this.f36927i == null) {
            Context context = zza();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            StringBuilder sb2 = new StringBuilder("AdServicesInfo.version=");
            int i11 = Build.VERSION.SDK_INT;
            h4.a aVar2 = h4.a.f15470a;
            int i12 = 0;
            if (i11 >= 30) {
                i10 = aVar2.a();
            } else {
                i10 = 0;
            }
            sb2.append(i10);
            Log.d("MeasurementManager", sb2.toString());
            if (i11 >= 30) {
                i12 = aVar2.a();
            }
            a.C0253a c0253a = null;
            if (i12 >= 5) {
                aVar = new e.a(context);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                c0253a = new a.C0253a(aVar);
            }
            this.f36927i = c0253a;
        }
        return this.f36927i;
    }

    public final z x(String str, Bundle bundle, String str2, long j10, boolean z10) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (n(str) == 0) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putString("_o", str2);
            Bundle s10 = s(str, bundle2, Collections.singletonList("_o"), true);
            if (z10) {
                s10 = r(s10);
            }
            com.google.android.gms.common.internal.r.j(s10);
            return new z(str, new y(s10), str2, j10);
        }
        w0 zzj = zzj();
        zzj.f37404i.b("Invalid conditional property event name", f().g(str));
        throw new IllegalArgumentException();
    }

    public final String x0() {
        byte[] bArr = new byte[16];
        z0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final void z(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            w0 zzj = zzj();
            zzj.f37407r.b("Params already contained engagement", Long.valueOf(j11));
        }
        bundle.putLong("_et", j10 + j11);
    }

    public final SecureRandom z0() {
        i();
        if (this.f36924d == null) {
            this.f36924d = new SecureRandom();
        }
        return this.f36924d;
    }
}
