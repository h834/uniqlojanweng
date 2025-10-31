package vd;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public abstract class a0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f33344a;

    public a0() {
        this.f33344a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f33344a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void b();

    public final TaskCompletionSource c() {
        return this.f33344a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e10) {
            a(e10);
        }
    }

    public a0(TaskCompletionSource taskCompletionSource) {
        this.f33344a = taskCompletionSource;
    }
}
