package ca;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import com.facebook.stetho.websocket.CloseCodes;
import da.c;
import da.f;
import da.g;
import da.h;
import da.i;
import da.j;
import da.k;
import da.n;
import da.o;
import da.p;
import da.w;
import da.x;
import ea.h;
import fa.g;
import fa.m;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import lf.d;
import lf.e;

/* compiled from: CctTransportBackend.java */
/* loaded from: classes.dex */
public final class b implements m {

    /* renamed from: a, reason: collision with root package name */
    public final d f7311a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f7312b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f7313c;

    /* renamed from: d, reason: collision with root package name */
    public final URL f7314d;

    /* renamed from: e, reason: collision with root package name */
    public final na.a f7315e;

    /* renamed from: f, reason: collision with root package name */
    public final na.a f7316f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7317g;

    /* compiled from: CctTransportBackend.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final URL f7318a;

        /* renamed from: b, reason: collision with root package name */
        public final n f7319b;

        /* renamed from: c, reason: collision with root package name */
        public final String f7320c;

        public a(URL url, n nVar, String str) {
            this.f7318a = url;
            this.f7319b = nVar;
            this.f7320c = str;
        }
    }

    /* compiled from: CctTransportBackend.java */
    /* renamed from: ca.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0084b {

        /* renamed from: a, reason: collision with root package name */
        public final int f7321a;

        /* renamed from: b, reason: collision with root package name */
        public final URL f7322b;

        /* renamed from: c, reason: collision with root package name */
        public final long f7323c;

        public C0084b(int i10, URL url, long j10) {
            this.f7321a = i10;
            this.f7322b = url;
            this.f7323c = j10;
        }
    }

    public b(Context context, na.a aVar, na.a aVar2) {
        e eVar = new e();
        da.b.f11815a.a(eVar);
        eVar.f22419d = true;
        this.f7311a = new d(eVar);
        this.f7313c = context;
        this.f7312b = (ConnectivityManager) context.getSystemService("connectivity");
        String str = ca.a.f7305c;
        try {
            this.f7314d = new URL(str);
            this.f7315e = aVar2;
            this.f7316f = aVar;
            this.f7317g = 130000;
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(a0.a.k("Invalid url: ", str), e10);
        }
    }

    @Override // fa.m
    public final fa.b a(fa.a aVar) {
        String str;
        Object apply;
        String str2;
        Integer num;
        String str3;
        j.a aVar2;
        long longValue;
        byte[] bArr;
        byte[] bArr2;
        String str4;
        b bVar = this;
        HashMap hashMap = new HashMap();
        for (ea.n nVar : aVar.f13644a) {
            String k10 = nVar.k();
            if (!hashMap.containsKey(k10)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(nVar);
                hashMap.put(k10, arrayList);
            } else {
                ((List) hashMap.get(k10)).add(nVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ea.n nVar2 = (ea.n) ((List) entry.getValue()).get(0);
            x xVar = x.DEFAULT;
            Long valueOf = Long.valueOf(bVar.f7316f.a());
            Long valueOf2 = Long.valueOf(bVar.f7315e.a());
            da.e eVar = new da.e(o.a.ANDROID_FIREBASE, new c(Integer.valueOf(nVar2.h("sdk-version")), nVar2.a("model"), nVar2.a("hardware"), nVar2.a("device"), nVar2.a("product"), nVar2.a("os-uild"), nVar2.a("manufacturer"), nVar2.a("fingerprint"), nVar2.a("locale"), nVar2.a("country"), nVar2.a("mcc_mnc"), nVar2.a("application_build")));
            try {
                num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                str2 = null;
            } catch (NumberFormatException unused) {
                str2 = (String) entry.getKey();
                num = null;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                ea.n nVar3 = (ea.n) it2.next();
                ea.m d5 = nVar3.d();
                Iterator it3 = it;
                ba.c cVar = d5.f12681a;
                Iterator it4 = it2;
                boolean equals = cVar.equals(new ba.c("proto"));
                byte[] bArr3 = d5.f12682b;
                if (equals) {
                    aVar2 = new j.a();
                    aVar2.f11894e = bArr3;
                } else if (cVar.equals(new ba.c("json"))) {
                    String str5 = new String(bArr3, Charset.forName(Utf8Charset.NAME));
                    j.a aVar3 = new j.a();
                    aVar3.f11895f = str5;
                    aVar2 = aVar3;
                } else {
                    String c10 = ia.a.c("CctTransportBackend");
                    if (Log.isLoggable(c10, 5)) {
                        Log.w(c10, String.format("Received event of unsupported encoding %s. Skipping...", cVar));
                    }
                    it = it3;
                    it2 = it4;
                }
                aVar2.f11890a = Long.valueOf(nVar3.e());
                aVar2.f11893d = Long.valueOf(nVar3.l());
                String str6 = nVar3.b().get("tz-offset");
                if (str6 == null) {
                    longValue = 0;
                } else {
                    longValue = Long.valueOf(str6).longValue();
                }
                aVar2.f11896g = Long.valueOf(longValue);
                aVar2.h = new da.m(w.b.forNumber(nVar3.h("net-type")), w.a.forNumber(nVar3.h("mobile-subtype")));
                if (nVar3.c() != null) {
                    aVar2.f11891b = nVar3.c();
                }
                if (nVar3.i() != null) {
                    aVar2.f11892c = new f(new i(new h(nVar3.i())), p.a.EVENT_OVERRIDE);
                }
                if (nVar3.f() != null || nVar3.g() != null) {
                    if (nVar3.f() != null) {
                        bArr = nVar3.f();
                    } else {
                        bArr = null;
                    }
                    if (nVar3.g() != null) {
                        bArr2 = nVar3.g();
                    } else {
                        bArr2 = null;
                    }
                    aVar2.f11897i = new g(bArr, bArr2);
                }
                if (aVar2.f11890a != null) {
                    str4 = "";
                } else {
                    str4 = " eventTimeMs";
                }
                if (aVar2.f11893d == null) {
                    str4 = str4.concat(" eventUptimeMs");
                }
                if (aVar2.f11896g == null) {
                    str4 = a0.f.h(str4, " timezoneOffsetSeconds");
                }
                if (str4.isEmpty()) {
                    arrayList3.add(new j(aVar2.f11890a.longValue(), aVar2.f11891b, aVar2.f11892c, aVar2.f11893d.longValue(), aVar2.f11894e, aVar2.f11895f, aVar2.f11896g.longValue(), aVar2.h, aVar2.f11897i));
                    it = it3;
                    it2 = it4;
                } else {
                    throw new IllegalStateException("Missing required properties:".concat(str4));
                }
            }
            Iterator it5 = it;
            if (valueOf != null) {
                str3 = "";
            } else {
                str3 = " requestTimeMs";
            }
            if (valueOf2 == null) {
                str3 = str3.concat(" requestUptimeMs");
            }
            if (str3.isEmpty()) {
                arrayList2.add(new k(valueOf.longValue(), valueOf2.longValue(), eVar, num, str2, arrayList3, xVar));
                bVar = this;
                it = it5;
            } else {
                throw new IllegalStateException("Missing required properties:".concat(str3));
            }
        }
        int i10 = 5;
        da.d dVar = new da.d(arrayList2);
        byte[] bArr4 = aVar.f13645b;
        URL url = this.f7314d;
        if (bArr4 != null) {
            try {
                ca.a a10 = ca.a.a(bArr4);
                str = a10.f7310b;
                if (str == null) {
                    str = null;
                }
                String str7 = a10.f7309a;
                if (str7 != null) {
                    try {
                        url = new URL(str7);
                    } catch (MalformedURLException e10) {
                        throw new IllegalArgumentException("Invalid url: " + str7, e10);
                    }
                }
            } catch (IllegalArgumentException unused2) {
                return new fa.b(g.a.FATAL_ERROR, -1L);
            }
        } else {
            str = null;
        }
        try {
            a aVar4 = new a(url, dVar, str);
            a1.b bVar2 = new a1.b(this, 4);
            do {
                apply = bVar2.apply(aVar4);
                C0084b c0084b = (C0084b) apply;
                URL url2 = c0084b.f7322b;
                if (url2 != null) {
                    ia.a.a(url2, "CctTransportBackend", "Following redirect to: %s");
                    aVar4 = new a(c0084b.f7322b, aVar4.f7319b, aVar4.f7320c);
                } else {
                    aVar4 = null;
                }
                if (aVar4 == null) {
                    break;
                }
                i10--;
            } while (i10 >= 1);
            C0084b c0084b2 = (C0084b) apply;
            int i11 = c0084b2.f7321a;
            if (i11 == 200) {
                return new fa.b(g.a.OK, c0084b2.f7323c);
            }
            if (i11 < 500 && i11 != 404) {
                if (i11 == 400) {
                    return new fa.b(g.a.INVALID_PAYLOAD, -1L);
                }
                return new fa.b(g.a.FATAL_ERROR, -1L);
            }
            return new fa.b(g.a.TRANSIENT_ERROR, -1L);
        } catch (IOException e11) {
            ia.a.b("CctTransportBackend", "Could not make request to the backend", e11);
            return new fa.b(g.a.TRANSIENT_ERROR, -1L);
        }
    }

    @Override // fa.m
    public final ea.h b(ea.n nVar) {
        int type;
        int subtype;
        NetworkInfo activeNetworkInfo = this.f7312b.getActiveNetworkInfo();
        h.a m4 = nVar.m();
        int i10 = Build.VERSION.SDK_INT;
        Map<String, String> map = m4.f12659f;
        if (map != null) {
            map.put("sdk-version", String.valueOf(i10));
            m4.a("model", Build.MODEL);
            m4.a("hardware", Build.HARDWARE);
            m4.a("device", Build.DEVICE);
            m4.a("product", Build.PRODUCT);
            m4.a("os-uild", Build.ID);
            m4.a("manufacturer", Build.MANUFACTURER);
            m4.a("fingerprint", Build.FINGERPRINT);
            Calendar.getInstance();
            long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / CloseCodes.NORMAL_CLOSURE;
            Map<String, String> map2 = m4.f12659f;
            if (map2 != null) {
                map2.put("tz-offset", String.valueOf(offset));
                if (activeNetworkInfo == null) {
                    type = w.b.NONE.getValue();
                } else {
                    type = activeNetworkInfo.getType();
                }
                Map<String, String> map3 = m4.f12659f;
                if (map3 != null) {
                    map3.put("net-type", String.valueOf(type));
                    int i11 = -1;
                    if (activeNetworkInfo == null) {
                        subtype = w.a.UNKNOWN_MOBILE_SUBTYPE.getValue();
                    } else {
                        subtype = activeNetworkInfo.getSubtype();
                        if (subtype == -1) {
                            subtype = w.a.COMBINED.getValue();
                        } else if (w.a.forNumber(subtype) == null) {
                            subtype = 0;
                        }
                    }
                    Map<String, String> map4 = m4.f12659f;
                    if (map4 != null) {
                        map4.put("mobile-subtype", String.valueOf(subtype));
                        m4.a("country", Locale.getDefault().getCountry());
                        m4.a("locale", Locale.getDefault().getLanguage());
                        Context context = this.f7313c;
                        String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                        if (simOperator == null) {
                            simOperator = "";
                        }
                        m4.a("mcc_mnc", simOperator);
                        try {
                            i11 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                        } catch (PackageManager.NameNotFoundException e10) {
                            ia.a.b("CctTransportBackend", "Unable to find version code for package", e10);
                        }
                        m4.a("application_build", Integer.toString(i11));
                        return m4.b();
                    }
                    throw new IllegalStateException("Property \"autoMetadata\" has not been set");
                }
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }
}
