package com.google.firebase.messaging;

import android.R;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: DisplayNotification.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f9992a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f9993b;

    /* renamed from: c, reason: collision with root package name */
    public final r f9994c;

    public g(Context context, r rVar, ExecutorService executorService) {
        this.f9992a = executorService;
        this.f9993b = context;
        this.f9994c = rVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(84:20|(83:269|270|(1:24)|25|26|27|(1:29)|266|31|32|33|34|(75:36|(71:38|(1:40)|41|(1:43)|44|(1:46)|47|(61:49|(1:53)|54|(1:56)|57|(1:59)(2:232|(1:237)(1:236))|(1:61)|62|(1:64)(5:220|(1:222)|223|(1:225)(1:231)|(1:227)(2:228|(1:230)))|65|(1:67)(6:199|(5:202|(1:214)(1:208)|(2:210|211)(1:213)|212|200)|215|216|(1:218)|219)|68|(1:70)(1:198)|(1:72)|73|(44:194|195|(1:79)|80|(1:82)|83|(38:85|(1:188)|(1:90)|91|(34:93|(1:186)|(1:98)|99|(30:101|(1:103)|(1:105)|106|(26:181|182|(1:110)|111|(3:171|172|(23:174|(1:176)|177|(1:115)|116|(4:118|119|120|(2:122|(17:124|(3:126|(1:131)(1:129)|130)|132|(1:134)|135|(1:137)|138|(1:140)|141|(1:143)|144|(4:152|153|(1:155)(1:158)|156)|146|147|(1:149)|150|151)(2:163|164))(2:165|166))|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)(2:178|179))|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|75|(44:190|191|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|77|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|238|(63:243|244|245|(1:242)|54|(0)|57|(0)(0)|(0)|62|(0)(0)|65|(0)(0)|68|(0)(0)|(0)|73|(0)|75|(0)|77|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|240|(0)|54|(0)|57|(0)(0)|(0)|62|(0)(0)|65|(0)(0)|68|(0)(0)|(0)|73|(0)|75|(0)|77|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|249|(71:251|(1:253)|41|(0)|44|(0)|47|(0)|238|(0)|240|(0)|54|(0)|57|(0)(0)|(0)|62|(0)(0)|65|(0)(0)|68|(0)(0)|(0)|73|(0)|75|(0)|77|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)(1:261)|254|(3:256|(1:258)(1:260)|259)|41|(0)|44|(0)|47|(0)|238|(0)|240|(0)|54|(0)|57|(0)(0)|(0)|62|(0)(0)|65|(0)(0)|68|(0)(0)|(0)|73|(0)|75|(0)|77|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|262|41|(0)|44|(0)|47|(0)|238|(0)|240|(0)|54|(0)|57|(0)(0)|(0)|62|(0)(0)|65|(0)(0)|68|(0)(0)|(0)|73|(0)|75|(0)|77|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151)|22|(0)|25|26|27|(0)|266|31|32|33|34|(0)|262|41|(0)|44|(0)|47|(0)|238|(0)|240|(0)|54|(0)|57|(0)(0)|(0)|62|(0)(0)|65|(0)(0)|68|(0)(0)|(0)|73|(0)|75|(0)|77|(0)|80|(0)|83|(0)|189|(0)|91|(0)|187|(0)|99|(0)|185|(0)|106|(0)|108|(0)|111|(0)|113|(0)|116|(0)|170|(0)|132|(0)|135|(0)|138|(0)|141|(0)|144|(0)|146|147|(0)|150|151) */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x00b9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x00ba, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        if (r0 != null) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0460 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x037e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0357 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4 A[Catch: NameNotFoundException -> 0x00b9, TRY_LEAVE, TryCatch #0 {NameNotFoundException -> 0x00b9, blocks: (B:27:0x00ae, B:29:0x00b4), top: B:26:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0420  */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r0v182 */
    /* JADX WARN: Type inference failed for: r0v94, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean z10;
        o oVar;
        Context context;
        r rVar;
        Bundle bundle;
        String d5;
        String d10;
        String e10;
        int i10;
        int i11;
        String e11;
        Uri defaultUri;
        String e12;
        Uri uri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        boolean z11;
        PendingIntent broadcast;
        String e13;
        Integer valueOf;
        String e14;
        Integer b9;
        Integer b10;
        Integer b11;
        String e15;
        Long valueOf2;
        JSONArray c10;
        long[] jArr;
        JSONArray c11;
        int[] iArr;
        ?? r02;
        String e16;
        IconCompat iconCompat;
        int i12;
        int i13;
        String string;
        ApplicationInfo applicationInfo;
        if (this.f9994c.a("gcm.n.noui")) {
            return true;
        }
        Context context2 = this.f9993b;
        if (!((KeyguardManager) context2.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context2.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == myPid) {
                        if (next.importance == 100) {
                            z10 = true;
                        }
                    }
                }
            }
        }
        z10 = false;
        if (z10) {
            return false;
        }
        String e17 = this.f9994c.e("gcm.n.image");
        if (!TextUtils.isEmpty(e17)) {
            try {
                oVar = new o(new URL(e17));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e17);
            }
            if (oVar != null) {
                ExecutorService executorService = this.f9992a;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                oVar.f10052b = executorService.submit(new s1.a(17, oVar, taskCompletionSource));
                oVar.f10053c = taskCompletionSource.getTask();
            }
            context = this.f9993b;
            rVar = this.f9994c;
            AtomicInteger atomicInteger = e.f9984a;
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null) {
                bundle = applicationInfo.metaData;
            }
            bundle = Bundle.EMPTY;
            Bundle bundle2 = bundle;
            String e18 = rVar.e("gcm.n.android_channel_id");
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion >= 26) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (!TextUtils.isEmpty(e18)) {
                    if (notificationManager.getNotificationChannel(e18) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel requested (" + e18 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    }
                    String packageName = context.getPackageName();
                    Resources resources = context.getResources();
                    PackageManager packageManager = context.getPackageManager();
                    h0.m mVar = new h0.m(context, e18);
                    d5 = rVar.d(resources, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(d5)) {
                        mVar.f15018e = h0.m.b(d5);
                    }
                    d10 = rVar.d(resources, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(d10)) {
                        mVar.f15019f = h0.m.b(d10);
                        h0.l lVar = new h0.l();
                        lVar.f15013b = h0.m.b(d10);
                        mVar.e(lVar);
                    }
                    e10 = rVar.e("gcm.n.icon");
                    if (!TextUtils.isEmpty(e10)) {
                        i11 = resources.getIdentifier(e10, "drawable", packageName);
                        if (i11 == 0 && (i11 = resources.getIdentifier(e10, "mipmap", packageName)) == 0) {
                            Log.w("FirebaseMessaging", "Icon resource " + e10 + " not found. Notification will use default icon.");
                        }
                        Notification notification = mVar.u;
                        notification.icon = i11;
                        e11 = rVar.e("gcm.n.sound2");
                        if (TextUtils.isEmpty(e11)) {
                            e11 = rVar.e("gcm.n.sound");
                        }
                        if (TextUtils.isEmpty(e11)) {
                            defaultUri = null;
                        } else if (!"default".equals(e11) && resources.getIdentifier(e11, "raw", packageName) != 0) {
                            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + e11);
                        } else {
                            defaultUri = RingtoneManager.getDefaultUri(2);
                        }
                        if (defaultUri != null) {
                            mVar.d(defaultUri);
                        }
                        e12 = rVar.e("gcm.n.click_action");
                        if (!TextUtils.isEmpty(e12)) {
                            launchIntentForPackage = new Intent(e12);
                            launchIntentForPackage.setPackage(packageName);
                            launchIntentForPackage.setFlags(268435456);
                        } else {
                            String e19 = rVar.e("gcm.n.link_android");
                            if (TextUtils.isEmpty(e19)) {
                                e19 = rVar.e("gcm.n.link");
                            }
                            if (!TextUtils.isEmpty(e19)) {
                                uri = Uri.parse(e19);
                            } else {
                                uri = null;
                            }
                            if (uri != null) {
                                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                                launchIntentForPackage.setPackage(packageName);
                                launchIntentForPackage.setData(uri);
                            } else {
                                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                if (launchIntentForPackage == null) {
                                    Log.w("FirebaseMessaging", "No activity found to launch app");
                                }
                            }
                        }
                        if (launchIntentForPackage == null) {
                            activity = null;
                        } else {
                            launchIntentForPackage.addFlags(67108864);
                            Bundle bundle3 = rVar.f10059a;
                            Bundle bundle4 = new Bundle(bundle3);
                            for (String str : bundle3.keySet()) {
                                if (!str.startsWith("google.c.") && !str.startsWith("gcm.n.") && !str.startsWith("gcm.notification.")) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    bundle4.remove(str);
                                }
                            }
                            launchIntentForPackage.putExtras(bundle4);
                            if (rVar.a("google.c.a.e")) {
                                launchIntentForPackage.putExtra("gcm.n.analytics_data", rVar.g());
                            }
                            activity = PendingIntent.getActivity(context, e.f9984a.incrementAndGet(), launchIntentForPackage, 1140850688);
                        }
                        mVar.f15020g = activity;
                        if (!rVar.a("google.c.a.e")) {
                            broadcast = null;
                        } else {
                            broadcast = PendingIntent.getBroadcast(context, e.f9984a.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(rVar.g())), 1140850688);
                        }
                        if (broadcast != null) {
                            notification.deleteIntent = broadcast;
                        }
                        e13 = rVar.e("gcm.n.color");
                        if (!TextUtils.isEmpty(e13)) {
                            try {
                                valueOf = Integer.valueOf(Color.parseColor(e13));
                            } catch (IllegalArgumentException unused2) {
                                Log.w("FirebaseMessaging", "Color is invalid: " + e13 + ". Notification will use default color.");
                            }
                            if (valueOf != null) {
                                mVar.f15027o = valueOf.intValue();
                            }
                            mVar.c(!rVar.a("gcm.n.sticky"));
                            mVar.f15025m = rVar.a("gcm.n.local_only");
                            e14 = rVar.e("gcm.n.ticker");
                            if (e14 != null) {
                                mVar.u.tickerText = h0.m.b(e14);
                            }
                            b9 = rVar.b("gcm.n.notification_priority");
                            if (b9 != null) {
                                if (b9.intValue() < -2 || b9.intValue() > 2) {
                                    Log.w("FirebaseMessaging", "notificationPriority is invalid " + b9 + ". Skipping setting notificationPriority.");
                                }
                                if (b9 != null) {
                                    mVar.f15022j = b9.intValue();
                                }
                                b10 = rVar.b("gcm.n.visibility");
                                if (b10 != null) {
                                    if (b10.intValue() < -1 || b10.intValue() > 1) {
                                        Log.w("NotificationParams", "visibility is invalid: " + b10 + ". Skipping setting visibility.");
                                    }
                                    if (b10 != null) {
                                        mVar.f15028p = b10.intValue();
                                    }
                                    b11 = rVar.b("gcm.n.notification_count");
                                    if (b11 != null) {
                                        if (b11.intValue() < 0) {
                                            Log.w("FirebaseMessaging", "notificationCount is invalid: " + b11 + ". Skipping setting notificationCount.");
                                        }
                                        if (b11 != null) {
                                            mVar.f15021i = b11.intValue();
                                        }
                                        e15 = rVar.e("gcm.n.event_time");
                                        if (!TextUtils.isEmpty(e15)) {
                                            try {
                                                valueOf2 = Long.valueOf(Long.parseLong(e15));
                                            } catch (NumberFormatException unused3) {
                                                Log.w("NotificationParams", "Couldn't parse value of " + r.h("gcm.n.event_time") + "(" + e15 + ") into a long");
                                            }
                                            if (valueOf2 != null) {
                                                mVar.f15023k = true;
                                                notification.when = valueOf2.longValue();
                                            }
                                            c10 = rVar.c("gcm.n.vibrate_timings");
                                            if (c10 != null) {
                                                try {
                                                } catch (NumberFormatException | JSONException unused4) {
                                                    Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + c10 + ". Skipping setting vibrateTimings.");
                                                }
                                                if (c10.length() > 1) {
                                                    int length = c10.length();
                                                    jArr = new long[length];
                                                    for (int i14 = 0; i14 < length; i14++) {
                                                        jArr[i14] = c10.optLong(i14);
                                                    }
                                                    if (jArr != null) {
                                                        notification.vibrate = jArr;
                                                    }
                                                    c11 = rVar.c("gcm.n.light_settings");
                                                    if (c11 != null) {
                                                        iArr = new int[3];
                                                        try {
                                                        } catch (IllegalArgumentException e20) {
                                                            Log.w("NotificationParams", "LightSettings is invalid: " + c11 + ". " + e20.getMessage() + ". Skipping setting LightSettings");
                                                        } catch (JSONException unused5) {
                                                            Log.w("NotificationParams", "LightSettings is invalid: " + c11 + ". Skipping setting LightSettings");
                                                        }
                                                        if (c11.length() == 3) {
                                                            int parseColor = Color.parseColor(c11.optString(0));
                                                            if (parseColor != -16777216) {
                                                                iArr[0] = parseColor;
                                                                iArr[1] = c11.optInt(1);
                                                                iArr[2] = c11.optInt(2);
                                                                if (iArr != null) {
                                                                    int i15 = iArr[0];
                                                                    int i16 = iArr[1];
                                                                    int i17 = iArr[2];
                                                                    notification.ledARGB = i15;
                                                                    notification.ledOnMS = i16;
                                                                    notification.ledOffMS = i17;
                                                                    if (i16 != 0 && i17 != 0) {
                                                                        i12 = 1;
                                                                    } else {
                                                                        i12 = 0;
                                                                    }
                                                                    notification.flags = i12 | ((-2) & notification.flags);
                                                                }
                                                                boolean a10 = rVar.a("gcm.n.default_sound");
                                                                boolean z12 = a10;
                                                                if (rVar.a("gcm.n.default_vibrate_timings")) {
                                                                    z12 = (a10 ? 1 : 0) | 2;
                                                                }
                                                                r02 = z12;
                                                                if (rVar.a("gcm.n.default_light_settings")) {
                                                                    r02 = (z12 ? 1 : 0) | 4;
                                                                }
                                                                notification.defaults = r02;
                                                                if ((r02 & 4) != 0) {
                                                                    notification.flags |= 1;
                                                                }
                                                                e16 = rVar.e("gcm.n.tag");
                                                                if (TextUtils.isEmpty(e16)) {
                                                                    e16 = "FCM-Notification:" + SystemClock.uptimeMillis();
                                                                }
                                                                String str2 = e16;
                                                                if (oVar != null) {
                                                                    try {
                                                                        Task<Bitmap> task = oVar.f10053c;
                                                                        com.google.android.gms.common.internal.r.j(task);
                                                                        Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                                                                        mVar.h = bitmap;
                                                                        h0.j jVar = new h0.j();
                                                                        if (bitmap == null) {
                                                                            iconCompat = null;
                                                                        } else {
                                                                            iconCompat = new IconCompat(1);
                                                                            iconCompat.f3032b = bitmap;
                                                                        }
                                                                        jVar.f15010b = iconCompat;
                                                                        jVar.f15011c = null;
                                                                        jVar.f15012d = true;
                                                                        mVar.e(jVar);
                                                                    } catch (InterruptedException unused6) {
                                                                        Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                                                                        oVar.close();
                                                                        Thread.currentThread().interrupt();
                                                                    } catch (ExecutionException e21) {
                                                                        Log.w("FirebaseMessaging", "Failed to download image: " + e21.getCause());
                                                                    } catch (TimeoutException unused7) {
                                                                        Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                                                                        oVar.close();
                                                                    }
                                                                }
                                                                if (Log.isLoggable("FirebaseMessaging", 3)) {
                                                                    Log.d("FirebaseMessaging", "Showing notification");
                                                                }
                                                                ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str2, 0, mVar.a());
                                                                return true;
                                                            }
                                                            throw new IllegalArgumentException("Transparent color is invalid");
                                                        }
                                                        throw new JSONException("lightSettings don't have all three fields");
                                                    }
                                                    iArr = null;
                                                    if (iArr != null) {
                                                    }
                                                    boolean a102 = rVar.a("gcm.n.default_sound");
                                                    boolean z122 = a102;
                                                    if (rVar.a("gcm.n.default_vibrate_timings")) {
                                                    }
                                                    r02 = z122;
                                                    if (rVar.a("gcm.n.default_light_settings")) {
                                                    }
                                                    notification.defaults = r02;
                                                    if ((r02 & 4) != 0) {
                                                    }
                                                    e16 = rVar.e("gcm.n.tag");
                                                    if (TextUtils.isEmpty(e16)) {
                                                    }
                                                    String str22 = e16;
                                                    if (oVar != null) {
                                                    }
                                                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                                                    }
                                                    ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str22, 0, mVar.a());
                                                    return true;
                                                }
                                                throw new JSONException("vibrateTimings have invalid length");
                                            }
                                            jArr = null;
                                            if (jArr != null) {
                                            }
                                            c11 = rVar.c("gcm.n.light_settings");
                                            if (c11 != null) {
                                            }
                                            iArr = null;
                                            if (iArr != null) {
                                            }
                                            boolean a1022 = rVar.a("gcm.n.default_sound");
                                            boolean z1222 = a1022;
                                            if (rVar.a("gcm.n.default_vibrate_timings")) {
                                            }
                                            r02 = z1222;
                                            if (rVar.a("gcm.n.default_light_settings")) {
                                            }
                                            notification.defaults = r02;
                                            if ((r02 & 4) != 0) {
                                            }
                                            e16 = rVar.e("gcm.n.tag");
                                            if (TextUtils.isEmpty(e16)) {
                                            }
                                            String str222 = e16;
                                            if (oVar != null) {
                                            }
                                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                            }
                                            ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str222, 0, mVar.a());
                                            return true;
                                        }
                                        valueOf2 = null;
                                        if (valueOf2 != null) {
                                        }
                                        c10 = rVar.c("gcm.n.vibrate_timings");
                                        if (c10 != null) {
                                        }
                                        jArr = null;
                                        if (jArr != null) {
                                        }
                                        c11 = rVar.c("gcm.n.light_settings");
                                        if (c11 != null) {
                                        }
                                        iArr = null;
                                        if (iArr != null) {
                                        }
                                        boolean a10222 = rVar.a("gcm.n.default_sound");
                                        boolean z12222 = a10222;
                                        if (rVar.a("gcm.n.default_vibrate_timings")) {
                                        }
                                        r02 = z12222;
                                        if (rVar.a("gcm.n.default_light_settings")) {
                                        }
                                        notification.defaults = r02;
                                        if ((r02 & 4) != 0) {
                                        }
                                        e16 = rVar.e("gcm.n.tag");
                                        if (TextUtils.isEmpty(e16)) {
                                        }
                                        String str2222 = e16;
                                        if (oVar != null) {
                                        }
                                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                                        }
                                        ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str2222, 0, mVar.a());
                                        return true;
                                    }
                                    b11 = null;
                                    if (b11 != null) {
                                    }
                                    e15 = rVar.e("gcm.n.event_time");
                                    if (!TextUtils.isEmpty(e15)) {
                                    }
                                    valueOf2 = null;
                                    if (valueOf2 != null) {
                                    }
                                    c10 = rVar.c("gcm.n.vibrate_timings");
                                    if (c10 != null) {
                                    }
                                    jArr = null;
                                    if (jArr != null) {
                                    }
                                    c11 = rVar.c("gcm.n.light_settings");
                                    if (c11 != null) {
                                    }
                                    iArr = null;
                                    if (iArr != null) {
                                    }
                                    boolean a102222 = rVar.a("gcm.n.default_sound");
                                    boolean z122222 = a102222;
                                    if (rVar.a("gcm.n.default_vibrate_timings")) {
                                    }
                                    r02 = z122222;
                                    if (rVar.a("gcm.n.default_light_settings")) {
                                    }
                                    notification.defaults = r02;
                                    if ((r02 & 4) != 0) {
                                    }
                                    e16 = rVar.e("gcm.n.tag");
                                    if (TextUtils.isEmpty(e16)) {
                                    }
                                    String str22222 = e16;
                                    if (oVar != null) {
                                    }
                                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                                    }
                                    ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str22222, 0, mVar.a());
                                    return true;
                                }
                                b10 = null;
                                if (b10 != null) {
                                }
                                b11 = rVar.b("gcm.n.notification_count");
                                if (b11 != null) {
                                }
                                b11 = null;
                                if (b11 != null) {
                                }
                                e15 = rVar.e("gcm.n.event_time");
                                if (!TextUtils.isEmpty(e15)) {
                                }
                                valueOf2 = null;
                                if (valueOf2 != null) {
                                }
                                c10 = rVar.c("gcm.n.vibrate_timings");
                                if (c10 != null) {
                                }
                                jArr = null;
                                if (jArr != null) {
                                }
                                c11 = rVar.c("gcm.n.light_settings");
                                if (c11 != null) {
                                }
                                iArr = null;
                                if (iArr != null) {
                                }
                                boolean a1022222 = rVar.a("gcm.n.default_sound");
                                boolean z1222222 = a1022222;
                                if (rVar.a("gcm.n.default_vibrate_timings")) {
                                }
                                r02 = z1222222;
                                if (rVar.a("gcm.n.default_light_settings")) {
                                }
                                notification.defaults = r02;
                                if ((r02 & 4) != 0) {
                                }
                                e16 = rVar.e("gcm.n.tag");
                                if (TextUtils.isEmpty(e16)) {
                                }
                                String str222222 = e16;
                                if (oVar != null) {
                                }
                                if (Log.isLoggable("FirebaseMessaging", 3)) {
                                }
                                ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str222222, 0, mVar.a());
                                return true;
                            }
                            b9 = null;
                            if (b9 != null) {
                            }
                            b10 = rVar.b("gcm.n.visibility");
                            if (b10 != null) {
                            }
                            b10 = null;
                            if (b10 != null) {
                            }
                            b11 = rVar.b("gcm.n.notification_count");
                            if (b11 != null) {
                            }
                            b11 = null;
                            if (b11 != null) {
                            }
                            e15 = rVar.e("gcm.n.event_time");
                            if (!TextUtils.isEmpty(e15)) {
                            }
                            valueOf2 = null;
                            if (valueOf2 != null) {
                            }
                            c10 = rVar.c("gcm.n.vibrate_timings");
                            if (c10 != null) {
                            }
                            jArr = null;
                            if (jArr != null) {
                            }
                            c11 = rVar.c("gcm.n.light_settings");
                            if (c11 != null) {
                            }
                            iArr = null;
                            if (iArr != null) {
                            }
                            boolean a10222222 = rVar.a("gcm.n.default_sound");
                            boolean z12222222 = a10222222;
                            if (rVar.a("gcm.n.default_vibrate_timings")) {
                            }
                            r02 = z12222222;
                            if (rVar.a("gcm.n.default_light_settings")) {
                            }
                            notification.defaults = r02;
                            if ((r02 & 4) != 0) {
                            }
                            e16 = rVar.e("gcm.n.tag");
                            if (TextUtils.isEmpty(e16)) {
                            }
                            String str2222222 = e16;
                            if (oVar != null) {
                            }
                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                            }
                            ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str2222222, 0, mVar.a());
                            return true;
                        }
                        i13 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                        if (i13 != 0) {
                            try {
                                valueOf = Integer.valueOf(j0.a.getColor(context, i13));
                            } catch (Resources.NotFoundException unused8) {
                                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            }
                            if (valueOf != null) {
                            }
                            mVar.c(!rVar.a("gcm.n.sticky"));
                            mVar.f15025m = rVar.a("gcm.n.local_only");
                            e14 = rVar.e("gcm.n.ticker");
                            if (e14 != null) {
                            }
                            b9 = rVar.b("gcm.n.notification_priority");
                            if (b9 != null) {
                            }
                            b9 = null;
                            if (b9 != null) {
                            }
                            b10 = rVar.b("gcm.n.visibility");
                            if (b10 != null) {
                            }
                            b10 = null;
                            if (b10 != null) {
                            }
                            b11 = rVar.b("gcm.n.notification_count");
                            if (b11 != null) {
                            }
                            b11 = null;
                            if (b11 != null) {
                            }
                            e15 = rVar.e("gcm.n.event_time");
                            if (!TextUtils.isEmpty(e15)) {
                            }
                            valueOf2 = null;
                            if (valueOf2 != null) {
                            }
                            c10 = rVar.c("gcm.n.vibrate_timings");
                            if (c10 != null) {
                            }
                            jArr = null;
                            if (jArr != null) {
                            }
                            c11 = rVar.c("gcm.n.light_settings");
                            if (c11 != null) {
                            }
                            iArr = null;
                            if (iArr != null) {
                            }
                            boolean a102222222 = rVar.a("gcm.n.default_sound");
                            boolean z122222222 = a102222222;
                            if (rVar.a("gcm.n.default_vibrate_timings")) {
                            }
                            r02 = z122222222;
                            if (rVar.a("gcm.n.default_light_settings")) {
                            }
                            notification.defaults = r02;
                            if ((r02 & 4) != 0) {
                            }
                            e16 = rVar.e("gcm.n.tag");
                            if (TextUtils.isEmpty(e16)) {
                            }
                            String str22222222 = e16;
                            if (oVar != null) {
                            }
                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                            }
                            ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str22222222, 0, mVar.a());
                            return true;
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        mVar.c(!rVar.a("gcm.n.sticky"));
                        mVar.f15025m = rVar.a("gcm.n.local_only");
                        e14 = rVar.e("gcm.n.ticker");
                        if (e14 != null) {
                        }
                        b9 = rVar.b("gcm.n.notification_priority");
                        if (b9 != null) {
                        }
                        b9 = null;
                        if (b9 != null) {
                        }
                        b10 = rVar.b("gcm.n.visibility");
                        if (b10 != null) {
                        }
                        b10 = null;
                        if (b10 != null) {
                        }
                        b11 = rVar.b("gcm.n.notification_count");
                        if (b11 != null) {
                        }
                        b11 = null;
                        if (b11 != null) {
                        }
                        e15 = rVar.e("gcm.n.event_time");
                        if (!TextUtils.isEmpty(e15)) {
                        }
                        valueOf2 = null;
                        if (valueOf2 != null) {
                        }
                        c10 = rVar.c("gcm.n.vibrate_timings");
                        if (c10 != null) {
                        }
                        jArr = null;
                        if (jArr != null) {
                        }
                        c11 = rVar.c("gcm.n.light_settings");
                        if (c11 != null) {
                        }
                        iArr = null;
                        if (iArr != null) {
                        }
                        boolean a1022222222 = rVar.a("gcm.n.default_sound");
                        boolean z1222222222 = a1022222222;
                        if (rVar.a("gcm.n.default_vibrate_timings")) {
                        }
                        r02 = z1222222222;
                        if (rVar.a("gcm.n.default_light_settings")) {
                        }
                        notification.defaults = r02;
                        if ((r02 & 4) != 0) {
                        }
                        e16 = rVar.e("gcm.n.tag");
                        if (TextUtils.isEmpty(e16)) {
                        }
                        String str222222222 = e16;
                        if (oVar != null) {
                        }
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                        }
                        ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str222222222, 0, mVar.a());
                        return true;
                    }
                    i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i10 == 0) {
                        try {
                            i11 = packageManager.getApplicationInfo(packageName, 0).icon;
                        } catch (PackageManager.NameNotFoundException e22) {
                            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e22);
                        }
                        if (i11 == 0) {
                            i11 = R.drawable.sym_def_app_icon;
                        }
                        Notification notification2 = mVar.u;
                        notification2.icon = i11;
                        e11 = rVar.e("gcm.n.sound2");
                        if (TextUtils.isEmpty(e11)) {
                        }
                        if (TextUtils.isEmpty(e11)) {
                        }
                        if (defaultUri != null) {
                        }
                        e12 = rVar.e("gcm.n.click_action");
                        if (!TextUtils.isEmpty(e12)) {
                        }
                        if (launchIntentForPackage == null) {
                        }
                        mVar.f15020g = activity;
                        if (!rVar.a("google.c.a.e")) {
                        }
                        if (broadcast != null) {
                        }
                        e13 = rVar.e("gcm.n.color");
                        if (!TextUtils.isEmpty(e13)) {
                        }
                        i13 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                        if (i13 != 0) {
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        mVar.c(!rVar.a("gcm.n.sticky"));
                        mVar.f15025m = rVar.a("gcm.n.local_only");
                        e14 = rVar.e("gcm.n.ticker");
                        if (e14 != null) {
                        }
                        b9 = rVar.b("gcm.n.notification_priority");
                        if (b9 != null) {
                        }
                        b9 = null;
                        if (b9 != null) {
                        }
                        b10 = rVar.b("gcm.n.visibility");
                        if (b10 != null) {
                        }
                        b10 = null;
                        if (b10 != null) {
                        }
                        b11 = rVar.b("gcm.n.notification_count");
                        if (b11 != null) {
                        }
                        b11 = null;
                        if (b11 != null) {
                        }
                        e15 = rVar.e("gcm.n.event_time");
                        if (!TextUtils.isEmpty(e15)) {
                        }
                        valueOf2 = null;
                        if (valueOf2 != null) {
                        }
                        c10 = rVar.c("gcm.n.vibrate_timings");
                        if (c10 != null) {
                        }
                        jArr = null;
                        if (jArr != null) {
                        }
                        c11 = rVar.c("gcm.n.light_settings");
                        if (c11 != null) {
                        }
                        iArr = null;
                        if (iArr != null) {
                        }
                        boolean a10222222222 = rVar.a("gcm.n.default_sound");
                        boolean z12222222222 = a10222222222;
                        if (rVar.a("gcm.n.default_vibrate_timings")) {
                        }
                        r02 = z12222222222;
                        if (rVar.a("gcm.n.default_light_settings")) {
                        }
                        notification2.defaults = r02;
                        if ((r02 & 4) != 0) {
                        }
                        e16 = rVar.e("gcm.n.tag");
                        if (TextUtils.isEmpty(e16)) {
                        }
                        String str2222222222 = e16;
                        if (oVar != null) {
                        }
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                        }
                        ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str2222222222, 0, mVar.a());
                        return true;
                    }
                    i11 = i10;
                    if (i11 == 0) {
                    }
                    Notification notification22 = mVar.u;
                    notification22.icon = i11;
                    e11 = rVar.e("gcm.n.sound2");
                    if (TextUtils.isEmpty(e11)) {
                    }
                    if (TextUtils.isEmpty(e11)) {
                    }
                    if (defaultUri != null) {
                    }
                    e12 = rVar.e("gcm.n.click_action");
                    if (!TextUtils.isEmpty(e12)) {
                    }
                    if (launchIntentForPackage == null) {
                    }
                    mVar.f15020g = activity;
                    if (!rVar.a("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    e13 = rVar.e("gcm.n.color");
                    if (!TextUtils.isEmpty(e13)) {
                    }
                    i13 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i13 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    mVar.c(!rVar.a("gcm.n.sticky"));
                    mVar.f15025m = rVar.a("gcm.n.local_only");
                    e14 = rVar.e("gcm.n.ticker");
                    if (e14 != null) {
                    }
                    b9 = rVar.b("gcm.n.notification_priority");
                    if (b9 != null) {
                    }
                    b9 = null;
                    if (b9 != null) {
                    }
                    b10 = rVar.b("gcm.n.visibility");
                    if (b10 != null) {
                    }
                    b10 = null;
                    if (b10 != null) {
                    }
                    b11 = rVar.b("gcm.n.notification_count");
                    if (b11 != null) {
                    }
                    b11 = null;
                    if (b11 != null) {
                    }
                    e15 = rVar.e("gcm.n.event_time");
                    if (!TextUtils.isEmpty(e15)) {
                    }
                    valueOf2 = null;
                    if (valueOf2 != null) {
                    }
                    c10 = rVar.c("gcm.n.vibrate_timings");
                    if (c10 != null) {
                    }
                    jArr = null;
                    if (jArr != null) {
                    }
                    c11 = rVar.c("gcm.n.light_settings");
                    if (c11 != null) {
                    }
                    iArr = null;
                    if (iArr != null) {
                    }
                    boolean a102222222222 = rVar.a("gcm.n.default_sound");
                    boolean z122222222222 = a102222222222;
                    if (rVar.a("gcm.n.default_vibrate_timings")) {
                    }
                    r02 = z122222222222;
                    if (rVar.a("gcm.n.default_light_settings")) {
                    }
                    notification22.defaults = r02;
                    if ((r02 & 4) != 0) {
                    }
                    e16 = rVar.e("gcm.n.tag");
                    if (TextUtils.isEmpty(e16)) {
                    }
                    String str22222222222 = e16;
                    if (oVar != null) {
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                    }
                    ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str22222222222, 0, mVar.a());
                    return true;
                }
                e18 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                if (!TextUtils.isEmpty(e18)) {
                    if (notificationManager.getNotificationChannel(e18) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    String packageName2 = context.getPackageName();
                    Resources resources2 = context.getResources();
                    PackageManager packageManager2 = context.getPackageManager();
                    h0.m mVar2 = new h0.m(context, e18);
                    d5 = rVar.d(resources2, packageName2, "gcm.n.title");
                    if (!TextUtils.isEmpty(d5)) {
                    }
                    d10 = rVar.d(resources2, packageName2, "gcm.n.body");
                    if (!TextUtils.isEmpty(d10)) {
                    }
                    e10 = rVar.e("gcm.n.icon");
                    if (!TextUtils.isEmpty(e10)) {
                    }
                    i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i10 == 0) {
                    }
                    i11 = i10;
                    if (i11 == 0) {
                    }
                    Notification notification222 = mVar2.u;
                    notification222.icon = i11;
                    e11 = rVar.e("gcm.n.sound2");
                    if (TextUtils.isEmpty(e11)) {
                    }
                    if (TextUtils.isEmpty(e11)) {
                    }
                    if (defaultUri != null) {
                    }
                    e12 = rVar.e("gcm.n.click_action");
                    if (!TextUtils.isEmpty(e12)) {
                    }
                    if (launchIntentForPackage == null) {
                    }
                    mVar2.f15020g = activity;
                    if (!rVar.a("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    e13 = rVar.e("gcm.n.color");
                    if (!TextUtils.isEmpty(e13)) {
                    }
                    i13 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i13 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    mVar2.c(!rVar.a("gcm.n.sticky"));
                    mVar2.f15025m = rVar.a("gcm.n.local_only");
                    e14 = rVar.e("gcm.n.ticker");
                    if (e14 != null) {
                    }
                    b9 = rVar.b("gcm.n.notification_priority");
                    if (b9 != null) {
                    }
                    b9 = null;
                    if (b9 != null) {
                    }
                    b10 = rVar.b("gcm.n.visibility");
                    if (b10 != null) {
                    }
                    b10 = null;
                    if (b10 != null) {
                    }
                    b11 = rVar.b("gcm.n.notification_count");
                    if (b11 != null) {
                    }
                    b11 = null;
                    if (b11 != null) {
                    }
                    e15 = rVar.e("gcm.n.event_time");
                    if (!TextUtils.isEmpty(e15)) {
                    }
                    valueOf2 = null;
                    if (valueOf2 != null) {
                    }
                    c10 = rVar.c("gcm.n.vibrate_timings");
                    if (c10 != null) {
                    }
                    jArr = null;
                    if (jArr != null) {
                    }
                    c11 = rVar.c("gcm.n.light_settings");
                    if (c11 != null) {
                    }
                    iArr = null;
                    if (iArr != null) {
                    }
                    boolean a1022222222222 = rVar.a("gcm.n.default_sound");
                    boolean z1222222222222 = a1022222222222;
                    if (rVar.a("gcm.n.default_vibrate_timings")) {
                    }
                    r02 = z1222222222222;
                    if (rVar.a("gcm.n.default_light_settings")) {
                    }
                    notification222.defaults = r02;
                    if ((r02 & 4) != 0) {
                    }
                    e16 = rVar.e("gcm.n.tag");
                    if (TextUtils.isEmpty(e16)) {
                    }
                    String str222222222222 = e16;
                    if (oVar != null) {
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                    }
                    ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str222222222222, 0, mVar2.a());
                    return true;
                }
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                e18 = "fcm_fallback_notification_channel";
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                    if (identifier == 0) {
                        Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                        string = "Misc";
                    } else {
                        string = context.getString(identifier);
                    }
                    notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                }
                String packageName22 = context.getPackageName();
                Resources resources22 = context.getResources();
                PackageManager packageManager22 = context.getPackageManager();
                h0.m mVar22 = new h0.m(context, e18);
                d5 = rVar.d(resources22, packageName22, "gcm.n.title");
                if (!TextUtils.isEmpty(d5)) {
                }
                d10 = rVar.d(resources22, packageName22, "gcm.n.body");
                if (!TextUtils.isEmpty(d10)) {
                }
                e10 = rVar.e("gcm.n.icon");
                if (!TextUtils.isEmpty(e10)) {
                }
                i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                if (i10 == 0) {
                }
                i11 = i10;
                if (i11 == 0) {
                }
                Notification notification2222 = mVar22.u;
                notification2222.icon = i11;
                e11 = rVar.e("gcm.n.sound2");
                if (TextUtils.isEmpty(e11)) {
                }
                if (TextUtils.isEmpty(e11)) {
                }
                if (defaultUri != null) {
                }
                e12 = rVar.e("gcm.n.click_action");
                if (!TextUtils.isEmpty(e12)) {
                }
                if (launchIntentForPackage == null) {
                }
                mVar22.f15020g = activity;
                if (!rVar.a("google.c.a.e")) {
                }
                if (broadcast != null) {
                }
                e13 = rVar.e("gcm.n.color");
                if (!TextUtils.isEmpty(e13)) {
                }
                i13 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i13 != 0) {
                }
                valueOf = null;
                if (valueOf != null) {
                }
                mVar22.c(!rVar.a("gcm.n.sticky"));
                mVar22.f15025m = rVar.a("gcm.n.local_only");
                e14 = rVar.e("gcm.n.ticker");
                if (e14 != null) {
                }
                b9 = rVar.b("gcm.n.notification_priority");
                if (b9 != null) {
                }
                b9 = null;
                if (b9 != null) {
                }
                b10 = rVar.b("gcm.n.visibility");
                if (b10 != null) {
                }
                b10 = null;
                if (b10 != null) {
                }
                b11 = rVar.b("gcm.n.notification_count");
                if (b11 != null) {
                }
                b11 = null;
                if (b11 != null) {
                }
                e15 = rVar.e("gcm.n.event_time");
                if (!TextUtils.isEmpty(e15)) {
                }
                valueOf2 = null;
                if (valueOf2 != null) {
                }
                c10 = rVar.c("gcm.n.vibrate_timings");
                if (c10 != null) {
                }
                jArr = null;
                if (jArr != null) {
                }
                c11 = rVar.c("gcm.n.light_settings");
                if (c11 != null) {
                }
                iArr = null;
                if (iArr != null) {
                }
                boolean a10222222222222 = rVar.a("gcm.n.default_sound");
                boolean z12222222222222 = a10222222222222;
                if (rVar.a("gcm.n.default_vibrate_timings")) {
                }
                r02 = z12222222222222;
                if (rVar.a("gcm.n.default_light_settings")) {
                }
                notification2222.defaults = r02;
                if ((r02 & 4) != 0) {
                }
                e16 = rVar.e("gcm.n.tag");
                if (TextUtils.isEmpty(e16)) {
                }
                String str2222222222222 = e16;
                if (oVar != null) {
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                }
                ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str2222222222222, 0, mVar22.a());
                return true;
            }
            e18 = null;
            String packageName222 = context.getPackageName();
            Resources resources222 = context.getResources();
            PackageManager packageManager222 = context.getPackageManager();
            h0.m mVar222 = new h0.m(context, e18);
            d5 = rVar.d(resources222, packageName222, "gcm.n.title");
            if (!TextUtils.isEmpty(d5)) {
            }
            d10 = rVar.d(resources222, packageName222, "gcm.n.body");
            if (!TextUtils.isEmpty(d10)) {
            }
            e10 = rVar.e("gcm.n.icon");
            if (!TextUtils.isEmpty(e10)) {
            }
            i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (i10 == 0) {
            }
            i11 = i10;
            if (i11 == 0) {
            }
            Notification notification22222 = mVar222.u;
            notification22222.icon = i11;
            e11 = rVar.e("gcm.n.sound2");
            if (TextUtils.isEmpty(e11)) {
            }
            if (TextUtils.isEmpty(e11)) {
            }
            if (defaultUri != null) {
            }
            e12 = rVar.e("gcm.n.click_action");
            if (!TextUtils.isEmpty(e12)) {
            }
            if (launchIntentForPackage == null) {
            }
            mVar222.f15020g = activity;
            if (!rVar.a("google.c.a.e")) {
            }
            if (broadcast != null) {
            }
            e13 = rVar.e("gcm.n.color");
            if (!TextUtils.isEmpty(e13)) {
            }
            i13 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i13 != 0) {
            }
            valueOf = null;
            if (valueOf != null) {
            }
            mVar222.c(!rVar.a("gcm.n.sticky"));
            mVar222.f15025m = rVar.a("gcm.n.local_only");
            e14 = rVar.e("gcm.n.ticker");
            if (e14 != null) {
            }
            b9 = rVar.b("gcm.n.notification_priority");
            if (b9 != null) {
            }
            b9 = null;
            if (b9 != null) {
            }
            b10 = rVar.b("gcm.n.visibility");
            if (b10 != null) {
            }
            b10 = null;
            if (b10 != null) {
            }
            b11 = rVar.b("gcm.n.notification_count");
            if (b11 != null) {
            }
            b11 = null;
            if (b11 != null) {
            }
            e15 = rVar.e("gcm.n.event_time");
            if (!TextUtils.isEmpty(e15)) {
            }
            valueOf2 = null;
            if (valueOf2 != null) {
            }
            c10 = rVar.c("gcm.n.vibrate_timings");
            if (c10 != null) {
            }
            jArr = null;
            if (jArr != null) {
            }
            c11 = rVar.c("gcm.n.light_settings");
            if (c11 != null) {
            }
            iArr = null;
            if (iArr != null) {
            }
            boolean a102222222222222 = rVar.a("gcm.n.default_sound");
            boolean z122222222222222 = a102222222222222;
            if (rVar.a("gcm.n.default_vibrate_timings")) {
            }
            r02 = z122222222222222;
            if (rVar.a("gcm.n.default_light_settings")) {
            }
            notification22222.defaults = r02;
            if ((r02 & 4) != 0) {
            }
            e16 = rVar.e("gcm.n.tag");
            if (TextUtils.isEmpty(e16)) {
            }
            String str22222222222222 = e16;
            if (oVar != null) {
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
            }
            ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str22222222222222, 0, mVar222.a());
            return true;
        }
        oVar = null;
        if (oVar != null) {
        }
        context = this.f9993b;
        rVar = this.f9994c;
        AtomicInteger atomicInteger2 = e.f9984a;
        applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        if (applicationInfo != null) {
        }
        bundle = Bundle.EMPTY;
        Bundle bundle22 = bundle;
        String e182 = rVar.e("gcm.n.android_channel_id");
        if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion >= 26) {
        }
        e182 = null;
        String packageName2222 = context.getPackageName();
        Resources resources2222 = context.getResources();
        PackageManager packageManager2222 = context.getPackageManager();
        h0.m mVar2222 = new h0.m(context, e182);
        d5 = rVar.d(resources2222, packageName2222, "gcm.n.title");
        if (!TextUtils.isEmpty(d5)) {
        }
        d10 = rVar.d(resources2222, packageName2222, "gcm.n.body");
        if (!TextUtils.isEmpty(d10)) {
        }
        e10 = rVar.e("gcm.n.icon");
        if (!TextUtils.isEmpty(e10)) {
        }
        i10 = bundle22.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i10 == 0) {
        }
        i11 = i10;
        if (i11 == 0) {
        }
        Notification notification222222 = mVar2222.u;
        notification222222.icon = i11;
        e11 = rVar.e("gcm.n.sound2");
        if (TextUtils.isEmpty(e11)) {
        }
        if (TextUtils.isEmpty(e11)) {
        }
        if (defaultUri != null) {
        }
        e12 = rVar.e("gcm.n.click_action");
        if (!TextUtils.isEmpty(e12)) {
        }
        if (launchIntentForPackage == null) {
        }
        mVar2222.f15020g = activity;
        if (!rVar.a("google.c.a.e")) {
        }
        if (broadcast != null) {
        }
        e13 = rVar.e("gcm.n.color");
        if (!TextUtils.isEmpty(e13)) {
        }
        i13 = bundle22.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i13 != 0) {
        }
        valueOf = null;
        if (valueOf != null) {
        }
        mVar2222.c(!rVar.a("gcm.n.sticky"));
        mVar2222.f15025m = rVar.a("gcm.n.local_only");
        e14 = rVar.e("gcm.n.ticker");
        if (e14 != null) {
        }
        b9 = rVar.b("gcm.n.notification_priority");
        if (b9 != null) {
        }
        b9 = null;
        if (b9 != null) {
        }
        b10 = rVar.b("gcm.n.visibility");
        if (b10 != null) {
        }
        b10 = null;
        if (b10 != null) {
        }
        b11 = rVar.b("gcm.n.notification_count");
        if (b11 != null) {
        }
        b11 = null;
        if (b11 != null) {
        }
        e15 = rVar.e("gcm.n.event_time");
        if (!TextUtils.isEmpty(e15)) {
        }
        valueOf2 = null;
        if (valueOf2 != null) {
        }
        c10 = rVar.c("gcm.n.vibrate_timings");
        if (c10 != null) {
        }
        jArr = null;
        if (jArr != null) {
        }
        c11 = rVar.c("gcm.n.light_settings");
        if (c11 != null) {
        }
        iArr = null;
        if (iArr != null) {
        }
        boolean a1022222222222222 = rVar.a("gcm.n.default_sound");
        boolean z1222222222222222 = a1022222222222222;
        if (rVar.a("gcm.n.default_vibrate_timings")) {
        }
        r02 = z1222222222222222;
        if (rVar.a("gcm.n.default_light_settings")) {
        }
        notification222222.defaults = r02;
        if ((r02 & 4) != 0) {
        }
        e16 = rVar.e("gcm.n.tag");
        if (TextUtils.isEmpty(e16)) {
        }
        String str222222222222222 = e16;
        if (oVar != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) this.f9993b.getSystemService("notification")).notify(str222222222222222, 0, mVar2222.a());
        return true;
    }
}
