package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

/* compiled from: RealConnectionPool.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RealConnectionPool {

    /* renamed from: a, reason: collision with root package name */
    public final int f26332a;

    /* renamed from: b, reason: collision with root package name */
    public final long f26333b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final TaskQueue f26334c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final RealConnectionPool$cleanupTask$1 f26335d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ConcurrentLinkedQueue<RealConnection> f26336e;

    /* compiled from: RealConnectionPool.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [okhttp3.internal.connection.RealConnectionPool$cleanupTask$1] */
    public RealConnectionPool(@NotNull TaskRunner taskRunner, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.f26332a = 5;
        this.f26333b = timeUnit.toNanos(5L);
        this.f26334c = taskRunner.f();
        final String i10 = Intrinsics.i(" ConnectionPool", Util.f26168g);
        this.f26335d = new Task(i10) { // from class: okhttp3.internal.connection.RealConnectionPool$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                RealConnectionPool realConnectionPool = RealConnectionPool.this;
                long nanoTime = System.nanoTime();
                Iterator<RealConnection> it = realConnectionPool.f26336e.iterator();
                int i11 = 0;
                long j10 = Long.MIN_VALUE;
                RealConnection realConnection = null;
                int i12 = 0;
                while (it.hasNext()) {
                    RealConnection connection = it.next();
                    Intrinsics.checkNotNullExpressionValue(connection, "connection");
                    synchronized (connection) {
                        if (realConnectionPool.b(connection, nanoTime) > 0) {
                            i12++;
                        } else {
                            i11++;
                            long j11 = nanoTime - connection.f26326q;
                            if (j11 > j10) {
                                realConnection = connection;
                                j10 = j11;
                            }
                            Unit unit = Unit.f21786a;
                        }
                    }
                }
                long j12 = realConnectionPool.f26333b;
                if (j10 < j12 && i11 <= realConnectionPool.f26332a) {
                    if (i11 > 0) {
                        return j12 - j10;
                    }
                    if (i12 <= 0) {
                        return -1L;
                    }
                    return j12;
                }
                Intrinsics.c(realConnection);
                synchronized (realConnection) {
                    if (!(!realConnection.f26325p.isEmpty())) {
                        if (realConnection.f26326q + j10 == nanoTime) {
                            realConnection.f26319j = true;
                            realConnectionPool.f26336e.remove(realConnection);
                            Socket socket = realConnection.f26314d;
                            Intrinsics.c(socket);
                            Util.d(socket);
                            if (realConnectionPool.f26336e.isEmpty()) {
                                realConnectionPool.f26334c.a();
                            }
                        }
                    }
                }
                return 0L;
            }
        };
        this.f26336e = new ConcurrentLinkedQueue<>();
    }

    public final boolean a(@NotNull Address address, @NotNull RealCall call, List<Route> list, boolean z10) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Iterator<RealConnection> it = this.f26336e.iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                return false;
            }
            RealConnection connection = it.next();
            Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                if (z10) {
                    if (connection.f26317g != null) {
                        z11 = true;
                    }
                    if (!z11) {
                        Unit unit = Unit.f21786a;
                    }
                }
                if (connection.h(address, list)) {
                    call.c(connection);
                    return true;
                }
                Unit unit2 = Unit.f21786a;
            }
        }
    }

    public final int b(RealConnection realConnection, long j10) {
        byte[] bArr = Util.f26162a;
        ArrayList arrayList = realConnection.f26325p;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                String str = "A connection to " + realConnection.f26312b.f26159a.f25896i + " was leaked. Did you forget to close a response body?";
                Platform.f26585a.getClass();
                Platform.f26586b.k(((RealCall.CallReference) reference).f26310a, str);
                arrayList.remove(i10);
                realConnection.f26319j = true;
                if (arrayList.isEmpty()) {
                    realConnection.f26326q = j10 - this.f26333b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
