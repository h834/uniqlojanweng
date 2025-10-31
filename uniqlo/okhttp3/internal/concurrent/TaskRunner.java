package okhttp3.internal.concurrent;

import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kt.a;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaskRunner.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TaskRunner {

    @NotNull
    public static final Companion h = new Companion(0);

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final TaskRunner f26248i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Logger f26249j;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Backend f26250a;

    /* renamed from: b, reason: collision with root package name */
    public int f26251b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f26252c;

    /* renamed from: d, reason: collision with root package name */
    public long f26253d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayList f26254e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f26255f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final TaskRunner$runnable$1 f26256g;

    /* compiled from: TaskRunner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public interface Backend {
        void a(@NotNull TaskRunner taskRunner);

        void b(@NotNull TaskRunner taskRunner, long j10);

        long c();

        void execute(@NotNull Runnable runnable);
    }

    /* compiled from: TaskRunner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: TaskRunner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class RealBackend implements Backend {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final ThreadPoolExecutor f26257a;

        public RealBackend(@NotNull a threadFactory) {
            Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
            this.f26257a = new ThreadPoolExecutor(0, a.e.API_PRIORITY_OTHER, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public final void a(@NotNull TaskRunner taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public final void b(@NotNull TaskRunner taskRunner, long j10) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                taskRunner.wait(j11, (int) j12);
            }
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public final long c() {
            return System.nanoTime();
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public final void execute(@NotNull Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f26257a.execute(runnable);
        }
    }

    static {
        String name = Intrinsics.i(" TaskRunner", Util.f26168g);
        Intrinsics.checkNotNullParameter(name, "name");
        f26248i = new TaskRunner(new RealBackend(new kt.a(name, true)));
        Logger logger = Logger.getLogger(TaskRunner.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(TaskRunner::class.java.name)");
        f26249j = logger;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [okhttp3.internal.concurrent.TaskRunner$runnable$1] */
    public TaskRunner(@NotNull RealBackend backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.f26250a = backend;
        this.f26251b = 10000;
        this.f26254e = new ArrayList();
        this.f26255f = new ArrayList();
        this.f26256g = new Runnable() { // from class: okhttp3.internal.concurrent.TaskRunner$runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                Task c10;
                long j10;
                while (true) {
                    TaskRunner taskRunner = TaskRunner.this;
                    synchronized (taskRunner) {
                        c10 = taskRunner.c();
                    }
                    if (c10 == null) {
                        return;
                    }
                    TaskQueue taskQueue = c10.f26238c;
                    Intrinsics.c(taskQueue);
                    TaskRunner taskRunner2 = TaskRunner.this;
                    TaskRunner.h.getClass();
                    boolean isLoggable = TaskRunner.f26249j.isLoggable(Level.FINE);
                    if (isLoggable) {
                        j10 = taskQueue.f26240a.f26250a.c();
                        TaskLoggerKt.a(c10, taskQueue, "starting");
                    } else {
                        j10 = -1;
                    }
                    try {
                        try {
                            TaskRunner.a(taskRunner2, c10);
                            Unit unit = Unit.f21786a;
                            if (isLoggable) {
                                TaskLoggerKt.a(c10, taskQueue, Intrinsics.i(TaskLoggerKt.b(taskQueue.f26240a.f26250a.c() - j10), "finished run in "));
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        if (isLoggable) {
                            TaskLoggerKt.a(c10, taskQueue, Intrinsics.i(TaskLoggerKt.b(taskQueue.f26240a.f26250a.c() - j10), "failed a run in "));
                        }
                        throw th2;
                    }
                }
            }
        };
    }

    public static final void a(TaskRunner taskRunner, Task task) {
        taskRunner.getClass();
        byte[] bArr = Util.f26162a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(task.f26236a);
        try {
            long a10 = task.a();
            synchronized (taskRunner) {
                taskRunner.b(task, a10);
                Unit unit = Unit.f21786a;
            }
            currentThread.setName(name);
        } catch (Throwable th2) {
            synchronized (taskRunner) {
                taskRunner.b(task, -1L);
                Unit unit2 = Unit.f21786a;
                currentThread.setName(name);
                throw th2;
            }
        }
    }

    public final void b(Task task, long j10) {
        boolean z10;
        byte[] bArr = Util.f26162a;
        TaskQueue taskQueue = task.f26238c;
        Intrinsics.c(taskQueue);
        if (taskQueue.f26243d == task) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            boolean z11 = taskQueue.f26245f;
            taskQueue.f26245f = false;
            taskQueue.f26243d = null;
            this.f26254e.remove(taskQueue);
            if (j10 != -1 && !z11 && !taskQueue.f26242c) {
                taskQueue.e(task, j10, true);
            }
            if (!taskQueue.f26244e.isEmpty()) {
                this.f26255f.add(taskQueue);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final Task c() {
        long j10;
        boolean z10;
        byte[] bArr = Util.f26162a;
        while (true) {
            ArrayList arrayList = this.f26255f;
            if (arrayList.isEmpty()) {
                return null;
            }
            Backend backend = this.f26250a;
            long c10 = backend.c();
            Iterator it = arrayList.iterator();
            long j11 = Long.MAX_VALUE;
            Task task = null;
            while (true) {
                if (it.hasNext()) {
                    Task task2 = (Task) ((TaskQueue) it.next()).f26244e.get(0);
                    j10 = c10;
                    long max = Math.max(0L, task2.f26239d - c10);
                    if (max > 0) {
                        j11 = Math.min(max, j11);
                    } else {
                        if (task != null) {
                            z10 = true;
                            break;
                        }
                        task = task2;
                    }
                    c10 = j10;
                } else {
                    j10 = c10;
                    z10 = false;
                    break;
                }
            }
            if (task != null) {
                byte[] bArr2 = Util.f26162a;
                task.f26239d = -1L;
                TaskQueue taskQueue = task.f26238c;
                Intrinsics.c(taskQueue);
                taskQueue.f26244e.remove(task);
                arrayList.remove(taskQueue);
                taskQueue.f26243d = task;
                this.f26254e.add(taskQueue);
                if (z10 || (!this.f26252c && (!arrayList.isEmpty()))) {
                    backend.execute(this.f26256g);
                }
                return task;
            }
            if (this.f26252c) {
                if (j11 < this.f26253d - j10) {
                    backend.a(this);
                    return null;
                }
                return null;
            }
            this.f26252c = true;
            this.f26253d = j10 + j11;
            try {
                try {
                    backend.b(this, j11);
                } catch (InterruptedException unused) {
                    d();
                }
            } finally {
                this.f26252c = false;
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.f26254e;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                ((TaskQueue) arrayList.get(size)).b();
                if (i10 < 0) {
                    break;
                } else {
                    size = i10;
                }
            }
        }
        ArrayList arrayList2 = this.f26255f;
        int size2 = arrayList2.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            TaskQueue taskQueue = (TaskQueue) arrayList2.get(size2);
            taskQueue.b();
            if (taskQueue.f26244e.isEmpty()) {
                arrayList2.remove(size2);
            }
            if (i11 >= 0) {
                size2 = i11;
            } else {
                return;
            }
        }
    }

    public final void e(@NotNull TaskQueue taskQueue) {
        Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        byte[] bArr = Util.f26162a;
        if (taskQueue.f26243d == null) {
            boolean z10 = !taskQueue.f26244e.isEmpty();
            ArrayList arrayList = this.f26255f;
            if (z10) {
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            } else {
                arrayList.remove(taskQueue);
            }
        }
        boolean z11 = this.f26252c;
        Backend backend = this.f26250a;
        if (z11) {
            backend.a(this);
        } else {
            backend.execute(this.f26256g);
        }
    }

    @NotNull
    public final TaskQueue f() {
        int i10;
        synchronized (this) {
            i10 = this.f26251b;
            this.f26251b = i10 + 1;
        }
        return new TaskQueue(this, Intrinsics.i(Integer.valueOf(i10), "Q"));
    }
}
