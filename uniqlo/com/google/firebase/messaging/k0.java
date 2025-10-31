package com.google.firebase.messaging;

import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.messaging.m0;

/* compiled from: WithinAppServiceBinder.java */
/* loaded from: classes2.dex */
public final class k0 extends Binder {

    /* renamed from: a, reason: collision with root package name */
    public final a f10033a;

    /* compiled from: WithinAppServiceBinder.java */
    /* loaded from: classes2.dex */
    public interface a {
    }

    public k0(EnhancedIntentService.a aVar) {
        this.f10033a = aVar;
    }

    public final void a(m0.a aVar) {
        Task processIntent;
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            processIntent = EnhancedIntentService.this.processIntent(aVar.f10043a);
            processIntent.addOnCompleteListener(new k4.c(2), new a1.d(aVar, 0));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
