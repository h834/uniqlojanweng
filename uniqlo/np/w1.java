package np;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* compiled from: ManagedChannelOrphanWrapper.java */
/* loaded from: classes2.dex */
public final class w1 extends r0 {

    /* renamed from: b, reason: collision with root package name */
    public static final ReferenceQueue<w1> f25355b = new ReferenceQueue<>();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f25356c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f25357d = Logger.getLogger(w1.class.getName());

    /* compiled from: ManagedChannelOrphanWrapper.java */
    /* loaded from: classes2.dex */
    public static final class a extends WeakReference<w1> {

        /* renamed from: f, reason: collision with root package name */
        public static final boolean f25358f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

        /* renamed from: g, reason: collision with root package name */
        public static final RuntimeException f25359g;

        /* renamed from: a, reason: collision with root package name */
        public final ReferenceQueue<w1> f25360a;

        /* renamed from: b, reason: collision with root package name */
        public final ConcurrentMap<a, a> f25361b;

        /* renamed from: c, reason: collision with root package name */
        public final String f25362c;

        /* renamed from: d, reason: collision with root package name */
        public final SoftReference f25363d;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicBoolean f25364e;

        static {
            RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
            runtimeException.setStackTrace(new StackTraceElement[0]);
            f25359g = runtimeException;
        }

        public a(w1 w1Var, p1 p1Var, ReferenceQueue referenceQueue, ConcurrentHashMap concurrentHashMap) {
            super(w1Var, referenceQueue);
            RuntimeException runtimeException;
            this.f25364e = new AtomicBoolean();
            if (f25358f) {
                runtimeException = new RuntimeException("ManagedChannel allocation site");
            } else {
                runtimeException = f25359g;
            }
            this.f25363d = new SoftReference(runtimeException);
            this.f25362c = p1Var.toString();
            this.f25360a = referenceQueue;
            this.f25361b = concurrentHashMap;
            concurrentHashMap.put(this, this);
            a(referenceQueue);
        }

        public static void a(ReferenceQueue referenceQueue) {
            while (true) {
                a aVar = (a) referenceQueue.poll();
                if (aVar != null) {
                    SoftReference softReference = aVar.f25363d;
                    RuntimeException runtimeException = (RuntimeException) softReference.get();
                    super.clear();
                    aVar.f25361b.remove(aVar);
                    softReference.clear();
                    if (!aVar.f25364e.get()) {
                        Level level = Level.SEVERE;
                        Logger logger = w1.f25357d;
                        if (logger.isLoggable(level)) {
                            LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                            logRecord.setLoggerName(logger.getName());
                            logRecord.setParameters(new Object[]{aVar.f25362c});
                            logRecord.setThrown(runtimeException);
                            logger.log(logRecord);
                        }
                    }
                } else {
                    return;
                }
            }
        }

        @Override // java.lang.ref.Reference
        public final void clear() {
            super.clear();
            this.f25361b.remove(this);
            this.f25363d.clear();
            a(this.f25360a);
        }
    }

    public w1() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(p1 p1Var) {
        super(p1Var);
        ReferenceQueue<w1> referenceQueue = f25355b;
        ConcurrentHashMap concurrentHashMap = f25356c;
        new a(this, p1Var, referenceQueue, concurrentHashMap);
    }
}
