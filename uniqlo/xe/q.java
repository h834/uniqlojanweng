package xe;

import af.b;
import af.c;
import af.f0;
import af.h;
import af.k;
import af.l;
import af.z;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import h2.v0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import ue.d;
import xe.g;

/* compiled from: CrashlyticsController.java */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: r, reason: collision with root package name */
    public static final k f35608r = new k(0);

    /* renamed from: a, reason: collision with root package name */
    public final Context f35609a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f35610b;

    /* renamed from: c, reason: collision with root package name */
    public final h2.j0 f35611c;

    /* renamed from: d, reason: collision with root package name */
    public final ze.l f35612d;

    /* renamed from: e, reason: collision with root package name */
    public final ye.f f35613e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f35614f;

    /* renamed from: g, reason: collision with root package name */
    public final df.d f35615g;
    public final xe.a h;

    /* renamed from: i, reason: collision with root package name */
    public final ze.e f35616i;

    /* renamed from: j, reason: collision with root package name */
    public final ue.a f35617j;

    /* renamed from: k, reason: collision with root package name */
    public final ve.a f35618k;

    /* renamed from: l, reason: collision with root package name */
    public final j f35619l;

    /* renamed from: m, reason: collision with root package name */
    public final i0 f35620m;

    /* renamed from: n, reason: collision with root package name */
    public z f35621n;

    /* renamed from: o, reason: collision with root package name */
    public final TaskCompletionSource<Boolean> f35622o = new TaskCompletionSource<>();

    /* renamed from: p, reason: collision with root package name */
    public final TaskCompletionSource<Boolean> f35623p = new TaskCompletionSource<>();

    /* renamed from: q, reason: collision with root package name */
    public final TaskCompletionSource<Void> f35624q = new TaskCompletionSource<>();

    /* compiled from: CrashlyticsController.java */
    /* loaded from: classes2.dex */
    public class a implements SuccessContinuation<Boolean, Void> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Task f35625a;

        public a(Task task) {
            this.f35625a = task;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @NonNull
        public final Task<Void> then(Boolean bool) {
            Boolean bool2 = bool;
            boolean booleanValue = bool2.booleanValue();
            q qVar = q.this;
            if (!booleanValue) {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
                }
                Iterator it = df.d.e(qVar.f35615g.f11951c.listFiles(q.f35608r)).iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
                df.d dVar = qVar.f35620m.f35588b.f11945b;
                df.b.a(df.d.e(dVar.f11953e.listFiles()));
                df.b.a(df.d.e(dVar.f11954f.listFiles()));
                df.b.a(df.d.e(dVar.f11955g.listFiles()));
                qVar.f35624q.trySetResult(null);
                return Tasks.forResult(null);
            }
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue2 = bool2.booleanValue();
            a0 a0Var = qVar.f35610b;
            if (booleanValue2) {
                a0Var.h.trySetResult(null);
                return this.f35625a.onSuccessTask(qVar.f35613e.f37513a, new p(this));
            }
            a0Var.getClass();
            throw new IllegalStateException("An invalid data collection token was used.");
        }
    }

    public q(Context context, f0 f0Var, a0 a0Var, df.d dVar, h2.j0 j0Var, xe.a aVar, ze.l lVar, ze.e eVar, i0 i0Var, ue.a aVar2, ve.a aVar3, j jVar, ye.f fVar) {
        new AtomicBoolean(false);
        this.f35609a = context;
        this.f35614f = f0Var;
        this.f35610b = a0Var;
        this.f35615g = dVar;
        this.f35611c = j0Var;
        this.h = aVar;
        this.f35612d = lVar;
        this.f35616i = eVar;
        this.f35617j = aVar2;
        this.f35618k = aVar3;
        this.f35619l = jVar;
        this.f35620m = i0Var;
        this.f35613e = fVar;
    }

    public static Task a(q qVar) {
        boolean z10;
        Task call;
        qVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : df.d.e(qVar.f35615g.f11951c.listFiles(f35608r))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    z10 = true;
                } catch (ClassNotFoundException unused) {
                    z10 = false;
                }
                if (z10) {
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    call = Tasks.forResult(null);
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new r(qVar, parseLong));
                }
                arrayList.add(call);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f() {
        InputStream resourceAsStream;
        ClassLoader classLoader = q.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
            if (resourceAsStream == null) {
                Log.i("FirebaseCrashlytics", "No version control information found", null);
            }
            if (resourceAsStream != null) {
                return null;
            }
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info", null);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = resourceAsStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                }
            }
        }
        resourceAsStream = null;
        if (resourceAsStream != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0735 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x04e7 A[LOOP:2: B:66:0x04e7->B:72:0x0504, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x051d  */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [int] */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r26v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z10, ff.h hVar, boolean z11) {
        ArrayList arrayList;
        i0 i0Var;
        String str;
        boolean z12;
        String str2;
        df.d dVar;
        NavigableSet<String> descendingSet;
        int size;
        String substring;
        File file;
        boolean z13;
        String[] list;
        List<ApplicationExitInfo> historicalProcessExitReasons;
        List<ze.j> emptyList;
        String applicationExitInfo;
        String str3;
        int importance;
        String processName;
        int reason;
        long timestamp;
        int pid;
        long pss;
        long rss;
        List<f0.a.AbstractC0003a> list2;
        String str4;
        boolean z14;
        InputStream traceInputStream;
        long timestamp2;
        int reason2;
        FileInputStream fileInputStream;
        ye.f.a();
        i0 i0Var2 = this.f35620m;
        df.b bVar = i0Var2.f35588b;
        bVar.getClass();
        ArrayList arrayList2 = new ArrayList(new TreeSet(df.d.e(bVar.f11945b.f11952d.list())).descendingSet());
        if (arrayList2.size() <= z10) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        String str5 = (String) arrayList2.get(z10 == true ? 1 : 0);
        if (z11 && ((ff.f) hVar).b().f13804b.f13810b) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                historicalProcessExitReasons = ((ActivityManager) this.f35609a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    df.d dVar2 = this.f35615g;
                    ze.e eVar = new ze.e(dVar2, str5);
                    ze.g gVar = new ze.g(dVar2);
                    ze.l lVar = new ze.l(str5, dVar2, this.f35613e);
                    lVar.f38359d.f38363a.getReference().c(gVar.c(str5, false));
                    lVar.f38360e.f38363a.getReference().c(gVar.c(str5, true));
                    lVar.f38362g.set(gVar.d(str5), false);
                    File b9 = dVar2.b(str5, "rollouts-state");
                    if (b9.exists() && b9.length() != 0) {
                        try {
                            fileInputStream = new FileInputStream(b9);
                            try {
                                try {
                                    emptyList = ze.g.b(g.j(fileInputStream));
                                    String str6 = "Loaded rollouts state:\n" + emptyList + "\nfor session " + str5;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str6, null);
                                    }
                                    g.b(fileInputStream, "Failed to close rollouts state file.");
                                } catch (Exception e10) {
                                    e = e10;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    ze.g.f(b9);
                                    g.b(fileInputStream, "Failed to close rollouts state file.");
                                    emptyList = Collections.emptyList();
                                    lVar.f38361f.b(emptyList);
                                    df.b bVar2 = i0Var2.f35588b;
                                    long lastModified = bVar2.f11945b.b(str5, "start-time").lastModified();
                                    while (r0.hasNext()) {
                                    }
                                    r6 = null;
                                    if (r6 == null) {
                                    }
                                    if (z11) {
                                    }
                                    if (z10 == 0) {
                                    }
                                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                                    df.b bVar3 = i0Var.f35588b;
                                    dVar = bVar3.f11945b;
                                    dVar.a(".com.google.firebase.crashlytics");
                                    dVar.a(".com.google.firebase.crashlytics-ndk");
                                    if (!dVar.f11949a.isEmpty()) {
                                    }
                                    descendingSet = new TreeSet(df.d.e(bVar3.f11945b.f11952d.list())).descendingSet();
                                    if (str2 != null) {
                                    }
                                    if (descendingSet.size() > 8) {
                                    }
                                    boolean z15 = z12;
                                    loop3: while (r2.hasNext()) {
                                    }
                                    ((ff.f) bVar3.f11946c).b().f13803a.getClass();
                                    ArrayList b10 = bVar3.b();
                                    size = b10.size();
                                    if (size <= 4) {
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                g.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            fileInputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = null;
                            g.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    } else {
                        ze.g.f(b9);
                        emptyList = Collections.emptyList();
                    }
                    lVar.f38361f.b(emptyList);
                    df.b bVar22 = i0Var2.f35588b;
                    long lastModified2 = bVar22.f11945b.b(str5, "start-time").lastModified();
                    for (ApplicationExitInfo applicationExitInfo2 : historicalProcessExitReasons) {
                        timestamp2 = applicationExitInfo2.getTimestamp();
                        if (timestamp2 < lastModified2) {
                            break;
                        }
                        reason2 = applicationExitInfo2.getReason();
                        if (reason2 == 6) {
                            break;
                        }
                    }
                    applicationExitInfo2 = null;
                    if (applicationExitInfo2 == null) {
                        try {
                            traceInputStream = applicationExitInfo2.getTraceInputStream();
                        } catch (IOException e12) {
                            StringBuilder sb2 = new StringBuilder("Could not get input trace in application exit info: ");
                            applicationExitInfo = applicationExitInfo2.toString();
                            sb2.append(applicationExitInfo);
                            sb2.append(" Error: ");
                            sb2.append(e12);
                            Log.w("FirebaseCrashlytics", sb2.toString(), null);
                        }
                        if (traceInputStream != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int read = traceInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                }
                            }
                            str3 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                            c.a aVar = new c.a();
                            importance = applicationExitInfo2.getImportance();
                            aVar.f653d = importance;
                            aVar.f658j = (byte) (aVar.f658j | 4);
                            processName = applicationExitInfo2.getProcessName();
                            if (processName == null) {
                                aVar.f651b = processName;
                                reason = applicationExitInfo2.getReason();
                                aVar.f652c = reason;
                                aVar.f658j = (byte) (aVar.f658j | 2);
                                timestamp = applicationExitInfo2.getTimestamp();
                                aVar.f656g = timestamp;
                                aVar.f658j = (byte) (aVar.f658j | 32);
                                pid = applicationExitInfo2.getPid();
                                aVar.f650a = pid;
                                aVar.f658j = (byte) (aVar.f658j | 1);
                                pss = applicationExitInfo2.getPss();
                                aVar.f654e = pss;
                                aVar.f658j = (byte) (aVar.f658j | 8);
                                rss = applicationExitInfo2.getRss();
                                aVar.f655f = rss;
                                aVar.f658j = (byte) (aVar.f658j | 16);
                                aVar.h = str3;
                                af.c a10 = aVar.a();
                                x xVar = i0Var2.f35587a;
                                int i11 = xVar.f35655a.getResources().getConfiguration().orientation;
                                l.a aVar2 = new l.a();
                                aVar2.f740b = "anr";
                                aVar2.f739a = a10.f648g;
                                aVar2.f745g = (byte) (aVar2.f745g | 1);
                                if (((ff.f) xVar.f35659e).b().f13804b.f13811c) {
                                    xe.a aVar3 = xVar.f35657c;
                                    if (aVar3.f35536c.size() > 0) {
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator<e> it = aVar3.f35536c.iterator();
                                        while (it.hasNext()) {
                                            e next = it.next();
                                            Iterator<e> it2 = it;
                                            String str7 = next.f35562a;
                                            if (str7 != null) {
                                                i0 i0Var3 = i0Var2;
                                                String str8 = next.f35563b;
                                                if (str8 != null) {
                                                    String str9 = next.f35564c;
                                                    if (str9 != null) {
                                                        arrayList3.add(new af.d(str8, str7, str9));
                                                        it = it2;
                                                        i0Var2 = i0Var3;
                                                        arrayList2 = arrayList2;
                                                    } else {
                                                        throw new NullPointerException("Null buildId");
                                                    }
                                                } else {
                                                    throw new NullPointerException("Null arch");
                                                }
                                            } else {
                                                throw new NullPointerException("Null libraryName");
                                            }
                                        }
                                        arrayList = arrayList2;
                                        i0Var = i0Var2;
                                        list2 = Collections.unmodifiableList(arrayList3);
                                        c.a aVar4 = new c.a();
                                        aVar4.f653d = a10.f645d;
                                        byte b11 = (byte) (aVar4.f658j | 4);
                                        aVar4.f658j = b11;
                                        str4 = a10.f643b;
                                        if (str4 == null) {
                                            aVar4.f651b = str4;
                                            aVar4.f652c = a10.f644c;
                                            aVar4.f656g = a10.f648g;
                                            aVar4.f650a = a10.f642a;
                                            aVar4.f654e = a10.f646e;
                                            aVar4.f655f = a10.f647f;
                                            aVar4.f658j = (byte) (((byte) (((byte) (((byte) (((byte) (b11 | 2)) | 32)) | 1)) | 8)) | 16);
                                            aVar4.h = a10.h;
                                            aVar4.f657i = list2;
                                            af.c a11 = aVar4.a();
                                            if (a11.f645d != 100) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            Boolean valueOf = Boolean.valueOf(z14);
                                            ue.f fVar = ue.f.f32503a;
                                            String processName2 = a11.f643b;
                                            int i12 = a11.f642a;
                                            int i13 = a11.f645d;
                                            Intrinsics.checkNotNullParameter(processName2, "processName");
                                            af.t a12 = ue.f.a(fVar, processName2, i12, i13, 8);
                                            byte b12 = (byte) (0 | 1);
                                            byte b13 = (byte) 1;
                                            if (b13 == 1) {
                                                af.q qVar = new af.q("0", "0", 0L);
                                                List<f0.e.d.a.b.AbstractC0006a> a13 = xVar.a();
                                                if (a13 != null) {
                                                    af.n nVar = new af.n(null, null, a11, qVar, a13);
                                                    if (b12 == 1) {
                                                        aVar2.f741c = new af.m(nVar, null, null, valueOf, a12, null, i11);
                                                        aVar2.f742d = xVar.b(i11);
                                                        af.l a14 = aVar2.a();
                                                        str = str5;
                                                        String k10 = a0.a.k("Persisting anr for session ", str);
                                                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                            Log.d("FirebaseCrashlytics", k10, null);
                                                        }
                                                        bVar22.c(i0.b(i0.a(a14, eVar, lVar), lVar), str, true);
                                                    } else {
                                                        StringBuilder sb3 = new StringBuilder();
                                                        if ((1 & b12) == 0) {
                                                            sb3.append(" uiOrientation");
                                                        }
                                                        throw new IllegalStateException(a0.f.j("Missing required properties:", sb3));
                                                    }
                                                } else {
                                                    throw new NullPointerException("Null binaries");
                                                }
                                            } else {
                                                StringBuilder sb4 = new StringBuilder();
                                                if ((b13 & 1) == 0) {
                                                    sb4.append(" address");
                                                }
                                                throw new IllegalStateException(a0.f.j("Missing required properties:", sb4));
                                            }
                                        } else {
                                            throw new NullPointerException("Null processName");
                                        }
                                    }
                                }
                                arrayList = arrayList2;
                                i0Var = i0Var2;
                                list2 = null;
                                c.a aVar42 = new c.a();
                                aVar42.f653d = a10.f645d;
                                byte b112 = (byte) (aVar42.f658j | 4);
                                aVar42.f658j = b112;
                                str4 = a10.f643b;
                                if (str4 == null) {
                                }
                            } else {
                                throw new NullPointerException("Null processName");
                            }
                        }
                        str3 = null;
                        c.a aVar5 = new c.a();
                        importance = applicationExitInfo2.getImportance();
                        aVar5.f653d = importance;
                        aVar5.f658j = (byte) (aVar5.f658j | 4);
                        processName = applicationExitInfo2.getProcessName();
                        if (processName == null) {
                        }
                    } else {
                        String k11 = a0.a.k("No relevant ApplicationExitInfo occurred during session: ", str5);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", k11, null);
                        }
                        arrayList = arrayList2;
                        i0Var = i0Var2;
                        str = str5;
                    }
                } else {
                    arrayList = arrayList2;
                    i0Var = i0Var2;
                    str = str5;
                    String k12 = a0.a.k("No ApplicationExitInfo available. Session: ", str);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", k12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i0Var = i0Var2;
                str = str5;
                String f10 = ag.x.f("ANR feature enabled, but device is API ", i10);
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", f10, null);
                }
            }
        } else {
            arrayList = arrayList2;
            i0Var = i0Var2;
            str = str5;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
            }
        }
        if (z11) {
            ue.a aVar6 = this.f35617j;
            if (aVar6.c(str)) {
                String k13 = a0.a.k("Finalizing native report for session ", str);
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", k13, null);
                }
                aVar6.a(str).getClass();
                Log.w("FirebaseCrashlytics", "No minidump data found for session " + str, null);
                Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str, null);
                Log.w("FirebaseCrashlytics", "No native core present", null);
            }
        }
        if (z10 == 0) {
            z12 = false;
            str2 = (String) arrayList.get(0);
        } else {
            z12 = false;
            i iVar = this.f35619l.f35595b;
            synchronized (iVar) {
                if (!Objects.equals(iVar.f35585b, null)) {
                    iVar.f35585b = null;
                }
            }
            str2 = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() / 1000;
        df.b bVar32 = i0Var.f35588b;
        dVar = bVar32.f11945b;
        dVar.a(".com.google.firebase.crashlytics");
        dVar.a(".com.google.firebase.crashlytics-ndk");
        if (!dVar.f11949a.isEmpty()) {
            dVar.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = dVar.f11950b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: df.c
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z12; r10 < length; r10++) {
                    dVar.a(list[r10]);
                }
            }
        }
        descendingSet = new TreeSet(df.d.e(bVar32.f11945b.f11952d.list())).descendingSet();
        if (str2 != null) {
            descendingSet.remove(str2);
        }
        if (descendingSet.size() > 8) {
            while (descendingSet.size() > 8) {
                String str11 = (String) descendingSet.last();
                String k14 = a0.a.k("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", k14, null);
                }
                df.d.d(new File(dVar.f11952d, str11));
                descendingSet.remove(str11);
            }
        }
        boolean z152 = z12;
        loop3: for (String str12 : descendingSet) {
            String k15 = a0.a.k("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", k15, null);
            }
            k kVar = df.b.f11943i;
            File file3 = new File(dVar.f11952d, str12);
            file3.mkdirs();
            List e13 = df.d.e(file3.listFiles(kVar));
            if (e13.isEmpty()) {
                String i14 = a0.f.i("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", i14, null);
                }
            } else {
                Collections.sort(e13);
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = e13.iterator();
                while (true) {
                    boolean z16 = z152;
                    while (true) {
                        boolean hasNext = it3.hasNext();
                        bf.a aVar7 = df.b.f11942g;
                        if (hasNext) {
                            File file4 = (File) it3.next();
                            try {
                                String d5 = df.b.d(file4);
                                aVar7.getClass();
                                try {
                                    JsonReader jsonReader = new JsonReader(new StringReader(d5));
                                    try {
                                        af.l e14 = bf.a.e(jsonReader);
                                        jsonReader.close();
                                        arrayList4.add(e14);
                                        if (!z16) {
                                            String name = file4.getName();
                                            if (name.startsWith("event") && name.endsWith("_")) {
                                                z13 = true;
                                            } else {
                                                z13 = z152;
                                            }
                                            if (!z13) {
                                                break;
                                            }
                                        }
                                        z16 = true;
                                    } finally {
                                        break loop3;
                                    }
                                } catch (IllegalStateException e15) {
                                    throw new IOException(e15);
                                    break loop3;
                                }
                            } catch (IOException e16) {
                                Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e16);
                            }
                        } else if (arrayList4.isEmpty()) {
                            Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str12, null);
                        } else {
                            String d10 = new ze.g(dVar).d(str12);
                            i iVar2 = bVar32.f11947d.f35595b;
                            synchronized (iVar2) {
                                if (Objects.equals(iVar2.f35585b, str12)) {
                                    substring = iVar2.f35586c;
                                } else {
                                    df.d dVar3 = iVar2.f35584a;
                                    h hVar2 = i.f35582d;
                                    dVar3.getClass();
                                    File file5 = new File(dVar3.f11952d, str12);
                                    file5.mkdirs();
                                    List e17 = df.d.e(file5.listFiles(hVar2));
                                    if (e17.isEmpty()) {
                                        Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
                                        substring = null;
                                    } else {
                                        substring = ((File) Collections.min(e17, i.f35583e)).getName().substring(4);
                                    }
                                }
                            }
                            File b14 = dVar.b(str12, "report");
                            try {
                                String d11 = df.b.d(b14);
                                aVar7.getClass();
                                af.b n10 = bf.a.i(d11).n(d10, currentTimeMillis2, z16);
                                b.a aVar8 = new b.a(n10);
                                aVar8.f633g = substring;
                                f0.e eVar2 = n10.f624k;
                                if (eVar2 != null) {
                                    h.a m4 = eVar2.m();
                                    m4.f699c = substring;
                                    aVar8.f635j = m4.a();
                                }
                                af.b a15 = aVar8.a();
                                if (a15.f624k != null) {
                                    b.a aVar9 = new b.a(a15);
                                    h.a m7 = a15.f624k.m();
                                    m7.f706k = arrayList4;
                                    aVar9.f635j = m7.a();
                                    af.b a16 = aVar9.a();
                                    f0.e eVar3 = a16.f624k;
                                    if (eVar3 != null) {
                                        String str13 = "appQualitySessionId: " + substring;
                                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                            Log.d("FirebaseCrashlytics", str13, null);
                                        }
                                        if (z16) {
                                            file = new File(dVar.f11954f, eVar3.h());
                                        } else {
                                            file = new File(dVar.f11953e, eVar3.h());
                                        }
                                        df.b.e(file, bf.a.f6728a.a(a16));
                                    }
                                } else {
                                    throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                                    break;
                                }
                            } catch (IOException e18) {
                                Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b14, e18);
                            }
                        }
                    }
                }
            }
            df.d.d(new File(dVar.f11952d, str12));
            z152 = false;
        }
        ((ff.f) bVar32.f11946c).b().f13803a.getClass();
        ArrayList b102 = bVar32.b();
        size = b102.size();
        if (size <= 4) {
            Iterator it4 = b102.subList(4, size).iterator();
            while (it4.hasNext()) {
                ((File) it4.next()).delete();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    public final void c(String str, Boolean bool) {
        int i10;
        Integer num;
        Map unmodifiableMap;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String k10 = a0.a.k("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", k10, null);
        }
        Locale locale = Locale.US;
        String format = String.format(locale, "Crashlytics Android SDK/%s", "19.2.1");
        f0 f0Var = this.f35614f;
        xe.a aVar = this.h;
        af.c0 c0Var = new af.c0(f0Var.f35573c, aVar.f35539f, aVar.f35540g, ((c) f0Var.c()).f35552a, b0.determineFrom(aVar.f35537d).getId(), aVar.h);
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        af.e0 e0Var = new af.e0(str2, str3, g.h());
        Context context = this.f35609a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        ?? ordinal = g.a.getValue().ordinal();
        String str4 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a10 = g.a(context);
        boolean g4 = g.g();
        int c10 = g.c();
        String str5 = Build.MANUFACTURER;
        String str6 = Build.PRODUCT;
        this.f35617j.d(str, format, currentTimeMillis, new af.b0(c0Var, e0Var, new af.d0(ordinal, str4, availableProcessors, a10, statFs.getBlockCount() * statFs.getBlockSize(), g4, c10, str5, str6)));
        if (bool.booleanValue() && str != null) {
            ze.l lVar = this.f35612d;
            String str7 = lVar.f38358c;
            synchronized (str7) {
                try {
                    try {
                        lVar.f38358c = str;
                        ze.d reference = lVar.f38359d.f38363a.getReference();
                        synchronized (reference) {
                            unmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f38326a));
                        }
                        lVar.f38357b.f37514b.a(new v0(lVar, str, unmodifiableMap, lVar.f38361f.a(), 3));
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ordinal = str7;
                    throw th;
                }
            }
        }
        this.f35616i.a(str);
        i iVar = this.f35619l.f35595b;
        synchronized (iVar) {
            if (!Objects.equals(iVar.f35585b, str)) {
                df.d dVar = iVar.f35584a;
                String str8 = iVar.f35586c;
                if (str != null && str8 != null) {
                    try {
                        dVar.b(str, "aqs.".concat(str8)).createNewFile();
                    } catch (IOException e10) {
                        Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e10);
                    }
                }
                iVar.f35585b = str;
            }
        }
        i0 i0Var = this.f35620m;
        x xVar = i0Var.f35587a;
        xVar.getClass();
        Charset charset = af.f0.f683a;
        b.a aVar2 = new b.a();
        aVar2.f627a = "19.2.1";
        xe.a aVar3 = xVar.f35657c;
        String str9 = aVar3.f35534a;
        if (str9 != null) {
            aVar2.f628b = str9;
            f0 f0Var2 = xVar.f35656b;
            String str10 = ((c) f0Var2.c()).f35552a;
            if (str10 != null) {
                aVar2.f630d = str10;
                aVar2.f631e = ((c) f0Var2.c()).f35553b;
                aVar2.f632f = ((c) f0Var2.c()).f35554c;
                String str11 = aVar3.f35539f;
                if (str11 != null) {
                    aVar2.h = str11;
                    String str12 = aVar3.f35540g;
                    if (str12 != null) {
                        aVar2.f634i = str12;
                        aVar2.f629c = 4;
                        aVar2.f638m = (byte) (aVar2.f638m | 1);
                        h.a aVar4 = new h.a();
                        aVar4.f702f = false;
                        byte b9 = (byte) (aVar4.f708m | 2);
                        aVar4.f700d = currentTimeMillis;
                        aVar4.f708m = (byte) (b9 | 1);
                        if (str != null) {
                            aVar4.f698b = str;
                            String str13 = x.f35654g;
                            if (str13 != null) {
                                aVar4.f697a = str13;
                                String str14 = f0Var2.f35573c;
                                if (str14 != null) {
                                    String str15 = ((c) f0Var2.c()).f35552a;
                                    ue.d dVar2 = aVar3.h;
                                    if (dVar2.f32500b == null) {
                                        dVar2.f32500b = new d.a(dVar2);
                                    }
                                    d.a aVar5 = dVar2.f32500b;
                                    String str16 = aVar5.f32501a;
                                    if (aVar5 == null) {
                                        dVar2.f32500b = new d.a(dVar2);
                                    }
                                    aVar4.f703g = new af.i(str14, str11, str12, str15, str16, dVar2.f32500b.f32502b);
                                    z.a aVar6 = new z.a();
                                    aVar6.f830a = 3;
                                    aVar6.f834e = (byte) (aVar6.f834e | 1);
                                    aVar6.f831b = str2;
                                    aVar6.f832c = str3;
                                    aVar6.f833d = g.h();
                                    aVar6.f834e = (byte) (aVar6.f834e | 2);
                                    aVar4.f704i = aVar6.a();
                                    StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                    String str17 = Build.CPU_ABI;
                                    if (TextUtils.isEmpty(str17) || (num = (Integer) x.f35653f.get(str17.toLowerCase(locale))) == null) {
                                        i10 = 7;
                                    } else {
                                        i10 = num.intValue();
                                    }
                                    int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                    long a11 = g.a(xVar.f35655a);
                                    long blockCount = statFs2.getBlockCount() * statFs2.getBlockSize();
                                    boolean g10 = g.g();
                                    int c11 = g.c();
                                    k.a aVar7 = new k.a();
                                    aVar7.f724a = i10;
                                    byte b10 = (byte) (aVar7.f732j | 1);
                                    aVar7.f725b = str4;
                                    aVar7.f726c = availableProcessors2;
                                    aVar7.f727d = a11;
                                    aVar7.f728e = blockCount;
                                    aVar7.f729f = g10;
                                    aVar7.f730g = c11;
                                    aVar7.f732j = (byte) (((byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16)) | 32);
                                    aVar7.h = str5;
                                    aVar7.f731i = str6;
                                    aVar4.f705j = aVar7.a();
                                    aVar4.f707l = 3;
                                    aVar4.f708m = (byte) (aVar4.f708m | 4);
                                    aVar2.f635j = aVar4.a();
                                    af.b a12 = aVar2.a();
                                    df.d dVar3 = i0Var.f35588b.f11945b;
                                    f0.e eVar = a12.f624k;
                                    if (eVar == null) {
                                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                            Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                            return;
                                        }
                                        return;
                                    }
                                    String h = eVar.h();
                                    try {
                                        df.b.f11942g.getClass();
                                        df.b.e(dVar3.b(h, "report"), bf.a.f6728a.a(a12));
                                        File b11 = dVar3.b(h, "start-time");
                                        long j10 = eVar.j();
                                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b11), df.b.f11940e);
                                        try {
                                            outputStreamWriter.write("");
                                            b11.setLastModified(j10 * 1000);
                                            outputStreamWriter.close();
                                        } finally {
                                        }
                                    } catch (IOException e11) {
                                        String k11 = a0.a.k("Could not persist report for session ", h);
                                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                            Log.d("FirebaseCrashlytics", k11, e11);
                                        }
                                    }
                                } else {
                                    throw new NullPointerException("Null identifier");
                                }
                            } else {
                                throw new NullPointerException("Null generator");
                            }
                        } else {
                            throw new NullPointerException("Null identifier");
                        }
                    } else {
                        throw new NullPointerException("Null displayVersion");
                    }
                } else {
                    throw new NullPointerException("Null buildVersion");
                }
            } else {
                throw new NullPointerException("Null installationUuid");
            }
        } else {
            throw new NullPointerException("Null gmpAppId");
        }
    }

    public final boolean d(ff.h hVar) {
        boolean z10;
        ye.f.a();
        z zVar = this.f35621n;
        if (zVar != null && zVar.f35664e.get()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", null);
        }
        try {
            b(true, hVar, true);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", null);
            }
            return true;
        } catch (Exception e10) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e10);
            return false;
        }
    }

    public final String e() {
        df.b bVar = this.f35620m.f35588b;
        bVar.getClass();
        NavigableSet descendingSet = new TreeSet(df.d.e(bVar.f11945b.f11952d.list())).descendingSet();
        if (!descendingSet.isEmpty()) {
            return (String) descendingSet.first();
        }
        return null;
    }

    public final void g() {
        boolean z10;
        try {
            String f10 = f();
            if (f10 != null) {
                try {
                    this.f35612d.f38360e.a("com.crashlytics.version-control-info", f10);
                } catch (IllegalArgumentException e10) {
                    Context context = this.f35609a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            throw e10;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e11) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e11);
        }
    }

    public final void h(Task<ff.c> task) {
        boolean z10;
        Task<Void> task2;
        Task a10;
        df.d dVar = this.f35620m.f35588b.f11945b;
        if (df.d.e(dVar.f11953e.listFiles()).isEmpty() && df.d.e(dVar.f11954f.listFiles()).isEmpty() && df.d.e(dVar.f11955g.listFiles()).isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        TaskCompletionSource<Boolean> taskCompletionSource = this.f35622o;
        if (!z10) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        nd.d dVar2 = nd.d.f24381w;
        dVar2.n("Crash reports are available to be sent.");
        a0 a0Var = this.f35610b;
        if (a0Var.b()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Automatic data collection is enabled. Allowing upload.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            a10 = Tasks.forResult(Boolean.TRUE);
        } else {
            dVar2.c("Automatic data collection is disabled.");
            dVar2.n("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (a0Var.f35543c) {
                task2 = a0Var.f35544d.getTask();
            }
            Task<TContinuationResult> onSuccessTask = task2.onSuccessTask(new o());
            dVar2.c("Waiting for send/deleteUnsentReports to be called.");
            a10 = ye.a.a(onSuccessTask, this.f35623p.getTask());
        }
        a10.onSuccessTask(this.f35613e.f37513a, new a(task));
    }
}
