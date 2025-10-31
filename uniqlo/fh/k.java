package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventGDTLogger.kt */
/* loaded from: classes2.dex */
public final class k implements l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final fg.b<ba.i> f13925a;

    public k(@NotNull fg.b<ba.i> transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.f13925a = transportFactoryProvider;
    }

    @Override // fh.l
    public final void a(@NotNull x sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        ea.u a10 = this.f13925a.get().a("FIREBASE_APPQUALITY_SESSION", new ba.c("json"), new a1.b(this, 13));
        ba.a aVar = new ba.a(sessionEvent, ba.e.DEFAULT, null);
        a10.getClass();
        a10.a(aVar, new a2.d(11));
    }
}
