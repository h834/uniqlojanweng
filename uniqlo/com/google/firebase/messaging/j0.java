package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* compiled from: WakeLockHolder.java */
/* loaded from: classes2.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f10026a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f10027b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static cc.a f10028c;

    public static void a(@NonNull Intent intent) {
        synchronized (f10027b) {
            if (f10028c != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                f10028c.c();
            }
        }
    }

    public static ComponentName b(@NonNull Context context, @NonNull Intent intent) {
        synchronized (f10027b) {
            if (f10028c == null) {
                cc.a aVar = new cc.a(context, "wake:com.google.firebase.iid.WakeLockHolder");
                f10028c = aVar;
                synchronized (aVar.f7329a) {
                    aVar.f7335g = true;
                }
            }
            boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
            intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            if (!booleanExtra) {
                f10028c.a(f10026a);
            }
            return startService;
        }
    }
}
