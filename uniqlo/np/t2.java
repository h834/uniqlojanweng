package np;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: SerializeReentrantCallsDirectExecutor.java */
/* loaded from: classes2.dex */
public final class t2 implements Executor {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f25266c = Logger.getLogger(t2.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public boolean f25267a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque<Runnable> f25268b;

    public final void a() {
        while (true) {
            Runnable poll = this.f25268b.poll();
            if (poll != null) {
                try {
                    poll.run();
                } catch (Throwable th2) {
                    f25266c.log(Level.SEVERE, "Exception while executing runnable " + poll, th2);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r6.f25268b != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
    
        return;
     */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void execute(Runnable runnable) {
        aj.t.t(runnable, "'task' must not be null.");
        if (!this.f25267a) {
            this.f25267a = true;
            try {
                runnable.run();
            } catch (Throwable th2) {
                try {
                    f25266c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
                } finally {
                    if (this.f25268b != null) {
                        a();
                    }
                    this.f25267a = false;
                }
            }
        } else {
            if (this.f25268b == null) {
                this.f25268b = new ArrayDeque<>(4);
            }
            this.f25268b.add(runnable);
        }
    }
}
