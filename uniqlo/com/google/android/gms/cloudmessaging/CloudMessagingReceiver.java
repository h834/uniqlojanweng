package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.internal.cloudmessaging.zze;
import eb.a;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import nb.b;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public abstract class CloudMessagingReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static SoftReference f8479a;

    /* renamed from: b, reason: collision with root package name */
    public static SoftReference f8480b;

    public abstract int a(@NonNull Context context, @NonNull a aVar);

    public final int c(@NonNull Context context, @NonNull Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.remove("pending_intent");
        } else {
            extras = new Bundle();
        }
        if (Objects.equals(intent.getAction(), "com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
            b(extras);
            return -1;
        }
        Log.e("CloudMessagingReceiver", "Unknown notification action");
        return HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull final Context context, @NonNull final Intent intent) {
        ExecutorService executorService;
        ExecutorService executorService2;
        if (intent == null) {
            return;
        }
        final boolean isOrderedBroadcast = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult goAsync = goAsync();
        synchronized (CloudMessagingReceiver.class) {
            SoftReference softReference = f8479a;
            if (softReference != null) {
                executorService = (ExecutorService) softReference.get();
            } else {
                executorService = null;
            }
            if (executorService == null) {
                zze.zza();
                executorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new b("firebase-iid-executor")));
                f8479a = new SoftReference(executorService);
            }
            executorService2 = executorService;
        }
        executorService2.execute(new Runnable() { // from class: eb.m
            @Override // java.lang.Runnable
            public final void run() {
                Intent intent2;
                int i10;
                CloudMessagingReceiver cloudMessagingReceiver = CloudMessagingReceiver.this;
                Intent intent3 = intent;
                Context context2 = context;
                boolean z10 = isOrderedBroadcast;
                BroadcastReceiver.PendingResult pendingResult = goAsync;
                cloudMessagingReceiver.getClass();
                try {
                    Parcelable parcelableExtra = intent3.getParcelableExtra("wrapped_intent");
                    Executor executor = null;
                    if (parcelableExtra instanceof Intent) {
                        intent2 = (Intent) parcelableExtra;
                    } else {
                        intent2 = null;
                    }
                    if (intent2 != null) {
                        i10 = cloudMessagingReceiver.c(context2, intent2);
                    } else if (intent3.getExtras() == null) {
                        i10 = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
                    } else {
                        a aVar = new a(intent3);
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        synchronized (CloudMessagingReceiver.class) {
                            SoftReference softReference2 = CloudMessagingReceiver.f8480b;
                            if (softReference2 != null) {
                                executor = (Executor) softReference2.get();
                            }
                            if (executor == null) {
                                zze.zza();
                                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new nb.b("pscm-ack-executor"));
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                                executor = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                CloudMessagingReceiver.f8480b = new SoftReference(executor);
                            }
                        }
                        executor.execute(new l(context2, aVar, countDownLatch));
                        int a10 = cloudMessagingReceiver.a(context2, aVar);
                        try {
                            if (!countDownLatch.await(TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS)) {
                                Log.w("CloudMessagingReceiver", "Message ack timed out");
                            }
                        } catch (InterruptedException e10) {
                            Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e10.toString()));
                        }
                        i10 = a10;
                    }
                    if (z10 && pendingResult != null) {
                        pendingResult.setResultCode(i10);
                    }
                } finally {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                }
            }
        });
    }

    public void b(@NonNull Bundle bundle) {
    }
}
