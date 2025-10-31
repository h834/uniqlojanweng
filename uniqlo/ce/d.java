package ce;

import aj.t;
import androidx.datastore.preferences.protobuf.m;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import wd.h;
import yb.b0;
import yb.i3;
import yb.m5;
import yb.q3;

/* compiled from: Futures.java */
/* loaded from: classes2.dex */
public final class d extends m {

    /* compiled from: Futures.java */
    /* loaded from: classes2.dex */
    public static final class a<V> implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Future<V> f7375a;

        /* renamed from: b, reason: collision with root package name */
        public final q3 f7376b;

        public a(e eVar, q3 q3Var) {
            this.f7375a = eVar;
            this.f7376b = q3Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Throwable a10;
            Future<V> future = this.f7375a;
            boolean z10 = future instanceof de.a;
            q3 q3Var = this.f7376b;
            if (z10 && (a10 = ((de.a) future).a()) != null) {
                q3Var.h(a10);
                return;
            }
            try {
                d.a(future);
                ((i3) q3Var.f37226c).i();
                boolean v4 = ((i3) q3Var.f37226c).e().v(null, b0.M0);
                Object obj = q3Var.f37225b;
                if (v4) {
                    q3Var.k();
                    i3 i3Var = (i3) q3Var.f37226c;
                    i3Var.f37011r = false;
                    i3Var.f37012s = 1;
                    i3Var.zzj().f37410v.b("Successfully registered trigger URI", ((m5) obj).f37151a);
                    ((i3) q3Var.f37226c).M();
                    return;
                }
                i3 i3Var2 = (i3) q3Var.f37226c;
                i3Var2.f37011r = false;
                i3Var2.M();
                ((i3) q3Var.f37226c).zzj().f37410v.b("registerTriggerAsync ran. uri", ((m5) obj).f37151a);
            } catch (Error e10) {
                e = e10;
                q3Var.h(e);
            } catch (RuntimeException e11) {
                e = e11;
                q3Var.h(e);
            } catch (ExecutionException e12) {
                q3Var.h(e12.getCause());
            }
        }

        public final String toString() {
            h.a c10 = h.c(this);
            h.a.b bVar = new h.a.b();
            c10.f34179c.f34183c = bVar;
            c10.f34179c = bVar;
            bVar.f34182b = this.f7376b;
            return c10.toString();
        }
    }

    public static void a(Future future) {
        t.B(future, "Future was expected to be done: %s", future.isDone());
        boolean z10 = false;
        while (true) {
            try {
                future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }
}
