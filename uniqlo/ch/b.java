package ch;

import androidx.annotation.NonNull;
import eh.f;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: RolloutsStateSubscriptionsHandler.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final bh.b f7433a;

    /* renamed from: b, reason: collision with root package name */
    public final a f7434b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f7435c;

    /* renamed from: d, reason: collision with root package name */
    public final Set<f> f7436d = Collections.newSetFromMap(new ConcurrentHashMap());

    public b(@NonNull bh.b bVar, @NonNull a aVar, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f7433a = bVar;
        this.f7434b = aVar;
        this.f7435c = scheduledExecutorService;
    }
}
