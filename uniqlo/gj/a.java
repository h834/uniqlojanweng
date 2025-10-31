package gj;

import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.lang.Thread;
import kotlin.jvm.internal.Intrinsics;
import yq.e;

/* compiled from: App.kt */
/* loaded from: classes2.dex */
public final class a<T> implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final a<T> f14799a = new a<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Thread currentThread;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Throwable e10 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e10, "e");
        if (!(e10 instanceof UndeliverableException) && (uncaughtExceptionHandler = (currentThread = Thread.currentThread()).getUncaughtExceptionHandler()) != null) {
            uncaughtExceptionHandler.uncaughtException(currentThread, e10);
        }
    }
}
