package eb;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import yb.a2;
import yb.d2;
import yb.m0;
import yb.m4;
import yb.n1;
import yb.o1;
import yb.u5;
import yb.w0;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12727a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12728b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12729c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12730d;

    public /* synthetic */ l(int i10, Object obj, Object obj2, Object obj3) {
        this.f12727a = i10;
        this.f12728b = obj2;
        this.f12729c = obj3;
        this.f12730d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        Task b9;
        Integer num = null;
        switch (this.f12727a) {
            case 0:
                a aVar = (a) this.f12729c;
                if (TextUtils.isEmpty(aVar.X())) {
                    b9 = Tasks.forResult(null);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("google.message_id", aVar.X());
                    Intent intent = aVar.f12705a;
                    if (intent.hasExtra("google.product_id")) {
                        num = Integer.valueOf(intent.getIntExtra("google.product_id", 0));
                    }
                    if (num != null) {
                        bundle.putInt("google.product_id", num.intValue());
                    }
                    Context context = (Context) this.f12728b;
                    bundle.putBoolean("supports_message_handled", true);
                    x a10 = x.a(context);
                    synchronized (a10) {
                        i10 = a10.f12762d;
                        a10.f12762d = i10 + 1;
                    }
                    b9 = a10.b(new u(i10, 2, bundle));
                }
                final CountDownLatch countDownLatch = (CountDownLatch) this.f12730d;
                b9.addOnCompleteListener(new Executor() { // from class: eb.j
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        runnable.run();
                    }
                }, new OnCompleteListener() { // from class: eb.k
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        countDownLatch.countDown();
                    }
                });
                return;
            case 1:
                o1 o1Var = (o1) this.f12730d;
                n1 n1Var = o1Var.f37170b;
                String str = o1Var.f37169a;
                zzbz zzbzVar = (zzbz) this.f12728b;
                d2 d2Var = n1Var.f37157a;
                a2 a2Var = d2Var.f36895r;
                d2.d(a2Var);
                a2Var.i();
                w0 w0Var = d2Var.f36894q;
                if (zzbzVar != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("package_name", str);
                    try {
                        if (zzbzVar.zza(bundle2) == null) {
                            d2.d(w0Var);
                            w0Var.f37404i.a("Install Referrer Service returned a null response");
                        }
                    } catch (Exception e10) {
                        d2.d(w0Var);
                        w0Var.f37404i.b("Exception occurred while retrieving the Install Referrer", e10.getMessage());
                    }
                } else {
                    d2.d(w0Var);
                    w0Var.f37407r.a("Attempting to use Install Referrer Service while it is not initialized");
                }
                a2 a2Var2 = n1Var.f37157a.f36895r;
                d2.d(a2Var2);
                a2Var2.i();
                throw new IllegalStateException("Unexpected call on client side");
            default:
                synchronized (((AtomicReference) this.f12728b)) {
                    try {
                    } catch (RemoteException e11) {
                        ((m4) this.f12730d).zzj().f37404i.b("Failed to get app instance id", e11);
                    } finally {
                        ((AtomicReference) this.f12728b).notify();
                    }
                    if (!((m4) this.f12730d).g().w().q()) {
                        ((m4) this.f12730d).zzj().f37409t.a("Analytics storage consent denied; will not get app instance id");
                        ((m4) this.f12730d).l().P(null);
                        ((m4) this.f12730d).g().f36993q.b(null);
                        ((AtomicReference) this.f12728b).set(null);
                        return;
                    }
                    Object obj = this.f12730d;
                    m0 m0Var = ((m4) obj).f37145e;
                    if (m0Var == null) {
                        ((m4) obj).zzj().f37404i.a("Failed to get app instance id");
                        return;
                    }
                    com.google.android.gms.common.internal.r.j((u5) this.f12729c);
                    ((AtomicReference) this.f12728b).set(m0Var.h((u5) this.f12729c));
                    String str2 = (String) ((AtomicReference) this.f12728b).get();
                    if (str2 != null) {
                        ((m4) this.f12730d).l().P(str2);
                        ((m4) this.f12730d).g().f36993q.b(str2);
                    }
                    ((m4) this.f12730d).E();
                    return;
                }
        }
    }

    public /* synthetic */ l(Context context, a aVar, CountDownLatch countDownLatch) {
        this.f12727a = 0;
        this.f12728b = context;
        this.f12729c = aVar;
        this.f12730d = countDownLatch;
    }
}
