package vq;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import nr.e;
import vq.b;
import wq.o;

/* compiled from: AndroidSchedulers.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final o f33631a;

    /* compiled from: AndroidSchedulers.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final c f33632a = new c(new Handler(Looper.getMainLooper()));
    }

    static {
        try {
            o oVar = (o) new Callable() { // from class: vq.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return b.a.f33632a;
                }
            }.call();
            if (oVar != null) {
                f33631a = oVar;
                return;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw e.c(th2);
        }
    }

    public static o a() {
        o oVar = f33631a;
        if (oVar != null) {
            return oVar;
        }
        throw new NullPointerException("scheduler == null");
    }
}
