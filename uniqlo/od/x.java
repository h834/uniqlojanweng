package od;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.internal.zzy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: n, reason: collision with root package name */
    public static final HashMap f25804n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f25805a;

    /* renamed from: b, reason: collision with root package name */
    public final n f25806b;

    /* renamed from: g, reason: collision with root package name */
    public boolean f25811g;
    public final Intent h;

    /* renamed from: l, reason: collision with root package name */
    public w f25815l;

    /* renamed from: m, reason: collision with root package name */
    public IInterface f25816m;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f25808d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f25809e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f25810f = new Object();

    /* renamed from: j, reason: collision with root package name */
    public final q f25813j = new IBinder.DeathRecipient() { // from class: od.q
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            x xVar = x.this;
            xVar.f25806b.c("reportBinderDeath", new Object[0]);
            t tVar = (t) xVar.f25812i.get();
            if (tVar != null) {
                xVar.f25806b.c("calling onBinderDied", new Object[0]);
                tVar.zza();
            } else {
                xVar.f25806b.c("%s : Binder has died.", xVar.f25807c);
                Iterator it = xVar.f25808d.iterator();
                while (it.hasNext()) {
                    o oVar = (o) it.next();
                    RemoteException remoteException = new RemoteException(String.valueOf(xVar.f25807c).concat(" : Binder has died."));
                    TaskCompletionSource taskCompletionSource = oVar.f25791a;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(remoteException);
                    }
                }
                xVar.f25808d.clear();
            }
            synchronized (xVar.f25810f) {
                xVar.c();
            }
        }
    };

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f25814k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final String f25807c = "AppUpdateService";

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f25812i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [od.q] */
    public x(Context context, n nVar, Intent intent) {
        this.f25805a = context;
        this.f25806b = nVar;
        this.h = intent;
    }

    public static void b(x xVar, o oVar) {
        IInterface iInterface = xVar.f25816m;
        ArrayList arrayList = xVar.f25808d;
        n nVar = xVar.f25806b;
        if (iInterface == null && !xVar.f25811g) {
            nVar.c("Initiate binding to the service.", new Object[0]);
            arrayList.add(oVar);
            w wVar = new w(xVar);
            xVar.f25815l = wVar;
            xVar.f25811g = true;
            if (!xVar.f25805a.bindService(xVar.h, wVar, 1)) {
                nVar.c("Failed to bind to the service.", new Object[0]);
                xVar.f25811g = false;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    o oVar2 = (o) it.next();
                    zzy zzyVar = new zzy();
                    TaskCompletionSource taskCompletionSource = oVar2.f25791a;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(zzyVar);
                    }
                }
                arrayList.clear();
                return;
            }
            return;
        }
        if (xVar.f25811g) {
            nVar.c("Waiting to bind to the service.", new Object[0]);
            arrayList.add(oVar);
        } else {
            oVar.run();
        }
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f25804n;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.f25807c)) {
                HandlerThread handlerThread = new HandlerThread(this.f25807c, 10);
                handlerThread.start();
                hashMap.put(this.f25807c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.f25807c);
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.f25809e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f25807c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
