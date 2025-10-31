package yb;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class e2 extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final Object f36911a;

    /* renamed from: b, reason: collision with root package name */
    public final BlockingQueue<b2<?>> f36912b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f36913c = false;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f36914d;

    public e2(a2 a2Var, String str, BlockingQueue<b2<?>> blockingQueue) {
        this.f36914d = a2Var;
        com.google.android.gms.common.internal.r.j(blockingQueue);
        this.f36911a = new Object();
        this.f36912b = blockingQueue;
        setName(str);
    }

    public final void a(InterruptedException interruptedException) {
        w0 zzj = this.f36914d.zzj();
        zzj.f37407r.b(a0.f.h(getName(), " was interrupted"), interruptedException);
    }

    public final void b() {
        synchronized (this.f36914d.f36764r) {
            if (!this.f36913c) {
                this.f36914d.f36765s.release();
                this.f36914d.f36764r.notifyAll();
                a2 a2Var = this.f36914d;
                if (this == a2Var.f36758d) {
                    a2Var.f36758d = null;
                } else if (this == a2Var.f36759e) {
                    a2Var.f36759e = null;
                } else {
                    a2Var.zzj().f37404i.a("Current scheduler thread is neither worker nor network");
                }
                this.f36913c = true;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i10;
        boolean z10 = false;
        while (!z10) {
            try {
                this.f36914d.f36765s.acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                a(e10);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                b2<?> poll = this.f36912b.poll();
                if (poll != null) {
                    if (poll.f36844b) {
                        i10 = threadPriority;
                    } else {
                        i10 = 10;
                    }
                    Process.setThreadPriority(i10);
                    poll.run();
                } else {
                    synchronized (this.f36911a) {
                        if (this.f36912b.peek() == null) {
                            this.f36914d.getClass();
                            try {
                                this.f36911a.wait(30000L);
                            } catch (InterruptedException e11) {
                                a(e11);
                            }
                        }
                    }
                    synchronized (this.f36914d.f36764r) {
                        if (this.f36912b.peek() == null) {
                            b();
                            return;
                        }
                    }
                }
            }
        } finally {
            b();
        }
    }
}
