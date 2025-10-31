package np;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import mp.v;

/* compiled from: ChannelTracer.java */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f25112c = Logger.getLogger(mp.c.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final Object f25113a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final mp.y f25114b;

    /* compiled from: ChannelTracer.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25115a;

        static {
            int[] iArr = new int[v.a.values().length];
            f25115a = iArr;
            try {
                iArr[v.a.CT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25115a[v.a.CT_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public p(mp.y yVar, long j10, String str) {
        aj.t.t(str, "description");
        this.f25114b = yVar;
        String concat = str.concat(" created");
        v.a aVar = v.a.CT_INFO;
        Long valueOf = Long.valueOf(j10);
        aj.t.t(concat, "description");
        aj.t.t(aVar, "severity");
        aj.t.t(valueOf, "timestampNanos");
        b(new mp.v(concat, aVar, valueOf.longValue(), null));
    }

    public static void a(mp.y yVar, Level level, String str) {
        Logger logger = f25112c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + yVar + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public final void b(mp.v vVar) {
        Level level;
        int i10 = a.f25115a[vVar.f23598b.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                level = Level.FINEST;
            } else {
                level = Level.FINER;
            }
        } else {
            level = Level.FINE;
        }
        synchronized (this.f25113a) {
        }
        a(this.f25114b, level, vVar.f23597a);
    }
}
