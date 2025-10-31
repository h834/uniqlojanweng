package i2;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import d2.j;
import java.util.concurrent.atomic.AtomicBoolean;
import ma.a;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b0 implements j.a, a.InterfaceC0310a, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16772b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16773c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16774d;

    public /* synthetic */ b0(int i10, Object obj, Object obj2, Object obj3) {
        this.f16771a = i10;
        this.f16772b = obj;
        this.f16773c = obj2;
        this.f16774d = obj3;
    }

    @Override // ma.a.InterfaceC0310a
    public final Object execute() {
        ja.a aVar = (ja.a) this.f16772b;
        ea.s sVar = (ea.s) this.f16773c;
        aVar.f17876d.I(sVar, (ea.n) this.f16774d);
        aVar.f17873a.b(sVar, 1);
        return null;
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16771a) {
            case 0:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).getClass();
                return;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i10 = this.f16771a;
        boolean z10 = true;
        Object obj = this.f16774d;
        Object obj2 = this.f16773c;
        Object obj3 = this.f16772b;
        switch (i10) {
            case 3:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                if (task.isSuccessful()) {
                    taskCompletionSource.trySetResult(task.getResult());
                } else if (task.getException() != null) {
                    taskCompletionSource.trySetException(task.getException());
                } else if (atomicBoolean.getAndSet(true)) {
                    cancellationTokenSource.cancel();
                }
                return Tasks.forResult(null);
            default:
                ah.d dVar = (ah.d) obj3;
                Task task2 = (Task) obj2;
                Task task3 = (Task) obj;
                dVar.getClass();
                if (task2.isSuccessful() && task2.getResult() != null) {
                    bh.c cVar = (bh.c) task2.getResult();
                    if (task3.isSuccessful()) {
                        bh.c cVar2 = (bh.c) task3.getResult();
                        if (cVar2 != null && cVar.f6784c.equals(cVar2.f6784c)) {
                            z10 = false;
                        }
                        if (!z10) {
                            return Tasks.forResult(Boolean.FALSE);
                        }
                    }
                    return dVar.f993d.d(cVar).continueWith(dVar.f991b, new a1.g(dVar, 14));
                }
                return Tasks.forResult(Boolean.FALSE);
        }
    }
}
