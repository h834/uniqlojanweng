package np;

import java.util.Collection;
import java.util.concurrent.Future;
import np.n2;

/* compiled from: RetriableStream.java */
/* loaded from: classes2.dex */
public final class o2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Collection f25107a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n2.a0 f25108b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Future f25109c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Future f25110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n2 f25111e;

    public o2(n2 n2Var, Collection collection, n2.a0 a0Var, Future future, Future future2) {
        this.f25111e = n2Var;
        this.f25107a = collection;
        this.f25108b = a0Var;
        this.f25109c = future;
        this.f25110d = future2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (n2.a0 a0Var : this.f25107a) {
            if (a0Var != this.f25108b) {
                a0Var.f25046a.q(n2.K);
            }
        }
        Future future = this.f25109c;
        if (future != null) {
            future.cancel(false);
        }
        Future future2 = this.f25110d;
        if (future2 != null) {
            future2.cancel(false);
        }
        this.f25111e.t();
    }
}
