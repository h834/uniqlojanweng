package okhttp3;

import com.google.android.gms.common.api.a;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatcher.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Dispatcher {

    /* renamed from: c, reason: collision with root package name */
    public ThreadPoolExecutor f26004c;

    /* renamed from: a, reason: collision with root package name */
    public final int f26002a = 64;

    /* renamed from: b, reason: collision with root package name */
    public final int f26003b = 5;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<RealCall.AsyncCall> f26005d = new ArrayDeque<>();

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<RealCall.AsyncCall> f26006e = new ArrayDeque<>();

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<RealCall> f26007f = new ArrayDeque<>();

    public final void a(@NotNull RealCall.AsyncCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.f26308b.decrementAndGet();
        ArrayDeque<RealCall.AsyncCall> arrayDeque = this.f26006e;
        synchronized (this) {
            if (arrayDeque.remove(call)) {
                synchronized (this) {
                }
                b();
            }
            throw new AssertionError("Call wasn't in-flight!");
        }
        Unit unit = Unit.f21786a;
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r3 < r4) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        r1.remove();
        r2.f26308b.incrementAndGet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "asyncCall");
        r0.add(r2);
        r14.f26006e.add(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int size;
        int i10;
        int i11;
        RealCall.AsyncCall asyncCall;
        byte[] bArr = Util.f26162a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<RealCall.AsyncCall> it = this.f26005d.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "readyAsyncCalls.iterator()");
            while (it.hasNext()) {
                RealCall.AsyncCall asyncCall2 = it.next();
                int size2 = this.f26006e.size();
                synchronized (this) {
                    int i12 = this.f26002a;
                    if (size2 >= i12) {
                        break;
                    }
                    int i13 = asyncCall2.f26308b.get();
                    synchronized (this) {
                        int i14 = this.f26003b;
                    }
                    asyncCall.getClass();
                    Intrinsics.checkNotNullParameter(executorService, "executorService");
                    RealCall realCall = asyncCall.f26309c;
                    Dispatcher dispatcher = realCall.f26290a.f26068a;
                    byte[] bArr2 = Util.f26162a;
                    try {
                        try {
                            executorService.execute(asyncCall);
                        } catch (RejectedExecutionException e10) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e10);
                            realCall.i(interruptedIOException);
                            asyncCall.f26307a.b(realCall, interruptedIOException);
                            realCall.f26290a.f26068a.a(asyncCall);
                        }
                        i10 = i11;
                    } catch (Throwable th2) {
                        realCall.f26290a.f26068a.a(asyncCall);
                        throw th2;
                    }
                }
                size = arrayList.size();
                i10 = 0;
                while (i10 < size) {
                    i11 = i10 + 1;
                    asyncCall = (RealCall.AsyncCall) arrayList.get(i10);
                    synchronized (this) {
                        if (this.f26004c == null) {
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            SynchronousQueue synchronousQueue = new SynchronousQueue();
                            String name = Intrinsics.i(" Dispatcher", Util.f26168g);
                            Intrinsics.checkNotNullParameter(name, "name");
                            this.f26004c = new ThreadPoolExecutor(0, a.e.API_PRIORITY_OTHER, 60L, timeUnit, synchronousQueue, new kt.a(name, false));
                        }
                        ThreadPoolExecutor executorService = this.f26004c;
                        Intrinsics.c(executorService);
                        asyncCall.getClass();
                        Intrinsics.checkNotNullParameter(executorService, "executorService");
                        RealCall realCall2 = asyncCall.f26309c;
                        Dispatcher dispatcher2 = realCall2.f26290a.f26068a;
                        byte[] bArr22 = Util.f26162a;
                        executorService.execute(asyncCall);
                        i10 = i11;
                    }
                }
            }
            synchronized (this) {
                int size3 = this.f26006e.size() + this.f26007f.size();
            }
        }
        Unit unit = Unit.f21786a;
        size = arrayList.size();
        i10 = 0;
        while (i10 < size) {
        }
    }
}
