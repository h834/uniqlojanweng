package i2;

import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import d2.j;
import java.util.Set;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements j.a, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16813a;

    public /* synthetic */ f(int i10) {
        this.f16813a = i10;
    }

    @Override // re.d
    public Object g(re.r rVar) {
        fh.z components$lambda$2;
        ba.i lambda$getComponents$1;
        switch (this.f16813a) {
            case 0:
                return ExecutorsRegistrar.f9879c.get();
            case 1:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(rVar);
                return lambda$getComponents$1;
            case 2:
                Set g4 = rVar.g(re.q.a(zg.d.class));
                zg.c cVar = zg.c.f38378b;
                if (cVar == null) {
                    synchronized (zg.c.class) {
                        cVar = zg.c.f38378b;
                        if (cVar == null) {
                            cVar = new zg.c();
                            zg.c.f38378b = cVar;
                        }
                    }
                }
                return new zg.b(g4, cVar);
            default:
                components$lambda$2 = FirebaseSessionsRegistrar.getComponents$lambda$2(rVar);
                return components$lambda$2;
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        b bVar = (b) obj;
        bVar.getClass();
        bVar.a(this.f16813a);
    }
}
