package yb;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class q0 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public String f37205d;

    /* renamed from: e, reason: collision with root package name */
    public String f37206e;

    /* renamed from: f, reason: collision with root package name */
    public int f37207f;

    /* renamed from: i, reason: collision with root package name */
    public String f37208i;

    /* renamed from: p, reason: collision with root package name */
    public long f37209p;

    /* renamed from: q, reason: collision with root package name */
    public final long f37210q;

    /* renamed from: r, reason: collision with root package name */
    public List<String> f37211r;

    /* renamed from: s, reason: collision with root package name */
    public String f37212s;

    /* renamed from: t, reason: collision with root package name */
    public int f37213t;
    public String u;

    /* renamed from: v, reason: collision with root package name */
    public String f37214v;

    /* renamed from: w, reason: collision with root package name */
    public String f37215w;

    /* renamed from: x, reason: collision with root package name */
    public long f37216x;

    /* renamed from: y, reason: collision with root package name */
    public String f37217y;

    public q0(d2 d2Var, long j10) {
        super(d2Var);
        this.f37216x = 0L;
        this.f37217y = null;
        this.f37210q = j10;
    }

    @Override // yb.h1
    public final boolean r() {
        return true;
    }

    public final String s() {
        p();
        com.google.android.gms.common.internal.r.j(this.f37205d);
        return this.f37205d;
    }

    public final String t() {
        i();
        p();
        com.google.android.gms.common.internal.r.j(this.u);
        return this.u;
    }

    public final void u() {
        String format;
        String str;
        i();
        if (!g().w().j(z2.a.ANALYTICS_STORAGE)) {
            zzj().f37410v.a("Analytics Storage consent is not granted");
            format = null;
        } else {
            byte[] bArr = new byte[16];
            h().z0().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        }
        w0 zzj = zzj();
        Object[] objArr = new Object[1];
        if (format == null) {
            str = "null";
        } else {
            str = "not null";
        }
        objArr[0] = str;
        zzj.f37410v.a(String.format("Resetting session stitching token to %s", objArr));
        this.f37215w = format;
        ((mp.t) zzb()).getClass();
        this.f37216x = System.currentTimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0191 A[Catch: IllegalStateException -> 0x01db, TryCatch #6 {IllegalStateException -> 0x01db, blocks: (B:20:0x0156, B:23:0x0174, B:26:0x017b, B:27:0x0181, B:30:0x0189, B:32:0x0191, B:35:0x01ad, B:38:0x01b6, B:39:0x01bc, B:42:0x01a9, B:44:0x01c0, B:46:0x01d2, B:47:0x01d7, B:49:0x01d5, B:90:0x0170), top: B:19:0x0156 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c0 A[Catch: IllegalStateException -> 0x01db, TryCatch #6 {IllegalStateException -> 0x01db, blocks: (B:20:0x0156, B:23:0x0174, B:26:0x017b, B:27:0x0181, B:30:0x0189, B:32:0x0191, B:35:0x01ad, B:38:0x01b6, B:39:0x01bc, B:42:0x01a9, B:44:0x01c0, B:46:0x01d2, B:47:0x01d7, B:49:0x01d5, B:90:0x0170), top: B:19:0x0156 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0170 A[Catch: IllegalStateException -> 0x01db, TryCatch #6 {IllegalStateException -> 0x01db, blocks: (B:20:0x0156, B:23:0x0174, B:26:0x017b, B:27:0x0181, B:30:0x0189, B:32:0x0191, B:35:0x01ad, B:38:0x01b6, B:39:0x01bc, B:42:0x01a9, B:44:0x01c0, B:46:0x01d2, B:47:0x01d7, B:49:0x01d5, B:90:0x0170), top: B:19:0x0156 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        String str;
        String str2;
        boolean z10;
        Object[] objArr;
        int g4;
        Object[] objArr2;
        List<String> list;
        Bundle n10;
        Integer valueOf;
        String str3;
        Resources resources;
        int identifier;
        String str4;
        String str5;
        String str6;
        String packageName = zza().getPackageName();
        PackageManager packageManager = zza().getPackageManager();
        String str7 = "";
        String str8 = "unknown";
        String str9 = "Unknown";
        int i10 = Integer.MIN_VALUE;
        if (packageManager == null) {
            zzj().f37404i.b("PackageManager is null, app identity information might be inaccurate. appId", w0.o(packageName));
        } else {
            try {
                str8 = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                zzj().f37404i.b("Error retrieving app installer package name. appId", w0.o(packageName));
            }
            if (str8 == null) {
                str8 = "manual_install";
            } else if ("com.android.vending".equals(str8)) {
                str8 = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(zza().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    if (TextUtils.isEmpty(applicationLabel)) {
                        str2 = "Unknown";
                    } else {
                        str2 = applicationLabel.toString();
                    }
                    try {
                        str9 = packageInfo.versionName;
                        i10 = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str9;
                        str9 = str2;
                        zzj().f37404i.c("Error retrieving package info. appId, appName", w0.o(packageName), str9);
                        str9 = str;
                        this.f37205d = packageName;
                        this.f37208i = str8;
                        this.f37206e = str9;
                        this.f37207f = i10;
                        this.f37209p = 0L;
                        z10 = true;
                        if (TextUtils.isEmpty(((d2) this.f15764b).f36887b)) {
                        }
                        objArr = false;
                        g4 = ((d2) this.f15764b).g();
                        switch (g4) {
                        }
                        if (g4 != 0) {
                        }
                        this.u = "";
                        this.f37214v = "";
                        if (objArr != false) {
                        }
                        list = null;
                        Context zza = zza();
                        str3 = ((d2) this.f15764b).A;
                        com.google.android.gms.common.internal.r.j(zza);
                        resources = zza.getResources();
                        if (!TextUtils.isEmpty(str3)) {
                        }
                        identifier = resources.getIdentifier("google_app_id", "string", str3);
                        if (identifier != 0) {
                        }
                        str4 = null;
                        if (!TextUtils.isEmpty(str4)) {
                        }
                        this.u = str7;
                        if (!TextUtils.isEmpty(str4)) {
                        }
                        if (objArr2 != false) {
                        }
                        this.f37211r = null;
                        e e10 = e();
                        e10.getClass();
                        com.google.android.gms.common.internal.r.f("analytics.safelisted_events");
                        n10 = e10.n();
                        if (n10 == null) {
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        if (list != null) {
                        }
                        if (z10) {
                        }
                        if (packageManager == null) {
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = "Unknown";
            }
        }
        this.f37205d = packageName;
        this.f37208i = str8;
        this.f37206e = str9;
        this.f37207f = i10;
        this.f37209p = 0L;
        z10 = true;
        if (TextUtils.isEmpty(((d2) this.f15764b).f36887b) && "am".equals(((d2) this.f15764b).f36888c)) {
            objArr = true;
        } else {
            objArr = false;
        }
        g4 = ((d2) this.f15764b).g();
        switch (g4) {
            case 0:
                zzj().f37411w.a("App measurement collection enabled");
                break;
            case 1:
                zzj().u.a("App measurement deactivated via the manifest");
                break;
            case 2:
                zzj().f37411w.a("App measurement deactivated via the init parameters");
                break;
            case 3:
                zzj().u.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                zzj().u.a("App measurement disabled via the manifest");
                break;
            case 5:
                zzj().f37411w.a("App measurement disabled via the init parameters");
                break;
            case 6:
                zzj().f37409t.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                zzj().u.a("App measurement disabled via the global data collection setting");
                break;
            case 8:
                zzj().u.a("App measurement disabled due to denied storage consent");
                break;
            default:
                zzj().u.a("App measurement disabled");
                zzj().f37405p.a("Invalid scion state in identity");
                break;
        }
        if (g4 != 0) {
            objArr2 = true;
        } else {
            objArr2 = false;
        }
        this.u = "";
        this.f37214v = "";
        if (objArr != false) {
            this.f37214v = ((d2) this.f15764b).f36887b;
        }
        list = null;
        try {
            Context zza2 = zza();
            str3 = ((d2) this.f15764b).A;
            com.google.android.gms.common.internal.r.j(zza2);
            resources = zza2.getResources();
            if (!TextUtils.isEmpty(str3)) {
                str3 = y1.a(zza2);
            }
            identifier = resources.getIdentifier("google_app_id", "string", str3);
        } catch (IllegalStateException e11) {
            zzj().f37404i.c("Fetching Google App Id failed with exception. appId", w0.o(packageName), e11);
        }
        if (identifier != 0) {
            try {
                str4 = resources.getString(identifier);
            } catch (Resources.NotFoundException unused4) {
                str4 = null;
            }
            if (!TextUtils.isEmpty(str4)) {
                str7 = str4;
            }
            this.u = str7;
            if (!TextUtils.isEmpty(str4)) {
                Context zza3 = zza();
                String str10 = ((d2) this.f15764b).A;
                com.google.android.gms.common.internal.r.j(zza3);
                Resources resources2 = zza3.getResources();
                if (TextUtils.isEmpty(str10)) {
                    str10 = y1.a(zza3);
                }
                int identifier2 = resources2.getIdentifier("admob_app_id", "string", str10);
                if (identifier2 != 0) {
                    try {
                        str6 = resources2.getString(identifier2);
                    } catch (Resources.NotFoundException unused5) {
                        str6 = null;
                    }
                    this.f37214v = str6;
                }
                str6 = null;
                this.f37214v = str6;
            }
            if (objArr2 != false) {
                y0 y0Var = zzj().f37411w;
                String str11 = this.f37205d;
                if (TextUtils.isEmpty(this.u)) {
                    str5 = this.f37214v;
                } else {
                    str5 = this.u;
                }
                y0Var.c("App measurement enabled for app package, google app id", str11, str5);
            }
            this.f37211r = null;
            e e102 = e();
            e102.getClass();
            com.google.android.gms.common.internal.r.f("analytics.safelisted_events");
            n10 = e102.n();
            if (n10 == null) {
                e102.zzj().f37404i.a("Failed to load metadata: Metadata bundle is null");
            } else if (n10.containsKey("analytics.safelisted_events")) {
                valueOf = Integer.valueOf(n10.getInt("analytics.safelisted_events"));
                if (valueOf != null) {
                    try {
                        String[] stringArray = e102.zza().getResources().getStringArray(valueOf.intValue());
                        if (stringArray != null) {
                            list = Arrays.asList(stringArray);
                        }
                    } catch (Resources.NotFoundException e12) {
                        e102.zzj().f37404i.b("Failed to load string array from metadata: resource not found", e12);
                    }
                }
                if (list != null) {
                    if (list.isEmpty()) {
                        zzj().f37409t.a("Safelisted event list is empty. Ignoring");
                    } else {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            if (!h().f0("safelisted event", it.next())) {
                            }
                        }
                    }
                    z10 = false;
                }
                if (z10) {
                    this.f37211r = list;
                }
                if (packageManager == null) {
                    this.f37213t = ob.a.a(zza()) ? 1 : 0;
                    return;
                } else {
                    this.f37213t = 0;
                    return;
                }
            }
            valueOf = null;
            if (valueOf != null) {
            }
            if (list != null) {
            }
            if (z10) {
            }
            if (packageManager == null) {
            }
        }
        str4 = null;
        if (!TextUtils.isEmpty(str4)) {
        }
        this.u = str7;
        if (!TextUtils.isEmpty(str4)) {
        }
        if (objArr2 != false) {
        }
        this.f37211r = null;
        e e1022 = e();
        e1022.getClass();
        com.google.android.gms.common.internal.r.f("analytics.safelisted_events");
        n10 = e1022.n();
        if (n10 == null) {
        }
        valueOf = null;
        if (valueOf != null) {
        }
        if (list != null) {
        }
        if (z10) {
        }
        if (packageManager == null) {
        }
    }
}
