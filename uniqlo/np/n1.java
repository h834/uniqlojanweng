package np;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: LogExceptionRunnable.java */
/* loaded from: classes2.dex */
public final class n1 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f25027b = Logger.getLogger(n1.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f25028a;

    public n1(Runnable runnable) {
        this.f25028a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f25028a;
        try {
            runnable.run();
        } catch (Throwable th2) {
            f25027b.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
            Object obj = wd.v.f34209a;
            if (!(th2 instanceof RuntimeException)) {
                if (!(th2 instanceof Error)) {
                    throw new AssertionError(th2);
                }
                throw ((Error) th2);
            }
            throw ((RuntimeException) th2);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f25028a + ")";
    }
}
