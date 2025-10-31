package bh;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: ConfigRealtimeHandler.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f6800a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.firebase.remoteconfig.internal.d f6801b;

    /* renamed from: c, reason: collision with root package name */
    public final gg.c f6802c;

    public f(fe.f fVar, gg.c cVar, com.google.firebase.remoteconfig.internal.b bVar, b bVar2, Context context, String str, com.google.firebase.remoteconfig.internal.c cVar2, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f6800a = linkedHashSet;
        this.f6801b = new com.google.firebase.remoteconfig.internal.d(fVar, cVar, bVar, bVar2, context, str, linkedHashSet, cVar2, scheduledExecutorService);
        this.f6802c = cVar;
    }
}
