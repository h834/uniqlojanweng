package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaskQueue.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TaskQueue {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final TaskRunner f26240a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f26241b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f26242c;

    /* renamed from: d, reason: collision with root package name */
    public Task f26243d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayList f26244e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26245f;

    /* compiled from: TaskQueue.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class AwaitIdleTask extends Task {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final CountDownLatch f26246e;

        public AwaitIdleTask() {
            super(Intrinsics.i(" awaitIdle", Util.f26168g), false);
            this.f26246e = new CountDownLatch(1);
        }

        @Override // okhttp3.internal.concurrent.Task
        public final long a() {
            this.f26246e.countDown();
            return -1L;
        }
    }

    public TaskQueue(@NotNull TaskRunner taskRunner, @NotNull String name) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f26240a = taskRunner;
        this.f26241b = name;
        this.f26244e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = Util.f26162a;
        synchronized (this.f26240a) {
            if (b()) {
                this.f26240a.e(this);
            }
            Unit unit = Unit.f21786a;
        }
    }

    public final boolean b() {
        Task task = this.f26243d;
        if (task != null && task.f26237b) {
            this.f26245f = true;
        }
        ArrayList arrayList = this.f26244e;
        int size = arrayList.size() - 1;
        boolean z10 = false;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                if (((Task) arrayList.get(size)).f26237b) {
                    Task task2 = (Task) arrayList.get(size);
                    TaskRunner.h.getClass();
                    if (TaskRunner.f26249j.isLoggable(Level.FINE)) {
                        TaskLoggerKt.a(task2, this, "canceled");
                    }
                    arrayList.remove(size);
                    z10 = true;
                }
                if (i10 < 0) {
                    break;
                }
                size = i10;
            }
        }
        return z10;
    }

    public final void c(@NotNull Task task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.f26240a) {
            if (this.f26242c) {
                if (task.f26237b) {
                    TaskRunner.h.getClass();
                    if (TaskRunner.f26249j.isLoggable(Level.FINE)) {
                        TaskLoggerKt.a(task, this, "schedule canceled (queue is shutdown)");
                    }
                    return;
                } else {
                    TaskRunner.h.getClass();
                    if (TaskRunner.f26249j.isLoggable(Level.FINE)) {
                        TaskLoggerKt.a(task, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
            }
            if (e(task, j10, false)) {
                this.f26240a.e(this);
            }
            Unit unit = Unit.f21786a;
        }
    }

    public final boolean e(@NotNull Task task, long j10, boolean z10) {
        boolean z11;
        String i10;
        boolean z12;
        Intrinsics.checkNotNullParameter(task, "task");
        task.getClass();
        Intrinsics.checkNotNullParameter(this, "queue");
        TaskQueue taskQueue = task.f26238c;
        if (taskQueue != this) {
            if (taskQueue == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                task.f26238c = this;
            } else {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
        }
        long c10 = this.f26240a.f26250a.c();
        long j11 = c10 + j10;
        ArrayList arrayList = this.f26244e;
        int indexOf = arrayList.indexOf(task);
        if (indexOf != -1) {
            if (task.f26239d <= j11) {
                TaskRunner.h.getClass();
                if (TaskRunner.f26249j.isLoggable(Level.FINE)) {
                    TaskLoggerKt.a(task, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(indexOf);
        }
        task.f26239d = j11;
        TaskRunner.h.getClass();
        if (TaskRunner.f26249j.isLoggable(Level.FINE)) {
            if (z10) {
                i10 = Intrinsics.i(TaskLoggerKt.b(j11 - c10), "run again after ");
            } else {
                i10 = Intrinsics.i(TaskLoggerKt.b(j11 - c10), "scheduled after ");
            }
            TaskLoggerKt.a(task, this, i10);
        }
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (true) {
            if (it.hasNext()) {
                if (((Task) it.next()).f26239d - c10 > j10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 == -1) {
            i11 = arrayList.size();
        }
        arrayList.add(i11, task);
        if (i11 == 0) {
            return true;
        }
        return false;
    }

    public final void f() {
        byte[] bArr = Util.f26162a;
        synchronized (this.f26240a) {
            this.f26242c = true;
            if (b()) {
                this.f26240a.e(this);
            }
            Unit unit = Unit.f21786a;
        }
    }

    @NotNull
    public final String toString() {
        return this.f26241b;
    }
}
