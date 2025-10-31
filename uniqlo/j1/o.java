package j1;

import com.google.android.gms.common.api.a;
import j1.p;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.o1;
import ys.j;

/* compiled from: SimpleActor.kt */
/* loaded from: classes.dex */
public final class o<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g0 f17576a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function2<T, cs.a<? super Unit>, Object> f17577b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final ys.b f17578c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final AtomicInteger f17579d;

    public o(@NotNull g0 scope, @NotNull q onComplete, @NotNull r onUndeliveredElement, @NotNull s consumeMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.f17576a = scope;
        this.f17577b = consumeMessage;
        this.f17578c = ys.i.a(a.e.API_PRIORITY_OTHER, null, 6);
        this.f17579d = new AtomicInteger(0);
        o1 o1Var = (o1) scope.i().get(o1.b.f34963a);
        if (o1Var != null) {
            o1Var.invokeOnCompletion(new m(onComplete, this, onUndeliveredElement));
        }
    }

    public final void a(p.a aVar) {
        j.a aVar2;
        Object l10 = this.f17578c.l(aVar);
        boolean z10 = l10 instanceof j.a;
        Throwable th2 = null;
        if (z10) {
            if (z10) {
                aVar2 = (j.a) l10;
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                th2 = aVar2.f37803a;
            }
            if (th2 == null) {
                throw new ClosedSendChannelException("Channel was closed normally");
            }
            throw th2;
        }
        if (!(l10 instanceof j.b)) {
            if (this.f17579d.getAndIncrement() == 0) {
                ws.h.c(this.f17576a, null, new n(this, null), 3);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
