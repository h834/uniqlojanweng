package vd;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class c0 extends a0 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f33349i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ a0 f33350p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ d f33351q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, a0 a0Var) {
        super(taskCompletionSource);
        this.f33351q = dVar;
        this.f33349i = taskCompletionSource2;
        this.f33350p = a0Var;
    }

    @Override // vd.a0
    public final void b() {
        synchronized (this.f33351q.f33358f) {
            d dVar = this.f33351q;
            TaskCompletionSource taskCompletionSource = this.f33349i;
            dVar.f33357e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new td.i(1, dVar, taskCompletionSource));
            if (this.f33351q.f33363l.getAndIncrement() > 0) {
                this.f33351q.f33354b.b("Already connected to the service.", new Object[0]);
            }
            d.b(this.f33351q, this.f33350p);
        }
    }
}
