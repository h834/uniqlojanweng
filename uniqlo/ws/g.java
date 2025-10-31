package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.kt */
/* loaded from: classes2.dex */
public final class g extends d1 {

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final Thread f34935r;

    public g(@NotNull Thread thread) {
        this.f34935r = thread;
    }

    @Override // ws.e1
    @NotNull
    public final Thread P0() {
        return this.f34935r;
    }
}
