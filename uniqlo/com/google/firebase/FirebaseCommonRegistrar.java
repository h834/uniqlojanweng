package com.google.firebase;

import a2.j;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import i2.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import of.b;
import of.c;
import of.e;
import re.a;
import re.k;
import re.q;
import zg.d;
import zg.g;

/* loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<a<?>> getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        a.C0409a a10 = a.a(g.class);
        a10.a(new k(2, 0, d.class));
        a10.f29625f = new f(2);
        arrayList.add(a10.b());
        q qVar = new q(me.a.class, Executor.class);
        a.C0409a c0409a = new a.C0409a(b.class, new Class[]{of.d.class, e.class});
        c0409a.a(k.b(Context.class));
        c0409a.a(k.b(fe.f.class));
        c0409a.a(new k(2, 0, c.class));
        c0409a.a(new k(1, 1, g.class));
        c0409a.a(new k((q<?>) qVar, 1, 0));
        c0409a.f29625f = new a1.b(qVar, 1);
        arrayList.add(c0409a.b());
        arrayList.add(zg.f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(zg.f.a("fire-core", "21.0.0"));
        arrayList.add(zg.f.a("device-name", a(Build.PRODUCT)));
        arrayList.add(zg.f.a("device-model", a(Build.DEVICE)));
        arrayList.add(zg.f.a("device-brand", a(Build.BRAND)));
        arrayList.add(zg.f.b("android-target-sdk", new a2.c(14)));
        arrayList.add(zg.f.b("android-min-sdk", new a2.d(12)));
        arrayList.add(zg.f.b("android-platform", new j(15)));
        arrayList.add(zg.f.b("android-installer", new a2.k(11)));
        try {
            str = yr.c.f37731f.toString();
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(zg.f.a("kotlin", str));
        }
        return arrayList;
    }
}
