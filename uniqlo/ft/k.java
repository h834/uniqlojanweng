package ft;

import bt.y;
import org.jetbrains.annotations.NotNull;

/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final int f14500a = bt.h.c("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12);

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final y f14501b = new y("PERMIT");

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final y f14502c = new y("TAKEN");

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final y f14503d = new y("BROKEN");

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final y f14504e = new y("CANCELLED");

    /* renamed from: f, reason: collision with root package name */
    public static final int f14505f = bt.h.c("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12);
}
