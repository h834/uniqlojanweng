package com.google.firebase.remoteconfig;

import a1.e;
import ah.h;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import gg.c;
import he.a;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import re.a;
import re.b;
import re.k;
import re.q;
import re.r;

@Keep
/* loaded from: classes2.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    public static /* synthetic */ h a(q qVar, r rVar) {
        return lambda$getComponents$0(qVar, rVar);
    }

    public static /* synthetic */ h lambda$getComponents$0(q qVar, b bVar) {
        return new h((Context) bVar.a(Context.class), (ScheduledExecutorService) bVar.c(qVar), (f) bVar.a(f.class), (c) bVar.a(c.class), ((a) bVar.a(a.class)).a("frc"), bVar.e(je.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<re.a<?>> getComponents() {
        q qVar = new q(me.b.class, ScheduledExecutorService.class);
        a.C0409a c0409a = new a.C0409a(h.class, new Class[]{dh.a.class});
        c0409a.f29620a = LIBRARY_NAME;
        c0409a.a(k.b(Context.class));
        c0409a.a(new k((q<?>) qVar, 1, 0));
        c0409a.a(k.b(f.class));
        c0409a.a(k.b(c.class));
        c0409a.a(k.b(he.a.class));
        c0409a.a(k.a(je.a.class));
        c0409a.f29625f = new e(qVar, 1);
        c0409a.c(2);
        return Arrays.asList(c0409a.b(), zg.f.a(LIBRARY_NAME, "22.0.1"));
    }
}
