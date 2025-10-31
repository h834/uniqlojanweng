package od;

import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class r extends o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25795b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f25796c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, Object obj2, int i10) {
        super(taskCompletionSource);
        this.f25795b = i10;
        this.f25798e = obj;
        this.f25796c = taskCompletionSource2;
        this.f25797d = obj2;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [android.os.IInterface, od.h] */
    @Override // od.o
    public final void a() {
        switch (this.f25795b) {
            case 0:
                synchronized (((x) this.f25798e).f25810f) {
                    final x xVar = (x) this.f25798e;
                    final TaskCompletionSource taskCompletionSource = this.f25796c;
                    xVar.f25809e.add(taskCompletionSource);
                    taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: od.p
                        @Override // com.google.android.gms.tasks.OnCompleteListener
                        public final void onComplete(Task task) {
                            x xVar2 = x.this;
                            TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                            synchronized (xVar2.f25810f) {
                                xVar2.f25809e.remove(taskCompletionSource2);
                            }
                        }
                    });
                    if (((x) this.f25798e).f25814k.getAndIncrement() > 0) {
                        ((x) this.f25798e).f25806b.c("Already connected to the service.", new Object[0]);
                    }
                    x.b((x) this.f25798e, (o) this.f25797d);
                }
                return;
            default:
                TaskCompletionSource taskCompletionSource2 = this.f25796c;
                Object obj = this.f25798e;
                try {
                    ((nd.m) obj).f24397a.f25816m.U(((nd.m) obj).f24398b, nd.m.b(), new nd.k((nd.m) obj, taskCompletionSource2));
                    return;
                } catch (RemoteException e10) {
                    nd.m.f24395e.b(e10, "completeUpdate(%s)", (String) this.f25797d);
                    taskCompletionSource2.trySetException(new RuntimeException(e10));
                    return;
                }
        }
    }
}
