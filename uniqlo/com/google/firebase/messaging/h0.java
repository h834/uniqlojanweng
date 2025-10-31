package com.google.firebase.messaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: TopicsSubscriber.java */
/* loaded from: classes2.dex */
public final class h0 {

    /* renamed from: i, reason: collision with root package name */
    public static final long f10002i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f10003j = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Context f10004a;

    /* renamed from: b, reason: collision with root package name */
    public final q f10005b;

    /* renamed from: c, reason: collision with root package name */
    public final n f10006c;

    /* renamed from: d, reason: collision with root package name */
    public final FirebaseMessaging f10007d;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f10009f;
    public final f0 h;

    /* renamed from: e, reason: collision with root package name */
    public final w.b f10008e = new w.b();

    /* renamed from: g, reason: collision with root package name */
    public boolean f10010g = false;

    public h0(FirebaseMessaging firebaseMessaging, q qVar, f0 f0Var, n nVar, Context context, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f10007d = firebaseMessaging;
        this.f10005b = qVar;
        this.h = f0Var;
        this.f10006c = nVar;
        this.f10004a = context;
        this.f10009f = scheduledExecutorService;
    }

    public static <T> void a(Task<T> task) {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            e = e10;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e11);
            }
            throw ((IOException) cause);
        } catch (TimeoutException e12) {
            e = e12;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public static boolean d() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            return false;
        }
        return true;
    }

    public final void b(String str) {
        String a10 = this.f10007d.a();
        n nVar = this.f10006c;
        nVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        a(nVar.a(nVar.c(a10, "/topics/" + str, bundle)));
    }

    public final void c(String str) {
        String a10 = this.f10007d.a();
        n nVar = this.f10006c;
        nVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        a(nVar.a(nVar.c(a10, "/topics/" + str, bundle)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x000e, code lost:
    
        if (d() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0010, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0018, code lost:
    
        return true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0087 A[Catch: IOException -> 0x00a3, TryCatch #1 {IOException -> 0x00a3, blocks: (B:8:0x0023, B:17:0x004f, B:19:0x0055, B:66:0x006b, B:68:0x0074, B:69:0x0087, B:71:0x0090, B:72:0x0032, B:75:0x003c), top: B:7:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        String str;
        int hashCode;
        char c10;
        while (true) {
            synchronized (this) {
                e0 a10 = this.h.a();
                boolean z10 = true;
                if (a10 == null) {
                    break;
                }
                try {
                    str = a10.f9987b;
                    hashCode = str.hashCode();
                } catch (IOException e10) {
                    if (!"SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e10.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e10.getMessage())) {
                        if (e10.getMessage() == null) {
                            Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                        } else {
                            throw e10;
                        }
                    } else {
                        Log.e("FirebaseMessaging", "Topic operation failed: " + e10.getMessage() + ". Will retry Topic operation.");
                    }
                    z10 = false;
                }
                if (hashCode != 83) {
                    if (hashCode == 85 && str.equals("U")) {
                        c10 = 1;
                        String str2 = a10.f9986a;
                        if (c10 == 0) {
                            if (c10 != 1) {
                                if (d()) {
                                    Log.d("FirebaseMessaging", "Unknown topic operation" + a10 + ".");
                                }
                            } else {
                                c(str2);
                                if (d()) {
                                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                                }
                            }
                        } else {
                            b(str2);
                            if (d()) {
                                Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                            }
                        }
                        if (z10) {
                            return false;
                        }
                        f0 f0Var = this.h;
                        synchronized (f0Var) {
                            b0 b0Var = f0Var.f9991a;
                            String str3 = a10.f9988c;
                            synchronized (b0Var.f9969d) {
                                if (b0Var.f9969d.remove(str3)) {
                                    b0Var.f9970e.execute(new androidx.activity.l(b0Var, 18));
                                }
                            }
                        }
                        synchronized (this.f10008e) {
                            String str4 = a10.f9988c;
                            if (this.f10008e.containsKey(str4)) {
                                ArrayDeque arrayDeque = (ArrayDeque) this.f10008e.getOrDefault(str4, null);
                                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                                if (taskCompletionSource != null) {
                                    taskCompletionSource.setResult(null);
                                }
                                if (arrayDeque.isEmpty()) {
                                    this.f10008e.remove(str4);
                                }
                            }
                        }
                    }
                    c10 = 65535;
                    String str22 = a10.f9986a;
                    if (c10 == 0) {
                    }
                    if (z10) {
                    }
                } else {
                    if (str.equals("S")) {
                        c10 = 0;
                        String str222 = a10.f9986a;
                        if (c10 == 0) {
                        }
                        if (z10) {
                        }
                    }
                    c10 = 65535;
                    String str2222 = a10.f9986a;
                    if (c10 == 0) {
                    }
                    if (z10) {
                    }
                }
            }
        }
    }

    public final void f(long j10) {
        this.f10009f.schedule(new i0(this, this.f10004a, this.f10005b, Math.min(Math.max(30L, 2 * j10), f10002i)), j10, TimeUnit.SECONDS);
        synchronized (this) {
            this.f10010g = true;
        }
    }
}
