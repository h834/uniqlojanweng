package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: SyncTask.java */
/* loaded from: classes2.dex */
public final class d0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f9980a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f9981b;

    /* renamed from: c, reason: collision with root package name */
    public final FirebaseMessaging f9982c;

    /* compiled from: SyncTask.java */
    /* loaded from: classes2.dex */
    public static class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        public d0 f9983a;

        public a(d0 d0Var) {
            this.f9983a = d0Var;
        }

        public final void a() {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.f9983a.f9982c.f9933c.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            d0 d0Var = this.f9983a;
            if (d0Var == null || !d0Var.a()) {
                return;
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
            }
            d0 d0Var2 = this.f9983a;
            d0Var2.f9982c.getClass();
            FirebaseMessaging.b(d0Var2, 0L);
            this.f9983a.f9982c.f9933c.unregisterReceiver(this);
            this.f9983a = null;
        }
    }

    public d0(FirebaseMessaging firebaseMessaging, long j10) {
        new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new nb.b("firebase-iid-executor"));
        this.f9982c = firebaseMessaging;
        this.f9980a = j10;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.f9933c.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f9981b = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f9982c.f9933c.getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        boolean z10 = true;
        try {
            if (this.f9982c.a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Token successfully retrieved");
            }
            return true;
        } catch (IOException e10) {
            String message = e10.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                z10 = false;
            }
            if (z10) {
                Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
                return false;
            }
            if (e10.getMessage() == null) {
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            throw e10;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a10 = a0.a();
        FirebaseMessaging firebaseMessaging = this.f9982c;
        boolean c10 = a10.c(firebaseMessaging.f9933c);
        PowerManager.WakeLock wakeLock = this.f9981b;
        if (c10) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f9939j = true;
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f9939j = false;
                    if (!a0.a().c(firebaseMessaging.f9933c)) {
                        return;
                    }
                }
            }
            if (!firebaseMessaging.f9938i.c()) {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f9939j = false;
                }
                if (a0.a().c(firebaseMessaging.f9933c)) {
                    wakeLock.release();
                    return;
                }
                return;
            }
            if (a0.a().b(firebaseMessaging.f9933c) && !a()) {
                new a(this).a();
                if (a0.a().c(firebaseMessaging.f9933c)) {
                    wakeLock.release();
                    return;
                }
                return;
            }
            if (b()) {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f9939j = false;
                }
            } else {
                firebaseMessaging.g(this.f9980a);
            }
        } finally {
            if (a0.a().c(firebaseMessaging.f9933c)) {
                wakeLock.release();
            }
        }
    }
}
