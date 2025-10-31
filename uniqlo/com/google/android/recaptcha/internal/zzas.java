package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import ws.n0;
import ws.r1;
import ws.t;
import ws.u;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzas {
    public static final n0 zza(Task task) {
        final u a10 = r1.a();
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception == null) {
                if (task.isCanceled()) {
                    a10.cancel((CancellationException) null);
                } else {
                    a10.K(task.getResult());
                }
            } else {
                a10.h0(exception);
            }
        } else {
            task.addOnCompleteListener(zzo.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzaq
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    t tVar = t.this;
                    Exception exception2 = task2.getException();
                    if (exception2 == null) {
                        if (task2.isCanceled()) {
                            tVar.cancel((CancellationException) null);
                            return;
                        } else {
                            tVar.i0(task2.getResult());
                            return;
                        }
                    }
                    tVar.h0(exception2);
                }
            });
        }
        return new zzar(a10);
    }
}
