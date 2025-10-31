package vd;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.af;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: o, reason: collision with root package name */
    public static final HashMap f33352o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f33353a;

    /* renamed from: b, reason: collision with root package name */
    public final z f33354b;

    /* renamed from: c, reason: collision with root package name */
    public final String f33355c;

    /* renamed from: g, reason: collision with root package name */
    public boolean f33359g;
    public final Intent h;

    /* renamed from: i, reason: collision with root package name */
    public final f0 f33360i;

    /* renamed from: m, reason: collision with root package name */
    public td.p f33364m;

    /* renamed from: n, reason: collision with root package name */
    public IInterface f33365n;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f33356d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f33357e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f33358f = new Object();

    /* renamed from: k, reason: collision with root package name */
    public final b0 f33362k = new IBinder.DeathRecipient() { // from class: vd.b0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            d dVar = d.this;
            dVar.f33354b.b("reportBinderDeath", new Object[0]);
            e0 e0Var = (e0) dVar.f33361j.get();
            if (e0Var != null) {
                dVar.f33354b.b("calling onBinderDied", new Object[0]);
                e0Var.a();
            } else {
                dVar.f33354b.b("%s : Binder has died.", dVar.f33355c);
                Iterator it = dVar.f33356d.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).a(new RemoteException(String.valueOf(dVar.f33355c).concat(" : Binder has died.")));
                }
                dVar.f33356d.clear();
            }
            synchronized (dVar.f33358f) {
                dVar.e();
            }
        }
    };

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f33363l = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    public final WeakReference f33361j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [vd.b0] */
    public d(Context context, z zVar, String str, Intent intent, f0 f0Var) {
        this.f33353a = context;
        this.f33354b = zVar;
        this.f33355c = str;
        this.h = intent;
        this.f33360i = f0Var;
    }

    public static /* bridge */ /* synthetic */ void b(d dVar, a0 a0Var) {
        IInterface iInterface = dVar.f33365n;
        ArrayList arrayList = dVar.f33356d;
        z zVar = dVar.f33354b;
        if (iInterface == null && !dVar.f33359g) {
            zVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(a0Var);
            td.p pVar = new td.p(1, dVar);
            dVar.f33364m = pVar;
            dVar.f33359g = true;
            if (!dVar.f33353a.bindService(dVar.h, pVar, 1)) {
                zVar.b("Failed to bind to the service.", new Object[0]);
                dVar.f33359g = false;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).a(new af());
                }
                arrayList.clear();
                return;
            }
            return;
        }
        if (dVar.f33359g) {
            zVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(a0Var);
        } else {
            a0Var.run();
        }
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f33352o;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.f33355c)) {
                HandlerThread handlerThread = new HandlerThread(this.f33355c, 10);
                handlerThread.start();
                hashMap.put(this.f33355c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.f33355c);
        }
        return handler;
    }

    public final void c(a0 a0Var, TaskCompletionSource taskCompletionSource) {
        a().post(new c0(this, a0Var.c(), taskCompletionSource, a0Var));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f33358f) {
            this.f33357e.remove(taskCompletionSource);
        }
        a().post(new d0(this));
    }

    public final void e() {
        HashSet hashSet = this.f33357e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f33355c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
