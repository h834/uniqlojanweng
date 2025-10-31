package com.google.firebase.auth;

import ac.g;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import re.a;
import re.k;
import re.q;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
@Keep
/* loaded from: classes2.dex */
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public static /* synthetic */ FirebaseAuth lambda$getComponents$0(q qVar, q qVar2, q qVar3, q qVar4, q qVar5, re.b bVar) {
        f fVar = (f) bVar.a(f.class);
        fg.b e10 = bVar.e(oe.a.class);
        fg.b e11 = bVar.e(of.d.class);
        return new qe.e(fVar, e10, e11, (Executor) bVar.c(qVar2), (Executor) bVar.c(qVar3), (ScheduledExecutorService) bVar.c(qVar4), (Executor) bVar.c(qVar5));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    public List<re.a<?>> getComponents() {
        final q qVar = new q(me.a.class, Executor.class);
        final q qVar2 = new q(me.b.class, Executor.class);
        final q qVar3 = new q(me.c.class, Executor.class);
        final q qVar4 = new q(me.c.class, ScheduledExecutorService.class);
        final q qVar5 = new q(me.d.class, Executor.class);
        a.C0409a c0409a = new a.C0409a(FirebaseAuth.class, new Class[]{qe.b.class});
        c0409a.a(k.b(f.class));
        c0409a.a(new k(1, 1, of.d.class));
        c0409a.a(new k((q<?>) qVar, 1, 0));
        c0409a.a(new k((q<?>) qVar2, 1, 0));
        c0409a.a(new k((q<?>) qVar3, 1, 0));
        c0409a.a(new k((q<?>) qVar4, 1, 0));
        c0409a.a(new k((q<?>) qVar5, 1, 0));
        c0409a.a(k.a(oe.a.class));
        c0409a.f29625f = new re.d() { // from class: pe.b0
            @Override // re.d
            public final Object g(re.r rVar) {
                return FirebaseAuthRegistrar.lambda$getComponents$0(re.q.this, qVar2, qVar3, qVar4, qVar5, rVar);
            }
        };
        g gVar = new g();
        a.C0409a a10 = re.a.a(of.c.class);
        a10.f29624e = 1;
        a10.f29625f = new a1.b(gVar, 0);
        return Arrays.asList(c0409a.b(), a10.b(), zg.f.a("fire-auth", "23.1.0"));
    }
}
