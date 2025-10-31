package se;

import com.google.android.gms.common.internal.r;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* compiled from: SequentialExecutor.java */
/* loaded from: classes2.dex */
public final class m implements Executor {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f30749f = Logger.getLogger(m.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final Executor f30750a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f30751b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public c f30752c = c.IDLE;

    /* renamed from: d, reason: collision with root package name */
    public long f30753d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final b f30754e = new b();

    /* compiled from: SequentialExecutor.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f30755a;

        public a(Runnable runnable) {
            this.f30755a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f30755a.run();
        }

        public final String toString() {
            return this.f30755a.toString();
        }
    }

    /* compiled from: SequentialExecutor.java */
    /* loaded from: classes2.dex */
    public final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public Runnable f30756a;

        public b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x004a, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
        
            r9.f30756a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
        
            r9.f30756a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
        
            se.m.f30749f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r9.f30756a, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0044, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a() {
            boolean z10 = false;
            boolean z11 = false;
            while (true) {
                try {
                    synchronized (m.this.f30751b) {
                        if (!z10) {
                            m mVar = m.this;
                            c cVar = mVar.f30752c;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                mVar.f30753d++;
                                mVar.f30752c = cVar2;
                                z10 = true;
                            }
                        }
                        Runnable runnable = (Runnable) m.this.f30751b.poll();
                        this.f30756a = runnable;
                        if (runnable == null) {
                            m.this.f30752c = c.IDLE;
                        }
                    }
                    if (z11) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                    this.f30756a = null;
                } finally {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                a();
            } catch (Error e10) {
                synchronized (m.this.f30751b) {
                    m.this.f30752c = c.IDLE;
                    throw e10;
                }
            }
        }

        public final String toString() {
            Runnable runnable = this.f30756a;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + m.this.f30752c + "}";
        }
    }

    /* compiled from: SequentialExecutor.java */
    /* loaded from: classes2.dex */
    public enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public m(Executor executor) {
        r.j(executor);
        this.f30750a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c cVar;
        r.j(runnable);
        synchronized (this.f30751b) {
            c cVar2 = this.f30752c;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f30753d;
                a aVar = new a(runnable);
                this.f30751b.add(aVar);
                c cVar3 = c.QUEUING;
                this.f30752c = cVar3;
                boolean z10 = true;
                try {
                    this.f30750a.execute(this.f30754e);
                    if (this.f30752c == cVar3) {
                        z10 = false;
                    }
                    if (z10) {
                        return;
                    }
                    synchronized (this.f30751b) {
                        if (this.f30753d == j10 && this.f30752c == cVar3) {
                            this.f30752c = cVar;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f30751b) {
                        c cVar4 = this.f30752c;
                        if ((cVar4 != c.IDLE && cVar4 != c.QUEUING) || !this.f30751b.removeLastOccurrence(aVar)) {
                            z10 = false;
                        }
                        if (!(e10 instanceof RejectedExecutionException) || z10) {
                            throw e10;
                        }
                    }
                    return;
                }
            }
            this.f30751b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f30750a + "}";
    }
}
