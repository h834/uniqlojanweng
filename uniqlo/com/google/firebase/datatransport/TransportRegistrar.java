package com.google.firebase.datatransport;

import a2.d;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import ba.i;
import ca.a;
import com.google.firebase.components.ComponentRegistrar;
import ea.w;
import i2.f;
import i2.x;
import java.util.Arrays;
import java.util.List;
import re.a;
import re.b;
import re.k;
import re.q;

@Keep
/* loaded from: classes2.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ i lambda$getComponents$0(b bVar) {
        w.b((Context) bVar.a(Context.class));
        return w.a().c(a.f7308f);
    }

    public static /* synthetic */ i lambda$getComponents$1(b bVar) {
        w.b((Context) bVar.a(Context.class));
        return w.a().c(a.f7308f);
    }

    public static /* synthetic */ i lambda$getComponents$2(b bVar) {
        w.b((Context) bVar.a(Context.class));
        return w.a().c(a.f7307e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<re.a<?>> getComponents() {
        a.C0409a a10 = re.a.a(i.class);
        a10.f29620a = LIBRARY_NAME;
        a10.a(k.b(Context.class));
        a10.f29625f = new x(1);
        a.C0409a b9 = re.a.b(new q(hf.a.class, i.class));
        b9.a(k.b(Context.class));
        b9.f29625f = new f(1);
        a.C0409a b10 = re.a.b(new q(hf.b.class, i.class));
        b10.a(k.b(Context.class));
        b10.f29625f = new d(2);
        return Arrays.asList(a10.b(), b9.b(), b10.b(), zg.f.a(LIBRARY_NAME, "19.0.0"));
    }
}
