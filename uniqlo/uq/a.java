package uq;

import aj.t;
import bq.p;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import java.util.concurrent.Callable;
import tq.e;

/* compiled from: RxJavaPlugins.java */
/* loaded from: classes2.dex */
public final class a {
    public static p a(Callable<p> callable) {
        try {
            p call = callable.call();
            t.Z(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th2) {
            throw e.c(th2);
        }
    }

    public static void b(Throwable th2) {
        boolean z10;
        if (th2 == null) {
            th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else {
            if ((th2 instanceof OnErrorNotImplementedException) || (th2 instanceof MissingBackpressureException) || (th2 instanceof IllegalStateException) || (th2 instanceof NullPointerException) || (th2 instanceof IllegalArgumentException) || (th2 instanceof CompositeException)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                th2 = new UndeliverableException(th2);
            }
        }
        th2.printStackTrace();
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
    }

    public static void c(Runnable runnable) {
        if (runnable != null) {
        } else {
            throw new NullPointerException("run is null");
        }
    }
}
