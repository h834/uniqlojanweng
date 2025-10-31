package fb;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.fragment.app.h0;
import com.google.android.gms.common.api.internal.p1;
import com.google.android.gms.internal.base.zad;
import com.google.android.gms.internal.base.zae;
import com.google.errorprone.annotations.RestrictedInheritance;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {zad.class, zae.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
/* loaded from: classes.dex */
public final class e extends f {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f13683c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final e f13684d = new e();

    public static AlertDialog e(@NonNull Context context, int i10, com.google.android.gms.common.internal.d0 d0Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        AlertDialog.Builder builder = null;
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        if ("Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(context, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(com.google.android.gms.common.internal.a0.b(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = context.getResources();
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    string = resources.getString(R.string.ok);
                } else {
                    string = resources.getString(com.uniqlo.sg.catalogue.R.string.common_google_play_services_enable_button);
                }
            } else {
                string = resources.getString(com.uniqlo.sg.catalogue.R.string.common_google_play_services_update_button);
            }
        } else {
            string = resources.getString(com.uniqlo.sg.catalogue.R.string.common_google_play_services_install_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, d0Var);
        }
        String c10 = com.google.android.gms.common.internal.a0.c(context, i10);
        if (c10 != null) {
            builder.setTitle(c10);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10)), new IllegalArgumentException());
        return builder.create();
    }

    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.v) {
                h0 supportFragmentManager = ((androidx.fragment.app.v) activity).getSupportFragmentManager();
                j jVar = new j();
                if (alertDialog != null) {
                    alertDialog.setOnCancelListener(null);
                    alertDialog.setOnDismissListener(null);
                    jVar.f13699v0 = alertDialog;
                    if (onCancelListener != null) {
                        jVar.f13700w0 = onCancelListener;
                    }
                    jVar.z0(supportFragmentManager, str);
                    return;
                }
                throw new NullPointerException("Cannot display null dialog");
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        c cVar = new c();
        if (alertDialog != null) {
            alertDialog.setOnCancelListener(null);
            alertDialog.setOnDismissListener(null);
            cVar.f13676a = alertDialog;
            if (onCancelListener != null) {
                cVar.f13677b = onCancelListener;
            }
            cVar.show(fragmentManager, str);
            return;
        }
        throw new NullPointerException("Cannot display null dialog");
    }

    @Override // fb.f
    public final Intent a(int i10, Context context, String str) {
        return super.a(i10, context, str);
    }

    @Override // fb.f
    @ResultIgnorabilityUnspecified
    public final int b(@NonNull Context context) {
        return super.b(context);
    }

    @Override // fb.f
    public final int c(@NonNull Context context, int i10) {
        return super.c(context, i10);
    }

    @ResultIgnorabilityUnspecified
    public final void d(@NonNull Activity activity, int i10, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e10 = e(activity, i10, new com.google.android.gms.common.internal.b0(activity, super.a(i10, activity, "d")), onCancelListener);
        if (e10 == null) {
            return;
        }
        f(activity, e10, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i10, PendingIntent pendingIntent) {
        String c10;
        String d5;
        int i11;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null), new IllegalArgumentException());
        if (i10 == 18) {
            new k(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        if (i10 == 6) {
            c10 = com.google.android.gms.common.internal.a0.e(context, "common_google_play_services_resolution_required_title");
        } else {
            c10 = com.google.android.gms.common.internal.a0.c(context, i10);
        }
        if (c10 == null) {
            c10 = context.getResources().getString(com.uniqlo.sg.catalogue.R.string.common_google_play_services_notification_ticker);
        }
        if (i10 != 6 && i10 != 19) {
            d5 = com.google.android.gms.common.internal.a0.b(context, i10);
        } else {
            d5 = com.google.android.gms.common.internal.a0.d(context, "common_google_play_services_resolution_required_text", com.google.android.gms.common.internal.a0.a(context));
        }
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        com.google.android.gms.common.internal.r.j(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        h0.m mVar = new h0.m(context, null);
        mVar.f15025m = true;
        mVar.c(true);
        mVar.f15018e = h0.m.b(c10);
        h0.l lVar = new h0.l();
        lVar.f15013b = h0.m.b(d5);
        mVar.e(lVar);
        PackageManager packageManager = context.getPackageManager();
        if (mb.d.f23147a == null) {
            mb.d.f23147a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (mb.d.f23147a.booleanValue()) {
            mVar.u.icon = context.getApplicationInfo().icon;
            mVar.f15022j = 2;
            if (mb.d.a(context)) {
                mVar.f15015b.add(new h0.i(resources.getString(com.uniqlo.sg.catalogue.R.string.common_open_on_phone), pendingIntent));
            } else {
                mVar.f15020g = pendingIntent;
            }
        } else {
            mVar.u.icon = R.drawable.stat_sys_warning;
            mVar.u.tickerText = h0.m.b(resources.getString(com.uniqlo.sg.catalogue.R.string.common_google_play_services_notification_ticker));
            mVar.u.when = System.currentTimeMillis();
            mVar.f15020g = pendingIntent;
            mVar.f15019f = h0.m.b(d5);
        }
        synchronized (f13683c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.uniqlo.sg.catalogue.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        mVar.f15031s = "com.google.android.gms.availability";
        Notification a10 = mVar.a();
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            i11 = 39789;
        } else {
            h.f13692a.set(false);
            i11 = 10436;
        }
        notificationManager.notify(i11, a10);
    }

    @ResultIgnorabilityUnspecified
    public final void h(@NonNull Activity activity, @NonNull com.google.android.gms.common.api.internal.i iVar, int i10, p1 p1Var) {
        AlertDialog e10 = e(activity, i10, new com.google.android.gms.common.internal.c0(super.a(i10, activity, "d"), iVar), p1Var);
        if (e10 == null) {
            return;
        }
        f(activity, e10, "GooglePlayServicesErrorDialog", p1Var);
    }
}
