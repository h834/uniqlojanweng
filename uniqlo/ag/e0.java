package ag;

import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import qf.a;
import qf.p;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e0 implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f870a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f871b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f872c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f873d;

    public /* synthetic */ e0(int i10, Object obj, Object obj2, Object obj3) {
        this.f870a = i10;
        this.f871b = obj;
        this.f872c = obj2;
        this.f873d = obj3;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i10 = this.f870a;
        Object obj2 = this.f873d;
        Object obj3 = this.f872c;
        Object obj4 = this.f871b;
        switch (i10) {
            case 0:
                g0 g0Var = (g0) obj4;
                g0Var.getClass();
                qf.i iVar = (qf.i) g0.f881i.get((p.a) obj2);
                a.b a10 = g0Var.a((eg.i) obj3, (String) obj);
                a10.s();
                qf.a.I((qf.a) a10.f10483b, iVar);
                ((a1.g) g0Var.f882a).d(a10.q().p());
                return;
            default:
                ch.b bVar = (ch.b) obj4;
                Task task = (Task) obj3;
                eh.f fVar = (eh.f) obj2;
                bVar.getClass();
                try {
                    bh.c cVar = (bh.c) task.getResult();
                    if (cVar != null) {
                        bVar.f7435c.execute(new s1.a(21, fVar, bVar.f7434b.a(cVar)));
                        return;
                    }
                    return;
                } catch (FirebaseRemoteConfigException e10) {
                    Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e10);
                    return;
                }
        }
    }
}
