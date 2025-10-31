package com.google.firebase.installations;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import fe.f;
import gg.c;
import gg.g;
import gg.h;
import gg.i;
import ig.a;
import ig.b;
import ig.c;
import j2.e;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import jg.d;
import jg.f;
import n6.s;
import org.json.JSONException;
import org.json.JSONObject;
import re.m;

/* compiled from: FirebaseInstallations.java */
/* loaded from: classes2.dex */
public final class a implements c {

    /* renamed from: m, reason: collision with root package name */
    public static final Object f9908m = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final f f9909a;

    /* renamed from: b, reason: collision with root package name */
    public final jg.c f9910b;

    /* renamed from: c, reason: collision with root package name */
    public final ig.c f9911c;

    /* renamed from: d, reason: collision with root package name */
    public final i f9912d;

    /* renamed from: e, reason: collision with root package name */
    public final m<b> f9913e;

    /* renamed from: f, reason: collision with root package name */
    public final g f9914f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f9915g;
    public final ExecutorService h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f9916i;

    /* renamed from: j, reason: collision with root package name */
    public String f9917j;

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f9918k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f9919l;

    /* compiled from: FirebaseInstallations.java */
    /* renamed from: com.google.firebase.installations.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C0125a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9920a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f9921b;

        static {
            int[] iArr = new int[f.a.values().length];
            f9921b = iArr;
            try {
                iArr[f.a.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9921b[f.a.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9921b[f.a.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.a.values().length];
            f9920a = iArr2;
            try {
                iArr2[d.a.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9920a[d.a.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        new AtomicInteger(1);
    }

    public a() {
        throw null;
    }

    public a(fe.f fVar, @NonNull fg.b bVar, @NonNull ExecutorService executorService, @NonNull se.m mVar) {
        fVar.a();
        jg.c cVar = new jg.c(fVar.f13782a, bVar);
        ig.c cVar2 = new ig.c(fVar);
        i a10 = i.a();
        m<b> mVar2 = new m<>(new re.c(fVar, 1));
        g gVar = new g();
        this.f9915g = new Object();
        this.f9918k = new HashSet();
        this.f9919l = new ArrayList();
        this.f9909a = fVar;
        this.f9910b = cVar;
        this.f9911c = cVar2;
        this.f9912d = a10;
        this.f9913e = mVar2;
        this.f9914f = gVar;
        this.h = executorService;
        this.f9916i = mVar;
    }

    @Override // gg.c
    @NonNull
    public final Task a() {
        d();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        gg.d dVar = new gg.d(this.f9912d, taskCompletionSource);
        synchronized (this.f9915g) {
            this.f9919l.add(dVar);
        }
        Task task = taskCompletionSource.getTask();
        this.h.execute(new Runnable() { // from class: gg.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f14775b = false;

            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.a.this.b(this.f14775b);
            }
        });
        return task;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:6:0x000e, B:8:0x001b, B:13:0x0025), top: B:5:0x000e, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040 A[Catch: all -> 0x0067, DONT_GENERATE, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0003, B:16:0x0040, B:17:0x0043, B:26:0x0063, B:27:0x0066, B:6:0x000e, B:8:0x001b, B:13:0x0025), top: B:3:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z10) {
        ig.a c10;
        int i10;
        boolean z11;
        synchronized (f9908m) {
            fe.f fVar = this.f9909a;
            fVar.a();
            s a10 = s.a(fVar.f13782a);
            try {
                c10 = this.f9911c.c();
                c.a aVar = c.a.NOT_GENERATED;
                c.a aVar2 = c10.f16981c;
                i10 = 1;
                if (aVar2 != aVar && aVar2 != c.a.ATTEMPT_MIGRATION) {
                    z11 = false;
                    if (z11) {
                        String e10 = e(c10);
                        ig.c cVar = this.f9911c;
                        a.C0236a c0236a = new a.C0236a(c10);
                        c0236a.f16986a = e10;
                        c0236a.b(c.a.UNREGISTERED);
                        c10 = c0236a.a();
                        cVar.b(c10);
                    }
                }
                z11 = true;
                if (z11) {
                }
            } finally {
                if (a10 != null) {
                    a10.d();
                }
            }
        }
        if (z10) {
            a.C0236a c0236a2 = new a.C0236a(c10);
            c0236a2.f16988c = null;
            c10 = c0236a2.a();
        }
        h(c10);
        this.f9916i.execute(new e(i10, this, z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [jg.b] */
    /* JADX WARN: Type inference failed for: r2v24, types: [jg.b] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [jg.c] */
    public final ig.a c(@NonNull ig.a aVar) {
        ?? r10;
        boolean z10;
        String str;
        URL url;
        Object obj;
        char c10;
        boolean z11;
        String str2;
        int responseCode;
        boolean z12;
        String str3;
        String str4;
        fe.f fVar = this.f9909a;
        fVar.a();
        String str5 = fVar.f13784c.f13794a;
        String str6 = aVar.f16980b;
        fe.f fVar2 = this.f9909a;
        fVar2.a();
        String str7 = fVar2.f13784c.f13800g;
        String str8 = aVar.f16983e;
        ?? r62 = this.f9910b;
        jg.e eVar = r62.f18030c;
        synchronized (eVar) {
            r10 = 1;
            if (eVar.f18035c != 0) {
                eVar.f18033a.f14784a.getClass();
                if (System.currentTimeMillis() <= eVar.f18034b) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        String str9 = "Firebase Installations Service is unavailable. Please try again later.";
        if (z10) {
            char c11 = 2;
            URL a10 = jg.c.a(String.format("projects/%s/installations/%s/authTokens:generate", str7, str6));
            int i10 = 0;
            ?? r22 = str5;
            while (i10 <= r10) {
                TrafficStats.setThreadStatsTag(32771);
                ?? c12 = r62.c(a10, r22);
                try {
                    try {
                        c12.setRequestMethod("POST");
                        c12.addRequestProperty("Authorization", "FIS_v2 " + str8);
                        c12.setDoOutput(r10);
                        jg.c.h(c12);
                        responseCode = c12.getResponseCode();
                        eVar.a(responseCode);
                        if (responseCode >= 200 && responseCode < 300) {
                            z12 = r10;
                        } else {
                            z12 = false;
                        }
                    } catch (Throwable th2) {
                        c12.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        throw th2;
                    }
                } catch (IOException | AssertionError unused) {
                }
                if (z12) {
                    r22 = jg.c.f(c12);
                    str = str9;
                } else {
                    jg.c.b(c12, null, r22, str7);
                    if (responseCode != 401 && responseCode != 404) {
                        if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                try {
                                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                    Long l10 = 0L;
                                    f.a aVar2 = f.a.BAD_CONFIG;
                                    if (l10 == null) {
                                        str4 = " tokenExpirationTimestamp";
                                    } else {
                                        str4 = "";
                                    }
                                    String str10 = str4;
                                    if (str10.isEmpty()) {
                                        str = str9;
                                        r22 = new jg.b(null, l10.longValue(), aVar2);
                                    } else {
                                        throw new IllegalStateException("Missing required properties:".concat(str10));
                                    }
                                } catch (IOException | AssertionError unused2) {
                                    str = str9;
                                    obj = r22;
                                    url = a10;
                                    str2 = str;
                                    z11 = true;
                                    c10 = 2;
                                    c12.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    i10++;
                                    r10 = z11;
                                    c11 = c10;
                                    a10 = url;
                                    Object obj2 = obj;
                                    str9 = str2;
                                    r22 = obj2;
                                }
                            }
                            url = a10;
                            c10 = c11;
                            z11 = r10;
                            String str11 = str9;
                            obj = r22;
                            str2 = str11;
                            c12.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i10++;
                            r10 = z11;
                            c11 = c10;
                            a10 = url;
                            Object obj22 = obj;
                            str9 = str2;
                            r22 = obj22;
                        } else {
                            FirebaseInstallationsException.a aVar3 = FirebaseInstallationsException.a.BAD_CONFIG;
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else {
                        try {
                            str = str9;
                            Long l11 = 0L;
                            f.a aVar4 = f.a.AUTH_ERROR;
                            if (l11 == null) {
                                str3 = " tokenExpirationTimestamp";
                            } else {
                                str3 = "";
                            }
                            if (str3.isEmpty()) {
                                obj = r22;
                                url = a10;
                                try {
                                    r22 = new jg.b(null, l11.longValue(), aVar4);
                                } catch (IOException | AssertionError unused3) {
                                    str2 = str;
                                    z11 = true;
                                    c10 = 2;
                                    c12.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    i10++;
                                    r10 = z11;
                                    c11 = c10;
                                    a10 = url;
                                    Object obj222 = obj;
                                    str9 = str2;
                                    r22 = obj222;
                                }
                            } else {
                                obj = r22;
                                url = a10;
                                str2 = str;
                                z11 = true;
                                c10 = 2;
                                try {
                                    throw new IllegalStateException("Missing required properties:".concat(str3));
                                    break;
                                } catch (IOException | AssertionError unused4) {
                                    continue;
                                }
                            }
                        } catch (IOException | AssertionError unused5) {
                            obj = r22;
                            url = a10;
                            str2 = str;
                            z11 = true;
                            c10 = 2;
                            c12.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i10++;
                            r10 = z11;
                            c11 = c10;
                            a10 = url;
                            Object obj2222 = obj;
                            str9 = str2;
                            r22 = obj2222;
                        }
                    }
                }
                c12.disconnect();
                TrafficStats.clearThreadStatsTag();
                int i11 = C0125a.f9921b[r22.f18025c.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            synchronized (this) {
                                this.f9917j = null;
                            }
                            a.C0236a c0236a = new a.C0236a(aVar);
                            c0236a.b(c.a.NOT_GENERATED);
                            return c0236a.a();
                        }
                        FirebaseInstallationsException.a aVar5 = FirebaseInstallationsException.a.BAD_CONFIG;
                        throw new FirebaseInstallationsException(str);
                    }
                    a.C0236a h = aVar.h();
                    h.f16992g = "BAD CONFIG";
                    h.b(c.a.REGISTER_ERROR);
                    return h.a();
                }
                i iVar = this.f9912d;
                iVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                iVar.f14784a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                a.C0236a c0236a2 = new a.C0236a(aVar);
                c0236a2.f16988c = r22.f18023a;
                c0236a2.f16990e = Long.valueOf(r22.f18024b);
                c0236a2.f16991f = Long.valueOf(seconds);
                return c0236a2.a();
            }
            FirebaseInstallationsException.a aVar6 = FirebaseInstallationsException.a.BAD_CONFIG;
            throw new FirebaseInstallationsException(str9);
        }
        FirebaseInstallationsException.a aVar7 = FirebaseInstallationsException.a.BAD_CONFIG;
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void d() {
        fe.f fVar = this.f9909a;
        fVar.a();
        r.g("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", fVar.f13784c.f13795b);
        fVar.a();
        r.g("Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", fVar.f13784c.f13800g);
        fVar.a();
        r.g("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", fVar.f13784c.f13794a);
        fVar.a();
        String str = fVar.f13784c.f13795b;
        Pattern pattern = i.f14782c;
        r.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        fVar.a();
        r.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", i.f14782c.matcher(fVar.f13784c.f13794a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
    
        if ("[DEFAULT]".equals(r0.f13783b) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String e(ig.a aVar) {
        boolean z10;
        String string;
        fe.f fVar = this.f9909a;
        fVar.a();
        if (!fVar.f13783b.equals("CHIME_ANDROID_SDK")) {
            fe.f fVar2 = this.f9909a;
            fVar2.a();
        }
        if (aVar.f16981c == c.a.ATTEMPT_MIGRATION) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            b bVar = this.f9913e.get();
            synchronized (bVar.f16994a) {
                synchronized (bVar.f16994a) {
                    string = bVar.f16994a.getString("|S|id", null);
                }
                if (string == null) {
                    string = bVar.a();
                }
            }
            if (TextUtils.isEmpty(string)) {
                this.f9914f.getClass();
                return g.a();
            }
            return string;
        }
        this.f9914f.getClass();
        return g.a();
    }

    public final ig.a f(ig.a aVar) {
        boolean z10;
        int responseCode;
        boolean z11;
        jg.a e10;
        String str = aVar.f16980b;
        String str2 = null;
        if (str != null && str.length() == 11) {
            b bVar = this.f9913e.get();
            synchronized (bVar.f16994a) {
                String[] strArr = b.f16993c;
                int i10 = 0;
                while (true) {
                    if (i10 >= 4) {
                        break;
                    }
                    String str3 = strArr[i10];
                    String string = bVar.f16994a.getString("|T|" + bVar.f16995b + "|" + str3, null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            try {
                                str2 = new JSONObject(string).getString("token");
                            } catch (JSONException unused) {
                            }
                        } else {
                            str2 = string;
                        }
                    } else {
                        i10++;
                    }
                }
            }
        }
        jg.c cVar = this.f9910b;
        fe.f fVar = this.f9909a;
        fVar.a();
        String str4 = fVar.f13784c.f13794a;
        String str5 = aVar.f16980b;
        fe.f fVar2 = this.f9909a;
        fVar2.a();
        String str6 = fVar2.f13784c.f13800g;
        fe.f fVar3 = this.f9909a;
        fVar3.a();
        String str7 = fVar3.f13784c.f13795b;
        jg.e eVar = cVar.f18030c;
        synchronized (eVar) {
            if (eVar.f18035c != 0) {
                eVar.f18033a.f14784a.getClass();
                if (System.currentTimeMillis() <= eVar.f18034b) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        if (z10) {
            URL a10 = jg.c.a(String.format("projects/%s/installations", str6));
            for (int i11 = 0; i11 <= 1; i11++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c10 = cVar.c(a10, str4);
                try {
                    try {
                        c10.setRequestMethod("POST");
                        c10.setDoOutput(true);
                        if (str2 != null) {
                            c10.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                        }
                        jg.c.g(c10, str5, str7);
                        responseCode = c10.getResponseCode();
                        eVar.a(responseCode);
                        if (responseCode >= 200 && responseCode < 300) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } finally {
                        c10.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (IOException | AssertionError unused2) {
                }
                if (z11) {
                    e10 = jg.c.e(c10);
                    c10.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    jg.c.b(c10, str7, str4, str6);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            jg.a aVar2 = new jg.a(null, null, null, null, d.a.BAD_CONFIG);
                            c10.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e10 = aVar2;
                        } else {
                            c10.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        FirebaseInstallationsException.a aVar3 = FirebaseInstallationsException.a.BAD_CONFIG;
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int i12 = C0125a.f9920a[e10.f18022e.ordinal()];
                if (i12 != 1) {
                    if (i12 == 2) {
                        a.C0236a h = aVar.h();
                        h.f16992g = "BAD CONFIG";
                        h.b(c.a.REGISTER_ERROR);
                        return h.a();
                    }
                    FirebaseInstallationsException.a aVar4 = FirebaseInstallationsException.a.BAD_CONFIG;
                    throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str8 = e10.f18019b;
                String str9 = e10.f18020c;
                i iVar = this.f9912d;
                iVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                iVar.f14784a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                String b9 = e10.f18021d.b();
                long c11 = e10.f18021d.c();
                a.C0236a c0236a = new a.C0236a(aVar);
                c0236a.f16986a = str8;
                c0236a.b(c.a.REGISTERED);
                c0236a.f16988c = b9;
                c0236a.f16989d = str9;
                c0236a.f16990e = Long.valueOf(c11);
                c0236a.f16991f = Long.valueOf(seconds);
                return c0236a.a();
            }
            FirebaseInstallationsException.a aVar5 = FirebaseInstallationsException.a.BAD_CONFIG;
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        FirebaseInstallationsException.a aVar6 = FirebaseInstallationsException.a.BAD_CONFIG;
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void g(Exception exc) {
        synchronized (this.f9915g) {
            Iterator it = this.f9919l.iterator();
            while (it.hasNext()) {
                if (((h) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    @Override // gg.c
    @NonNull
    public final Task<String> getId() {
        String str;
        d();
        synchronized (this) {
            str = this.f9917j;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        gg.e eVar = new gg.e(taskCompletionSource);
        synchronized (this.f9915g) {
            this.f9919l.add(eVar);
        }
        Task<String> task = taskCompletionSource.getTask();
        this.h.execute(new n1.g(this, 16));
        return task;
    }

    public final void h(ig.a aVar) {
        synchronized (this.f9915g) {
            Iterator it = this.f9919l.iterator();
            while (it.hasNext()) {
                if (((h) it.next()).b(aVar)) {
                    it.remove();
                }
            }
        }
    }
}
