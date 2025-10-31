package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import re.a;

@Keep
/* loaded from: classes2.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(re.q qVar, re.r rVar) {
        return lambda$getComponents$0(qVar, rVar);
    }

    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(re.q qVar, re.b bVar) {
        return new FirebaseMessaging((fe.f) bVar.a(fe.f.class), (pf.a) bVar.a(pf.a.class), bVar.e(zg.g.class), bVar.e(of.e.class), (gg.c) bVar.a(gg.c.class), bVar.f(qVar), (nf.d) bVar.a(nf.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<re.a<?>> getComponents() {
        re.q qVar = new re.q(hf.b.class, ba.i.class);
        a.C0409a a10 = re.a.a(FirebaseMessaging.class);
        a10.f29620a = LIBRARY_NAME;
        a10.a(re.k.b(fe.f.class));
        a10.a(new re.k(0, 0, pf.a.class));
        a10.a(re.k.a(zg.g.class));
        a10.a(re.k.a(of.e.class));
        a10.a(re.k.b(gg.c.class));
        a10.a(new re.k((re.q<?>) qVar, 0, 1));
        a10.a(re.k.b(nf.d.class));
        a10.f29625f = new a1.g(qVar, 2);
        a10.c(1);
        return Arrays.asList(a10.b(), zg.f.a(LIBRARY_NAME, "24.0.3"));
    }
}
