package td;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: n, reason: collision with root package name */
    public static final HashMap f31667n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f31668a;

    /* renamed from: b, reason: collision with root package name */
    public final g f31669b;

    /* renamed from: g, reason: collision with root package name */
    public boolean f31674g;
    public final Intent h;

    /* renamed from: l, reason: collision with root package name */
    public p f31678l;

    /* renamed from: m, reason: collision with root package name */
    public IInterface f31679m;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f31671d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f31672e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f31673f = new Object();

    /* renamed from: j, reason: collision with root package name */
    public final j f31676j = new IBinder.DeathRecipient() { // from class: td.j
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            q qVar = q.this;
            qVar.f31669b.a("reportBinderDeath", new Object[0]);
            m mVar = (m) qVar.f31675i.get();
            g gVar = qVar.f31669b;
            if (mVar != null) {
                gVar.a("calling onBinderDied", new Object[0]);
                mVar.zza();
            } else {
                String str = qVar.f31670c;
                gVar.a("%s : Binder has died.", str);
                ArrayList arrayList = qVar.f31671d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    RemoteException remoteException = new RemoteException(String.valueOf(str).concat(" : Binder has died."));
                    TaskCompletionSource taskCompletionSource = hVar.f31654a;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(remoteException);
                    }
                }
                arrayList.clear();
            }
            qVar.b();
        }
    };

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f31677k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final String f31670c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f31675i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [td.j] */
    public q(Context context, g gVar, Intent intent) {
        this.f31668a = context;
        this.f31669b = gVar;
        this.h = intent;
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f31667n;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.f31670c)) {
                HandlerThread handlerThread = new HandlerThread(this.f31670c, 10);
                handlerThread.start();
                hashMap.put(this.f31670c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.f31670c);
        }
        return handler;
    }

    public final void b() {
        synchronized (this.f31673f) {
            Iterator it = this.f31672e.iterator();
            while (it.hasNext()) {
                ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f31670c).concat(" : Binder has died.")));
            }
            this.f31672e.clear();
        }
    }
}
