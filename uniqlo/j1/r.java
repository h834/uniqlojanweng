package j1;

import j1.p;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class r extends ms.j implements Function2<p.a<Object>, Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public static final r f17636a = new r();

    public r() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(p.a<Object> aVar, Throwable th2) {
        p.a<Object> msg = aVar;
        Throwable th3 = th2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg instanceof p.a.b) {
            ws.t<T> tVar = ((p.a.b) msg).f17593b;
            if (th3 == null) {
                th3 = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            tVar.h0(th3);
        }
        return Unit.f21786a;
    }
}
