package gt;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.jetbrains.annotations.NotNull;
import ws.l;
import ws.m;
import yr.h;
import yr.i;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public final class b<TResult> implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object> f14989a;

    public b(m mVar) {
        this.f14989a = mVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NotNull Task<Object> task) {
        Exception exception = task.getException();
        l<Object> lVar = this.f14989a;
        if (exception == null) {
            if (task.isCanceled()) {
                lVar.cancel(null);
                return;
            } else {
                h.a aVar = h.f37737b;
                lVar.resumeWith(task.getResult());
                return;
            }
        }
        h.a aVar2 = h.f37737b;
        lVar.resumeWith(i.a(exception));
    }
}
