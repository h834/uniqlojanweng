package com.google.firebase.crashlytics;

import a1.g;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import ft.d;
import gh.a;
import gh.b;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import me.a;
import me.b;
import re.a;
import re.k;
import re.q;
import te.c;

/* loaded from: classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9881c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final q<ExecutorService> f9882a = new q<>(a.class, ExecutorService.class);

    /* renamed from: b, reason: collision with root package name */
    public final q<ExecutorService> f9883b = new q<>(b.class, ExecutorService.class);

    static {
        b.a subscriberName = b.a.CRASHLYTICS;
        gh.a aVar = gh.a.f14785a;
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        if (subscriberName != b.a.PERFORMANCE) {
            Map<b.a, a.C0198a> dependencies = gh.a.f14786b;
            if (dependencies.containsKey(subscriberName)) {
                Log.d("SessionsDependencies", "Dependency " + subscriberName + " already added.");
                return;
            }
            Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
            dependencies.put(subscriberName, new a.C0198a(new d(true)));
            Log.d("SessionsDependencies", "Dependency to " + subscriberName + " added.");
            return;
        }
        throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<re.a<?>> getComponents() {
        a.C0409a a10 = re.a.a(c.class);
        a10.f29620a = "fire-cls";
        a10.a(k.b(f.class));
        a10.a(k.b(gg.c.class));
        a10.a(k.c(this.f9882a));
        a10.a(k.c(this.f9883b));
        a10.a(new k(0, 2, ue.a.class));
        a10.a(new k(0, 2, je.a.class));
        a10.a(new k(0, 2, dh.a.class));
        a10.f29625f = new g(this, 0);
        a10.c(2);
        return Arrays.asList(a10.b(), zg.f.a("fire-cls", "19.2.1"));
    }
}
