package com.google.firebase.messaging;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;

/* compiled from: FcmLifecycleCallbacks.java */
/* loaded from: classes2.dex */
public final class l implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f10034a = new ArrayDeque(10);

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Intent intent) {
        Bundle bundle;
        boolean equals;
        Bundle extras;
        try {
            extras = intent.getExtras();
        } catch (RuntimeException e10) {
            Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e10);
        }
        if (extras != null) {
            String string = extras.getString("google.message_id");
            if (string == null) {
                string = extras.getString("message_id");
            }
            if (!TextUtils.isEmpty(string)) {
                ArrayDeque arrayDeque = this.f10034a;
                if (arrayDeque.contains(string)) {
                    return;
                } else {
                    arrayDeque.add(string);
                }
            }
            bundle = extras.getBundle("gcm.n.analytics_data");
            if (bundle != null) {
                equals = false;
            } else {
                equals = "1".equals(bundle.getString("google.c.a.e"));
            }
            if (!equals) {
                if (bundle != null) {
                    if ("1".equals(bundle.getString("google.c.a.tc"))) {
                        je.a aVar = (je.a) fe.f.d().b(je.a.class);
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                        }
                        if (aVar != null) {
                            String string2 = bundle.getString("google.c.a.c_id");
                            aVar.a(string2, "fcm");
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("source", "Firebase");
                            bundle2.putString("medium", "notification");
                            bundle2.putString("campaign", string2);
                            aVar.c("fcm", "_cmp", bundle2);
                        } else {
                            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                        }
                    } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                    }
                }
                p.c(bundle, "_no");
                return;
            }
            return;
        }
        bundle = null;
        if (bundle != null) {
        }
        if (!equals) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intent intent = activity.getIntent();
        if (intent == null) {
            return;
        }
        a(intent);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
