package com.google.firebase.inappmessaging.display;

import android.app.Application;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import java.util.Arrays;
import java.util.List;
import qf.o;
import re.a;
import re.b;
import re.k;
import sf.a;
import sf.e;
import uf.e;
import uf.g;
import xf.c;
import xf.d;
import xf.h;

@Keep
/* loaded from: classes2.dex */
public class FirebaseInAppMessagingDisplayRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fiamd";

    public a buildFirebaseInAppMessagingUI(b bVar) {
        f fVar = (f) bVar.a(f.class);
        o oVar = (o) bVar.a(o.class);
        fVar.a();
        Application application = (Application) fVar.f13782a;
        wf.f fVar2 = new wf.f(new xf.a(application), new d());
        c cVar = new c(oVar);
        ci.b bVar2 = new ci.b(28);
        wr.a a10 = tf.a.a(new uf.b(cVar, 1));
        wf.c cVar2 = new wf.c(fVar2);
        wf.d dVar = new wf.d(fVar2);
        a aVar = (a) tf.a.a(new e(a10, cVar2, tf.a.a(new g(tf.a.a(new h(bVar2, dVar, 2)), 0)), new wf.a(fVar2), dVar, new wf.b(fVar2), tf.a.a(e.a.f32511a))).get();
        application.registerActivityLifecycleCallbacks(aVar);
        return aVar;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<re.a<?>> getComponents() {
        a.C0409a a10 = re.a.a(sf.a.class);
        a10.f29620a = LIBRARY_NAME;
        a10.a(k.b(f.class));
        a10.a(k.b(o.class));
        a10.f29625f = new a1.e(this, 0);
        a10.c(2);
        return Arrays.asList(a10.b(), zg.f.a(LIBRARY_NAME, "21.0.1"));
    }
}
