package ys;

import bt.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: BufferedChannel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k<Object> f37779a = new k<>(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f37780b = bt.h.c("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* renamed from: c, reason: collision with root package name */
    public static final int f37781c = bt.h.c("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final y f37782d = new y("BUFFERED");

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final y f37783e = new y("SHOULD_BUFFER");

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final y f37784f = new y("S_RESUMING_BY_RCV");

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final y f37785g = new y("RESUMING_BY_EB");

    @NotNull
    public static final y h = new y("POISONED");

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final y f37786i = new y("DONE_RCV");

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final y f37787j = new y("INTERRUPTED_SEND");

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public static final y f37788k = new y("INTERRUPTED_RCV");

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public static final y f37789l = new y("CHANNEL_CLOSED");

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public static final y f37790m = new y("SUSPEND");

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public static final y f37791n = new y("SUSPEND_NO_WAITER");

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public static final y f37792o = new y("FAILED");

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final y f37793p = new y("NO_RECEIVE_RESULT");

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final y f37794q = new y("CLOSE_HANDLER_CLOSED");

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public static final y f37795r = new y("CLOSE_HANDLER_INVOKED");

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public static final y f37796s = new y("NO_CLOSE_CAUSE");

    public static final <T> boolean a(ws.l<? super T> lVar, T t7, Function1<? super Throwable, Unit> function1) {
        y b9 = lVar.b(t7, function1);
        if (b9 != null) {
            lVar.o(b9);
            return true;
        }
        return false;
    }
}
