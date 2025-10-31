package com.google.firebase.perf;

import ah.h;
import androidx.annotation.Keep;
import com.fastretailing.data.product.entity.local.k;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import fe.i;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import lp.e;
import me.d;
import ng.b;
import ng.c;
import qg.a;
import re.a;
import re.q;
import u9.y0;

@Keep
/* loaded from: classes2.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    public static /* synthetic */ b lambda$getComponents$0(q qVar, re.b bVar) {
        return new b((f) bVar.a(f.class), (i) bVar.e(i.class).get(), (Executor) bVar.c(qVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c providesFirebasePerformance(re.b bVar) {
        bVar.a(b.class);
        a aVar = new a((f) bVar.a(f.class), (gg.c) bVar.a(gg.c.class), bVar.e(h.class), bVar.e(ba.i.class));
        return (c) lp.a.b(new e(new ng.e(new qg.c(aVar, 0), new y0(aVar, 12), new j9.a(aVar, 16), new qg.c(aVar, 1), new k(aVar, 17), new qg.b(aVar, 0), new qg.b(aVar, 1), 0))).get();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<re.a<?>> getComponents() {
        q qVar = new q(d.class, Executor.class);
        a.C0409a a10 = re.a.a(c.class);
        a10.f29620a = LIBRARY_NAME;
        a10.a(re.k.b(f.class));
        a10.a(new re.k(1, 1, h.class));
        a10.a(re.k.b(gg.c.class));
        a10.a(new re.k(1, 1, ba.i.class));
        a10.a(re.k.b(b.class));
        a10.f29625f = new a2.b(1);
        a.C0409a a11 = re.a.a(b.class);
        a11.f29620a = EARLY_LIBRARY_NAME;
        a11.a(re.k.b(f.class));
        a11.a(re.k.a(i.class));
        a11.a(new re.k((q<?>) qVar, 1, 0));
        a11.c(2);
        a11.f29625f = new a1.c(qVar, 1);
        return Arrays.asList(a10.b(), a11.b(), zg.f.a(LIBRARY_NAME, "21.0.2"));
    }
}
