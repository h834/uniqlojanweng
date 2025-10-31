package com.google.firebase.inappmessaging;

import ag.a0;
import ag.h0;
import aj.t;
import android.app.Application;
import android.content.Context;
import androidx.annotation.Keep;
import ba.i;
import bg.e;
import bg.g;
import bg.h;
import bg.k;
import bg.n;
import bg.s;
import cg.j;
import cg.l;
import cg.m;
import cg.p;
import cg.r;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import me.a;
import me.b;
import me.c;
import nf.d;
import qf.o;
import re.a;
import re.q;
import yb.e0;

@Keep
/* loaded from: classes2.dex */
public class FirebaseInAppMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fiam";
    private q<Executor> backgroundExecutor = new q<>(a.class, Executor.class);
    private q<Executor> blockingExecutor = new q<>(b.class, Executor.class);
    private q<Executor> lightWeightExecutor = new q<>(c.class, Executor.class);
    private q<i> legacyTransportFactory = new q<>(hf.a.class, i.class);

    public o providesFirebaseInAppMessaging(re.b bVar) {
        f fVar = (f) bVar.a(f.class);
        gg.c cVar = (gg.c) bVar.a(gg.c.class);
        fg.a h = bVar.h(je.a.class);
        d dVar = (d) bVar.a(d.class);
        fVar.a();
        l lVar = new l((Application) fVar.f13782a);
        j jVar = new j(h, dVar);
        t tVar = new t();
        s sVar = new s(new o1.d(26), new rg.b(), lVar, new cg.o(), new r(new h0()), tVar, new rg.b(), new e0(24), new t(), jVar, new m((Executor) bVar.c(this.lightWeightExecutor), (Executor) bVar.c(this.backgroundExecutor), (Executor) bVar.c(this.blockingExecutor)));
        ag.a aVar = new ag.a(((he.a) bVar.a(he.a.class)).a("fiam"), (Executor) bVar.c(this.blockingExecutor));
        cg.c cVar2 = new cg.c(fVar, cVar, sVar.o());
        p pVar = new p(fVar);
        i iVar = (i) bVar.c(this.legacyTransportFactory);
        iVar.getClass();
        bg.c cVar3 = new bg.c(sVar);
        n nVar = new n(sVar);
        g gVar = new g(sVar);
        h hVar = new h(sVar);
        wr.a a10 = rf.a.a(new cg.d(cVar2, rf.a.a(new ag.q(rf.a.a(new cg.q(pVar, new k(sVar), new cg.f(pVar, 3))))), new e(sVar), new bg.p(sVar)));
        bg.b bVar2 = new bg.b(sVar);
        bg.r rVar = new bg.r(sVar);
        bg.l lVar2 = new bg.l(sVar);
        bg.q qVar = new bg.q(sVar);
        bg.d dVar2 = new bg.d(sVar);
        cg.h hVar2 = new cg.h(cVar2, 0);
        cg.i iVar2 = new cg.i(cVar2, hVar2, 0);
        cg.g gVar2 = new cg.g(cVar2, 0);
        cg.e eVar = new cg.e(cVar2, hVar2, new bg.j(sVar));
        rf.c a11 = rf.c.a(aVar);
        bg.f fVar2 = new bg.f(sVar);
        wr.a a12 = rf.a.a(new a0(cVar3, nVar, gVar, hVar, a10, bVar2, rVar, lVar2, qVar, dVar2, iVar2, gVar2, eVar, a11, fVar2));
        bg.o oVar = new bg.o(sVar);
        cg.f fVar3 = new cg.f(cVar2, 0);
        rf.c a13 = rf.c.a(iVar);
        bg.a aVar2 = new bg.a(sVar);
        bg.i iVar3 = new bg.i(sVar);
        return (o) rf.a.a(new qf.q(a12, oVar, eVar, gVar2, new ag.k(lVar2, hVar, rVar, qVar, gVar, dVar2, rf.a.a(new cg.s(fVar3, a13, aVar2, gVar2, hVar, iVar3, fVar2)), eVar), iVar3, new bg.m(sVar))).get();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<re.a<?>> getComponents() {
        a.C0409a a10 = re.a.a(o.class);
        a10.f29620a = LIBRARY_NAME;
        a10.a(re.k.b(Context.class));
        a10.a(re.k.b(gg.c.class));
        a10.a(re.k.b(f.class));
        a10.a(re.k.b(he.a.class));
        a10.a(new re.k(0, 2, je.a.class));
        a10.a(re.k.c(this.legacyTransportFactory));
        a10.a(re.k.b(d.class));
        a10.a(re.k.c(this.backgroundExecutor));
        a10.a(re.k.c(this.blockingExecutor));
        a10.a(re.k.c(this.lightWeightExecutor));
        a10.f29625f = new a1.g(this, 1);
        a10.c(2);
        return Arrays.asList(a10.b(), zg.f.a(LIBRARY_NAME, "21.0.1"));
    }
}
