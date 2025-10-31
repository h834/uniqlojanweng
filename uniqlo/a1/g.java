package a1;

import ag.g0;
import ag.j0;
import ag.o0;
import ag.q0;
import an.o1;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.webkit.ValueCallback;
import androidx.credentials.playservices.HiddenActivity;
import androidx.fragment.app.n0;
import androidx.media3.common.p;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.abt.AbtException;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingRegistrar;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import d2.j;
import dm.w;
import ea.u;
import gh.a;
import gh.b;
import h2.d0;
import hr.h;
import i2.y;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l2.m;
import ma.a;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.json.JSONArray;
import org.json.JSONException;
import re.r;
import vb.p;
import wq.l;
import xe.a0;
import xe.b0;
import xe.f0;
import xe.i0;
import xe.q;
import xe.z;
import z2.g;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements OnFailureListener, j.a, g.b.a, l, n0, SmartTabLayout.d, a.InterfaceC0310a, Continuation, fq.c, g0.b, ExpandableLayout.b, f.b, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f132a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f133b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f132a = i10;
        this.f133b = obj;
    }

    @Override // wq.l
    public void a(h.a emitter) {
        Pair<Double, Double> pair;
        h8.d this$0 = (h8.d) this.f133b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        PackageManager packageManager = this$0.f15624a.getPackageManager();
        Context context = this$0.f15624a;
        if (packageManager.checkPermission("android.permission.ACCESS_COARSE_LOCATION", context.getPackageName()) != 0) {
            SecurityException securityException = new SecurityException("Permissions must be allowed.");
            if (!emitter.c(securityException)) {
                rr.a.a(securityException);
                return;
            }
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this$0.f15629f < 900000 && (pair = this$0.f15630g) != null) {
            emitter.b(pair);
            return;
        }
        try {
            com.google.android.gms.common.api.a<a.d.c> aVar = vb.k.f33295a;
            vb.e eVar = new vb.e(context);
            Intrinsics.checkNotNullExpressionValue(eVar, "getFusedLocationProviderClient(...)");
            this$0.f15627d = eVar;
            p pVar = new p(context);
            Intrinsics.checkNotNullExpressionValue(pVar, "getSettingsClient(...)");
            LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, false, Long.MAX_VALUE, a.e.API_PRIORITY_OTHER, 0.0f, 0L, true);
            Intrinsics.checkNotNullExpressionValue(locationRequest, "create(...)");
            locationRequest.X(10000L);
            locationRequest.Y(100);
            ArrayList arrayList = new ArrayList();
            arrayList.add(locationRequest);
            vb.l lVar = new vb.l(arrayList, false, false);
            Intrinsics.checkNotNullExpressionValue(lVar, "build(...)");
            this$0.f15628e = new h8.b(this$0, currentTimeMillis, emitter);
            s.a aVar2 = new s.a();
            aVar2.f8630a = new n2.p(lVar);
            aVar2.f8633d = 2426;
            pVar.doRead(aVar2.a()).addOnSuccessListener(new e(new h8.c(this$0, locationRequest), 1)).addOnFailureListener(new i2.d(5, this$0, emitter));
        } catch (Throwable th2) {
            if (!emitter.c(th2)) {
                rr.a.a(th2);
            }
        }
    }

    @Override // fq.c, ba.g
    public Object apply(Object obj) {
        int i10 = this.f132a;
        Object obj2 = this.f133b;
        switch (i10) {
            case 9:
                return (qh.c) obj2;
            default:
                q0 q0Var = (q0) obj2;
                o0 o0Var = (o0) obj;
                j0 j0Var = q0Var.f943a;
                j0Var.getClass();
                return new kq.f(new kq.d(new g9.e(1, j0Var, o0Var)), hq.a.f16138d, new y(5, q0Var, o0Var));
        }
    }

    @Override // f.b
    public void b(Object obj) {
        Uri fromFile;
        dp.b this$0 = (dp.b) this.f133b;
        String str = (String) obj;
        LinkedHashMap linkedHashMap = dp.b.O0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (str != null) {
            this$0.getClass();
            if (Intrinsics.a(Uri.parse(str).getScheme(), "content")) {
                fromFile = Uri.parse(str);
            } else {
                fromFile = Uri.fromFile(new File(str));
            }
            ValueCallback<Uri[]> valueCallback = this$0.M0;
            if (valueCallback != null) {
                Intrinsics.c(fromFile);
                valueCallback.onReceiveValue(new Uri[]{fromFile});
            }
            vt.a.f33658a.f("Select a file.", new Object[0]);
        } else {
            ValueCallback<Uri[]> valueCallback2 = this$0.M0;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(null);
            }
            vt.a.f33658a.f("Cancel file selection.", new Object[0]);
        }
        this$0.M0 = null;
    }

    @Override // net.cachapa.expandablelayout.ExpandableLayout.b
    public void c(int i10, float f10) {
        boolean z10;
        w this$0 = (w) this.f133b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Float f11 = this$0.u;
        if (i10 == 1 ? !(f11 == null || f11.floatValue() <= f10) : !(i10 != 2 || f11 == null || f11.floatValue() >= f10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this$0.u = Float.valueOf(f10);
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            this$0.u = null;
                            this$0.f12098f.c(o1.f1589a);
                            return;
                        }
                        return;
                    }
                    this$0.f12097e.c(o1.f1589a);
                    return;
                }
                this$0.f12099i.c(o1.f1589a);
                return;
            }
            this$0.u = null;
            this$0.f12100p.c(o1.f1589a);
        }
    }

    public void d(byte[] bArr) {
        ba.h hVar = (ba.h) this.f133b;
        ba.a aVar = new ba.a(bArr, ba.e.DEFAULT, null);
        u uVar = (u) hVar;
        uVar.getClass();
        uVar.a(aVar, new a2.d(11));
    }

    @Override // androidx.fragment.app.n0
    public void e(Bundle bundle, String str) {
        Function0 function0 = (Function0) this.f133b;
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(bundle, "<anonymous parameter 1>");
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // ma.a.InterfaceC0310a
    public Object execute() {
        return ((la.c) this.f133b).C();
    }

    public void f(Display display) {
        z2.g gVar = (z2.g) this.f133b;
        gVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            gVar.f37927k = refreshRate;
            gVar.f37928l = (refreshRate * 80) / 100;
        } else {
            d2.k.f("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            gVar.f37927k = -9223372036854775807L;
            gVar.f37928l = -9223372036854775807L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0458  */
    @Override // re.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(r rVar) {
        int i10;
        Throwable th2;
        String str;
        te.c cVar;
        long currentTimeMillis;
        xe.a aVar;
        String str2;
        ff.f fVar;
        Task<Void> task;
        Task onSuccessTask;
        df.d dVar;
        Context context;
        boolean z10;
        xe.a aVar2;
        boolean z11;
        ff.f fVar2;
        boolean z12;
        boolean exists;
        boolean z13;
        boolean z14;
        Resources resources;
        ff.c a10;
        int i11 = this.f132a;
        Object obj = this.f133b;
        switch (i11) {
            case 0:
                CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) obj;
                int i12 = CrashlyticsRegistrar.f9881c;
                crashlyticsRegistrar.getClass();
                ye.f.f37512d.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                fe.f fVar3 = (fe.f) rVar.a(fe.f.class);
                gg.c cVar2 = (gg.c) rVar.a(gg.c.class);
                fg.a h = rVar.h(ue.a.class);
                fg.a h10 = rVar.h(je.a.class);
                fg.a h11 = rVar.h(dh.a.class);
                ExecutorService executorService = (ExecutorService) rVar.c(crashlyticsRegistrar.f9882a);
                ExecutorService executorService2 = (ExecutorService) rVar.c(crashlyticsRegistrar.f9883b);
                fVar3.a();
                Context context2 = fVar3.f13782a;
                String packageName = context2.getPackageName();
                Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 19.2.1 for " + packageName, null);
                ye.f fVar4 = new ye.f(executorService, executorService2);
                df.d dVar2 = new df.d(context2);
                a0 a0Var = new a0(fVar3);
                f0 f0Var = new f0(context2, packageName, cVar2, a0Var);
                ue.b bVar = new ue.b(h);
                te.a aVar3 = new te.a(h10);
                xe.j subscriber = new xe.j(a0Var, dVar2);
                gh.a aVar4 = gh.a.f14785a;
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                b.a aVar5 = b.a.CRASHLYTICS;
                gh.a aVar6 = gh.a.f14785a;
                a.C0198a a11 = gh.a.a(aVar5);
                if (a11.f14788b != null) {
                    Log.d("SessionsDependencies", "Subscriber " + aVar5 + " already registered.");
                } else {
                    a11.f14788b = subscriber;
                    Log.d("SessionsDependencies", "Subscriber " + aVar5 + " registered.");
                    a11.f14787a.b(null);
                }
                xe.w wVar = new xe.w(fVar3, f0Var, bVar, a0Var, new d(aVar3, 11), new gl.i(aVar3, 8), dVar2, subscriber, new ue.g(h11), fVar4);
                ye.f fVar5 = wVar.f35652o;
                fVar3.a();
                String str3 = fVar3.f13784c.f13795b;
                String d5 = xe.g.d(context2);
                ArrayList arrayList = new ArrayList();
                int e10 = xe.g.e(context2, "com.google.firebase.crashlytics.build_ids_lib", "array");
                int e11 = xe.g.e(context2, "com.google.firebase.crashlytics.build_ids_arch", "array");
                int e12 = xe.g.e(context2, "com.google.firebase.crashlytics.build_ids_build_id", "array");
                if (e10 != 0 && e11 != 0 && e12 != 0) {
                    String[] stringArray = context2.getResources().getStringArray(e10);
                    String[] stringArray2 = context2.getResources().getStringArray(e11);
                    String[] stringArray3 = context2.getResources().getStringArray(e12);
                    if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                        for (int i13 = 0; i13 < stringArray3.length; i13++) {
                            arrayList.add(new xe.e(stringArray[i13], stringArray2[i13], stringArray3[i13]));
                        }
                        th2 = null;
                        i10 = 3;
                    } else {
                        String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                        i10 = 3;
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", format, null);
                        }
                        th2 = null;
                    }
                } else {
                    String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e10), Integer.valueOf(e11), Integer.valueOf(e12));
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", format2, null);
                        th2 = null;
                        i10 = 3;
                    } else {
                        i10 = 3;
                        th2 = null;
                    }
                }
                String k10 = a0.a.k("Mapping file ID is: ", d5);
                if (Log.isLoggable("FirebaseCrashlytics", i10)) {
                    Log.d("FirebaseCrashlytics", k10, th2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    xe.e eVar = (xe.e) it.next();
                    Object[] objArr = new Object[i10];
                    objArr[0] = eVar.f35562a;
                    objArr[1] = eVar.f35563b;
                    objArr[2] = eVar.f35564c;
                    String format3 = String.format("Build id for %s on %s: %s", objArr);
                    if (Log.isLoggable("FirebaseCrashlytics", i10)) {
                        Log.d("FirebaseCrashlytics", format3, null);
                    }
                }
                ue.d dVar3 = new ue.d(context2);
                try {
                    String packageName2 = context2.getPackageName();
                    String d10 = f0Var.d();
                    PackageInfo packageInfo = context2.getPackageManager().getPackageInfo(packageName2, 0);
                    String l10 = Long.toString(packageInfo.getLongVersionCode());
                    String str4 = packageInfo.versionName;
                    if (str4 == null) {
                        str4 = "0.0";
                    }
                    String str5 = str4;
                    aVar = new xe.a(str3, d5, arrayList, d10, packageName2, l10, str5, dVar3);
                    String k11 = a0.a.k("Installer package name is: ", d10);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", k11, null);
                    }
                    ci.b bVar2 = new ci.b(27);
                    String d11 = f0Var.d();
                    dt.i iVar = new dt.i(28);
                    hb.b bVar3 = new hb.b(iVar, 6);
                    m mVar = new m(dVar2);
                    Locale locale = Locale.US;
                    ff.b bVar4 = new ff.b(String.format(locale, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str3), bVar2);
                    String str6 = Build.MANUFACTURER;
                    String str7 = f0.h;
                    String format4 = String.format(locale, "%s/%s", str6.replaceAll(str7, ""), Build.MODEL.replaceAll(str7, ""));
                    String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str7, "");
                    String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str7, "");
                    String[] strArr = {xe.g.d(context2), str3, str5, l10};
                    ArrayList arrayList2 = new ArrayList();
                    int i14 = 0;
                    for (int i15 = 4; i14 < i15; i15 = 4) {
                        String str8 = strArr[i14];
                        if (str8 != null) {
                            arrayList2.add(str8.replace("-", "").toLowerCase(Locale.US));
                        }
                        i14++;
                    }
                    Collections.sort(arrayList2);
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        sb2.append((String) it2.next());
                    }
                    String sb3 = sb2.toString();
                    if (sb3.length() > 0) {
                        str2 = xe.g.i(sb3);
                    } else {
                        str2 = null;
                    }
                    fVar = new ff.f(context2, new ff.i(str3, format4, replaceAll, replaceAll2, f0Var, str2, str5, l10, b0.determineFrom(d11).getId()), iVar, bVar3, mVar, bVar4, a0Var);
                    ff.d dVar4 = ff.d.USE_CACHE;
                    boolean z15 = !fVar.f13815a.getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(fVar.f13816b.f13828f);
                    AtomicReference<TaskCompletionSource<ff.c>> atomicReference = fVar.f13822i;
                    AtomicReference<ff.c> atomicReference2 = fVar.h;
                    if (!z15 && (a10 = fVar.a(dVar4)) != null) {
                        atomicReference2.set(a10);
                        atomicReference.get().trySetResult(a10);
                        onSuccessTask = Tasks.forResult(null);
                    } else {
                        ff.c a12 = fVar.a(ff.d.IGNORE_CACHE_EXPIRATION);
                        if (a12 != null) {
                            atomicReference2.set(a12);
                            atomicReference.get().trySetResult(a12);
                        }
                        a0 a0Var2 = fVar.f13821g;
                        Task<Void> task2 = a0Var2.h.getTask();
                        synchronized (a0Var2.f35543c) {
                            task = a0Var2.f35544d.getTask();
                        }
                        onSuccessTask = ye.a.a(task2, task).onSuccessTask(fVar4.f37513a, new ff.e(fVar, fVar4));
                    }
                    onSuccessTask.addOnFailureListener(new a2.c(15));
                    dVar = wVar.f35646i;
                    context = wVar.f35639a;
                } catch (PackageManager.NameNotFoundException e13) {
                    str = "FirebaseCrashlytics";
                    Log.e(str, "Error retrieving app package info.", e13);
                    cVar = null;
                }
                if (context != null && (resources = context.getResources()) != null) {
                    int e14 = xe.g.e(context, "com.crashlytics.RequireBuildId", "bool");
                    if (e14 > 0) {
                        z10 = resources.getBoolean(e14);
                    } else {
                        int e15 = xe.g.e(context, "com.crashlytics.RequireBuildId", "string");
                        if (e15 > 0) {
                            z10 = Boolean.parseBoolean(context.getString(e15));
                        }
                    }
                    if (z10) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Configured not to require a build ID.", null);
                        }
                        aVar2 = aVar;
                    } else {
                        aVar2 = aVar;
                        if (TextUtils.isEmpty(aVar2.f35535b)) {
                            Log.e("FirebaseCrashlytics", ".");
                            Log.e("FirebaseCrashlytics", ".     |  | ");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                            Log.e("FirebaseCrashlytics", ".    \\    /");
                            Log.e("FirebaseCrashlytics", ".     \\  /");
                            Log.e("FirebaseCrashlytics", ".      \\/");
                            Log.e("FirebaseCrashlytics", ".");
                            Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                            Log.e("FirebaseCrashlytics", ".");
                            Log.e("FirebaseCrashlytics", ".      /\\");
                            Log.e("FirebaseCrashlytics", ".     /  \\");
                            Log.e("FirebaseCrashlytics", ".    /    \\");
                            Log.e("FirebaseCrashlytics", ".   / |  | \\");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".     |  |");
                            Log.e("FirebaseCrashlytics", ".");
                            z11 = false;
                            if (z11) {
                                String str9 = new xe.f().f35569a;
                                try {
                                    wVar.f35644f = new h2.j0(3, "crash_marker", dVar);
                                    wVar.f35643e = new h2.j0(3, "initialization_marker", dVar);
                                    ze.l lVar = new ze.l(str9, dVar, fVar5);
                                    ze.e eVar2 = new ze.e(dVar);
                                    gf.a aVar7 = new gf.a(new a7.g());
                                    ue.g gVar = wVar.f35651n;
                                    gVar.getClass();
                                    gVar.f32504a.a(new c(new ue.c(lVar), 12));
                                    try {
                                        try {
                                            wVar.f35645g = new q(wVar.f35639a, wVar.h, wVar.f35640b, wVar.f35646i, wVar.f35644f, aVar2, lVar, eVar2, i0.c(wVar.f35639a, wVar.h, wVar.f35646i, aVar2, eVar2, lVar, aVar7, fVar, wVar.f35641c, wVar.f35649l, wVar.f35652o), wVar.f35650m, wVar.f35648k, wVar.f35649l, wVar.f35652o);
                                            h2.j0 j0Var = wVar.f35643e;
                                            df.d dVar5 = (df.d) j0Var.f15337c;
                                            String str10 = (String) j0Var.f15336b;
                                            dVar5.getClass();
                                            exists = new File(dVar5.f11951c, str10).exists();
                                            try {
                                                Boolean.TRUE.equals((Boolean) fVar5.f37513a.f37506a.submit(new q5.g(wVar, 5)).get(3L, TimeUnit.SECONDS));
                                            } catch (Exception unused) {
                                            }
                                            q qVar = wVar.f35645g;
                                            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                                            qVar.f35613e.f37513a.a(new s1.b(str9, 6, qVar));
                                            fVar2 = fVar;
                                            try {
                                                z zVar = new z(new xe.l(qVar), fVar2, defaultUncaughtExceptionHandler, qVar.f35617j);
                                                qVar.f35621n = zVar;
                                                Thread.setDefaultUncaughtExceptionHandler(zVar);
                                            } catch (Exception e16) {
                                                e = e16;
                                                str = "FirebaseCrashlytics";
                                                Log.e(str, "Crashlytics was not started due to an exception during initialization", e);
                                                wVar.f35645g = null;
                                                z12 = false;
                                                if (z12) {
                                                }
                                                cVar = new te.c(wVar);
                                                currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                                if (currentTimeMillis > 16) {
                                                }
                                                return cVar;
                                            }
                                        } catch (Exception e17) {
                                            e = e17;
                                            fVar2 = fVar;
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        fVar2 = fVar;
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    fVar2 = fVar;
                                    str = "FirebaseCrashlytics";
                                }
                                if (exists) {
                                    if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                                        if (activeNetworkInfo != null) {
                                            if (activeNetworkInfo.isConnectedOrConnecting()) {
                                            }
                                        }
                                        z14 = false;
                                        if (z14) {
                                            str = "FirebaseCrashlytics";
                                            try {
                                                if (Log.isLoggable(str, 3)) {
                                                    Log.d(str, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                                                }
                                                wVar.b(fVar2);
                                            } catch (Exception e20) {
                                                e = e20;
                                                Log.e(str, "Crashlytics was not started due to an exception during initialization", e);
                                                wVar.f35645g = null;
                                                z12 = false;
                                                if (z12) {
                                                }
                                                cVar = new te.c(wVar);
                                                currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                                if (currentTimeMillis > 16) {
                                                }
                                                return cVar;
                                            }
                                            z12 = false;
                                            if (z12) {
                                                fVar5.f37513a.a(new xe.s(wVar, fVar2, 1));
                                            }
                                            cVar = new te.c(wVar);
                                            currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                            if (currentTimeMillis > 16) {
                                                String str11 = "Initializing Crashlytics blocked main for " + currentTimeMillis + " ms";
                                                if (Log.isLoggable(str, 3)) {
                                                    Log.d(str, str11, null);
                                                }
                                            }
                                            return cVar;
                                        }
                                    }
                                    z14 = true;
                                    if (z14) {
                                    }
                                }
                                str = "FirebaseCrashlytics";
                                if (Log.isLoggable(str, 3)) {
                                    Log.d(str, "Successfully configured exception handler.", null);
                                }
                                z12 = true;
                                if (z12) {
                                }
                                cVar = new te.c(wVar);
                                currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                if (currentTimeMillis > 16) {
                                }
                                return cVar;
                            }
                            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                        }
                    }
                    z11 = true;
                    if (z11) {
                    }
                }
                z10 = true;
                if (z10) {
                }
                z11 = true;
                if (z11) {
                }
                break;
            case 1:
                return FirebaseInAppMessagingRegistrar.a((FirebaseInAppMessagingRegistrar) obj, rVar);
            default:
                return FirebaseMessagingRegistrar.a((re.q) obj, rVar);
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        switch (this.f132a) {
            case 1:
                androidx.media3.common.w wVar = (androidx.media3.common.w) this.f133b;
                int i10 = d0.f15183l0;
                ((p.c) obj).T(wVar);
                return;
            default:
                ((i2.b) obj).getClass();
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception e10) {
        String str;
        HiddenActivity this$0 = (HiddenActivity) this.f133b;
        int i10 = HiddenActivity.f3059c;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e10, "e");
        if ((e10 instanceof ApiException) && b1.a.f6384a.contains(Integer.valueOf(((ApiException) e10).getStatusCode()))) {
            str = "CREATE_INTERRUPTED";
        } else {
            str = "CREATE_UNKNOWN";
        }
        ResultReceiver resultReceiver = this$0.f3060a;
        Intrinsics.c(resultReceiver);
        this$0.a(resultReceiver, str, "During save password, found password failure response from one tap " + e10.getMessage());
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z10;
        switch (this.f132a) {
            case 8:
                return (Task) ((Callable) this.f133b).call();
            default:
                ah.d dVar = (ah.d) this.f133b;
                dVar.getClass();
                if (task.isSuccessful()) {
                    bh.b bVar = dVar.f992c;
                    synchronized (bVar) {
                        bVar.f6780c = Tasks.forResult(null);
                    }
                    bh.g gVar = bVar.f6779b;
                    synchronized (gVar) {
                        gVar.f6804a.deleteFile(gVar.f6805b);
                    }
                    bh.c cVar = (bh.c) task.getResult();
                    if (cVar != null) {
                        JSONArray jSONArray = cVar.f6785d;
                        ge.b bVar2 = dVar.f990a;
                        if (bVar2 != null) {
                            try {
                                bVar2.d(ah.d.j(jSONArray));
                            } catch (AbtException e10) {
                                Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e10);
                            } catch (JSONException e11) {
                                Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e11);
                            }
                        }
                        ch.b bVar3 = dVar.f999k;
                        bVar3.getClass();
                        try {
                            eh.c a10 = bVar3.f7434b.a(cVar);
                            Iterator<eh.f> it = bVar3.f7436d.iterator();
                            while (it.hasNext()) {
                                bVar3.f7435c.execute(new l0.g(14, it.next(), a10));
                            }
                        } catch (FirebaseRemoteConfigException e12) {
                            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e12);
                        }
                    } else {
                        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
