package com.google.firebase.installations;

import ac.g;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import gg.c;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import of.d;
import re.a;
import re.b;
import re.k;
import re.q;
import se.m;

@Keep
/* loaded from: classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static c lambda$getComponents$0(b bVar) {
        return new a((f) bVar.a(f.class), bVar.e(d.class), (ExecutorService) bVar.c(new q(me.a.class, ExecutorService.class)), new m((Executor) bVar.c(new q(me.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<re.a<?>> getComponents() {
        a.C0409a a10 = re.a.a(c.class);
        a10.f29620a = LIBRARY_NAME;
        a10.a(k.b(f.class));
        a10.a(k.a(d.class));
        a10.a(new k((q<?>) new q(me.a.class, ExecutorService.class), 1, 0));
        a10.a(new k((q<?>) new q(me.b.class, Executor.class), 1, 0));
        a10.f29625f = new a2.d(3);
        g gVar = new g();
        a.C0409a a11 = re.a.a(of.c.class);
        a11.f29624e = 1;
        a11.f29625f = new a1.b(gVar, 0);
        return Arrays.asList(a10.b(), a11.b(), zg.f.a(LIBRARY_NAME, "18.0.0"));
    }
}
