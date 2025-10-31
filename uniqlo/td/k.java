package td;

import android.os.IInterface;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzu;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final class k extends h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f31659b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f31660c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, TaskCompletionSource taskCompletionSource, sd.f fVar) {
        super(taskCompletionSource);
        this.f31660c = qVar;
        this.f31659b = fVar;
    }

    @Override // td.h
    public final void a() {
        q qVar = this.f31660c;
        IInterface iInterface = qVar.f31679m;
        ArrayList arrayList = qVar.f31671d;
        h hVar = this.f31659b;
        g gVar = qVar.f31669b;
        if (iInterface == null && !qVar.f31674g) {
            gVar.a("Initiate binding to the service.", new Object[0]);
            arrayList.add(hVar);
            p pVar = new p(0, qVar);
            qVar.f31678l = pVar;
            qVar.f31674g = true;
            if (!qVar.f31668a.bindService(qVar.h, pVar, 1)) {
                gVar.a("Failed to bind to the service.", new Object[0]);
                qVar.f31674g = false;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    h hVar2 = (h) it.next();
                    zzu zzuVar = new zzu();
                    TaskCompletionSource taskCompletionSource = hVar2.f31654a;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(zzuVar);
                    }
                }
                arrayList.clear();
                return;
            }
            return;
        }
        if (qVar.f31674g) {
            gVar.a("Waiting to bind to the service.", new Object[0]);
            arrayList.add(hVar);
        } else {
            hVar.run();
        }
    }
}
