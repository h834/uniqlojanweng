package com.google.firebase.abt.component;

import a2.d;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import he.a;
import java.util.Arrays;
import java.util.List;
import re.a;
import re.b;
import re.k;
import re.r;
import zg.f;

@Keep
/* loaded from: classes2.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public static /* synthetic */ a a(r rVar) {
        return lambda$getComponents$0(rVar);
    }

    public static /* synthetic */ a lambda$getComponents$0(b bVar) {
        return new a((Context) bVar.a(Context.class), bVar.e(je.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<re.a<?>> getComponents() {
        a.C0409a a10 = re.a.a(he.a.class);
        a10.f29620a = LIBRARY_NAME;
        a10.a(k.b(Context.class));
        a10.a(k.a(je.a.class));
        a10.f29625f = new d(0);
        return Arrays.asList(a10.b(), f.a(LIBRARY_NAME, "21.1.1"));
    }
}
