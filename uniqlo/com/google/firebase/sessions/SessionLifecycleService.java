package com.google.firebase.sessions;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import fe.g;
import fh.d0;
import fh.u;
import fh.w;
import fh.z;
import hh.h;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.a;
import kotlin.time.b;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionLifecycleService.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SessionLifecycleService extends Service {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final HandlerThread f10182a = new HandlerThread("FirebaseSessions_HandlerThread");

    /* renamed from: b, reason: collision with root package name */
    public a f10183b;

    /* renamed from: c, reason: collision with root package name */
    public Messenger f10184c;

    /* compiled from: SessionLifecycleService.kt */
    /* loaded from: classes2.dex */
    public static final class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        public boolean f10185a;

        /* renamed from: b, reason: collision with root package name */
        public long f10186b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList<Messenger> f10187c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f10187c = new ArrayList<>();
        }

        public final void a(Messenger messenger) {
            if (this.f10185a) {
                Object b9 = g.a().b(d0.class);
                Intrinsics.checkNotNullExpressionValue(b9, "Firebase.app[SessionGenerator::class.java]");
                c(messenger, ((d0) b9).b().f13977a);
                return;
            }
            Object b10 = g.a().b(u.class);
            Intrinsics.checkNotNullExpressionValue(b10, "Firebase.app[SessionDatastore::class.java]");
            String a10 = ((u) b10).a();
            Log.d("SessionLifecycleService", "App has not yet foregrounded. Using previously stored session: " + a10);
            if (a10 != null) {
                c(messenger, a10);
            }
        }

        public final void b() {
            String a10;
            Object b9 = g.a().b(d0.class);
            Intrinsics.checkNotNullExpressionValue(b9, "Firebase.app[SessionGenerator::class.java]");
            d0 d0Var = (d0) b9;
            int i10 = d0Var.f13881d + 1;
            d0Var.f13881d = i10;
            if (i10 == 0) {
                a10 = d0Var.f13880c;
            } else {
                a10 = d0Var.a();
            }
            d0Var.f13882e = new w(a10, d0Var.f13880c, d0Var.f13881d, d0Var.f13878a.a());
            d0Var.b();
            StringBuilder sb2 = new StringBuilder("Generated new session ");
            Object b10 = g.a().b(d0.class);
            Intrinsics.checkNotNullExpressionValue(b10, "Firebase.app[SessionGenerator::class.java]");
            sb2.append(((d0) b10).b().f13977a);
            Log.d("SessionLifecycleService", sb2.toString());
            StringBuilder sb3 = new StringBuilder("Broadcasting new session: ");
            Object b11 = g.a().b(d0.class);
            Intrinsics.checkNotNullExpressionValue(b11, "Firebase.app[SessionGenerator::class.java]");
            sb3.append(((d0) b11).b());
            Log.d("SessionLifecycleService", sb3.toString());
            Object b12 = g.a().b(z.class);
            Intrinsics.checkNotNullExpressionValue(b12, "Firebase.app[SessionFirelogPublisher::class.java]");
            Object b13 = g.a().b(d0.class);
            Intrinsics.checkNotNullExpressionValue(b13, "Firebase.app[SessionGenerator::class.java]");
            ((z) b12).a(((d0) b13).b());
            Iterator it = new ArrayList(this.f10187c).iterator();
            while (it.hasNext()) {
                Messenger it2 = (Messenger) it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                a(it2);
            }
            Object b14 = g.a().b(u.class);
            Intrinsics.checkNotNullExpressionValue(b14, "Firebase.app[SessionDatastore::class.java]");
            Object b15 = g.a().b(d0.class);
            Intrinsics.checkNotNullExpressionValue(b15, "Firebase.app[SessionGenerator::class.java]");
            ((u) b14).b(((d0) b15).b().f13977a);
        }

        public final void c(Messenger messenger, String str) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("SessionUpdateExtra", str);
                Message obtain = Message.obtain(null, 3, 0, 0);
                obtain.setData(bundle);
                messenger.send(obtain);
            } catch (DeadObjectException unused) {
                Log.d("SessionLifecycleService", "Removing dead client from list: " + messenger);
                this.f10187c.remove(messenger);
            } catch (Exception e10) {
                Log.w("SessionLifecycleService", "Unable to push new session to " + messenger + '.', e10);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x0119, code lost:
        
            if (r5 != false) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x013b, code lost:
        
            if (r4 != false) goto L45;
         */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void handleMessage(@NotNull Message msg) {
            long a10;
            boolean z10;
            boolean z11;
            boolean z12;
            long h;
            boolean z13;
            boolean z14;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (this.f10186b > msg.getWhen()) {
                Log.d("SessionLifecycleService", "Ignoring old message from " + msg.getWhen() + " which is older than " + this.f10186b + '.');
                return;
            }
            int i10 = msg.what;
            boolean z15 = true;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 4) {
                        Log.w("SessionLifecycleService", "Received unexpected event from the SessionLifecycleClient: " + msg);
                        super.handleMessage(msg);
                        return;
                    }
                    ArrayList<Messenger> arrayList = this.f10187c;
                    arrayList.add(msg.replyTo);
                    Messenger messenger = msg.replyTo;
                    Intrinsics.checkNotNullExpressionValue(messenger, "msg.replyTo");
                    a(messenger);
                    Log.d("SessionLifecycleService", "Client " + msg.replyTo + " bound at " + msg.getWhen() + ". Clients: " + arrayList.size());
                    return;
                }
                Log.d("SessionLifecycleService", "Activity backgrounding at " + msg.getWhen());
                this.f10186b = msg.getWhen();
                return;
            }
            Log.d("SessionLifecycleService", "Activity foregrounding at " + msg.getWhen() + '.');
            if (!this.f10185a) {
                Log.d("SessionLifecycleService", "Cold start detected.");
                this.f10185a = true;
                b();
            } else {
                long when = msg.getWhen() - this.f10186b;
                h.f15818c.getClass();
                Object b9 = g.a().b(h.class);
                Intrinsics.checkNotNullExpressionValue(b9, "Firebase.app[SessionsSettings::class.java]");
                h hVar = (h) b9;
                kotlin.time.a c10 = hVar.f15820a.c();
                if (c10 != null) {
                    a.C0281a c0281a = kotlin.time.a.f21848b;
                    a10 = c10.f21851a;
                    if (a10 > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13 && (!kotlin.time.a.e(a10))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                kotlin.time.a c11 = hVar.f15821b.c();
                if (c11 != null) {
                    a.C0281a c0281a2 = kotlin.time.a.f21848b;
                    a10 = c11.f21851a;
                    if (a10 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && (!kotlin.time.a.e(a10))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                a.C0281a c0281a3 = kotlin.time.a.f21848b;
                a10 = b.a(30, vs.b.MINUTES);
                if ((((int) a10) & 1) == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12 && (!kotlin.time.a.e(a10))) {
                    h = a10 >> 1;
                } else {
                    h = kotlin.time.a.h(a10, vs.b.MILLISECONDS);
                }
                if (when <= h) {
                    z15 = false;
                }
                if (z15) {
                    Log.d("SessionLifecycleService", "Session too long in background. Creating new session.");
                    b();
                }
            }
            this.f10186b = msg.getWhen();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Messenger messenger;
        if (intent == null) {
            Log.d("SessionLifecycleService", "Service bound with null intent. Ignoring.");
            return null;
        }
        Log.d("SessionLifecycleService", "Service bound to new client on process " + intent.getAction());
        if (Build.VERSION.SDK_INT >= 33) {
            messenger = (Messenger) intent.getParcelableExtra("ClientCallbackMessenger", Messenger.class);
        } else {
            messenger = (Messenger) intent.getParcelableExtra("ClientCallbackMessenger");
        }
        if (messenger != null) {
            Message obtain = Message.obtain(null, 4, 0, 0);
            obtain.replyTo = messenger;
            a aVar = this.f10183b;
            if (aVar != null) {
                aVar.sendMessage(obtain);
            }
        }
        Messenger messenger2 = this.f10184c;
        if (messenger2 == null) {
            return null;
        }
        return messenger2.getBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = this.f10182a;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "handlerThread.looper");
        this.f10183b = new a(looper);
        this.f10184c = new Messenger(this.f10183b);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f10182a.quit();
    }
}
