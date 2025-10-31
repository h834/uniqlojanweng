package kj;

import ah.e;
import com.google.android.gms.tasks.Tasks;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataModule_ProvideFirebaseRemoteConfigFactory.java */
/* loaded from: classes2.dex */
public final class z2 implements lp.b<ah.d> {

    /* compiled from: DataModule_ProvideFirebaseRemoteConfigFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final z2 f21409a = new z2();
    }

    @Override // wr.a
    public final Object get() {
        ah.d c10 = ((ah.h) fe.f.d().b(ah.h.class)).c("firebase");
        Intrinsics.checkNotNullExpressionValue(c10, "getInstance(...)");
        e.a aVar = new e.a();
        aVar.a(900L);
        ah.e eVar = new ah.e(aVar);
        c10.getClass();
        Tasks.call(c10.f991b, new g9.c(1, c10, eVar));
        return c10;
    }
}
