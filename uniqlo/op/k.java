package op;

import aj.t;
import java.util.EnumMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: OkHttpFrameLogger.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Logger f26859a;

    /* renamed from: b, reason: collision with root package name */
    public final Level f26860b;

    /* compiled from: OkHttpFrameLogger.java */
    /* loaded from: classes2.dex */
    public enum a {
        INBOUND,
        OUTBOUND
    }

    /* compiled from: OkHttpFrameLogger.java */
    /* loaded from: classes2.dex */
    public enum b {
        HEADER_TABLE_SIZE(1),
        ENABLE_PUSH(2),
        MAX_CONCURRENT_STREAMS(4),
        MAX_FRAME_SIZE(5),
        MAX_HEADER_LIST_SIZE(6),
        INITIAL_WINDOW_SIZE(7);

        private final int bit;

        b(int i10) {
            this.bit = i10;
        }

        public int getBit() {
            return this.bit;
        }
    }

    public k(Level level) {
        Logger logger = Logger.getLogger(j.class.getName());
        t.t(level, "level");
        this.f26860b = level;
        t.t(logger, "logger");
        this.f26859a = logger;
    }

    public static String h(mt.g gVar) {
        long j10 = gVar.f23741b;
        if (j10 <= 64) {
            return gVar.J0().j();
        }
        return gVar.K0((int) Math.min(j10, 64L)).j() + "...";
    }

    public final boolean a() {
        return this.f26859a.isLoggable(this.f26860b);
    }

    public final void b(a aVar, int i10, mt.g gVar, int i11, boolean z10) {
        if (a()) {
            this.f26859a.log(this.f26860b, aVar + " DATA: streamId=" + i10 + " endStream=" + z10 + " length=" + i11 + " bytes=" + h(gVar));
        }
    }

    public final void c(a aVar, int i10, pp.a aVar2, mt.k kVar) {
        if (a()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aVar);
            sb2.append(" GO_AWAY: lastStreamId=");
            sb2.append(i10);
            sb2.append(" errorCode=");
            sb2.append(aVar2);
            sb2.append(" length=");
            sb2.append(kVar.i());
            sb2.append(" bytes=");
            mt.g gVar = new mt.g();
            gVar.M0(kVar);
            sb2.append(h(gVar));
            this.f26859a.log(this.f26860b, sb2.toString());
        }
    }

    public final void d(a aVar, long j10) {
        if (a()) {
            this.f26859a.log(this.f26860b, aVar + " PING: ack=false bytes=" + j10);
        }
    }

    public final void e(a aVar, int i10, pp.a aVar2) {
        if (a()) {
            this.f26859a.log(this.f26860b, aVar + " RST_STREAM: streamId=" + i10 + " errorCode=" + aVar2);
        }
    }

    public final void f(a aVar, pp.i iVar) {
        if (a()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aVar);
            sb2.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(b.class);
            for (b bVar : b.values()) {
                if (iVar.a(bVar.getBit())) {
                    enumMap.put((EnumMap) bVar, (b) Integer.valueOf(iVar.f27948b[bVar.getBit()]));
                }
            }
            sb2.append(enumMap.toString());
            this.f26859a.log(this.f26860b, sb2.toString());
        }
    }

    public final void g(a aVar, int i10, long j10) {
        if (a()) {
            this.f26859a.log(this.f26860b, aVar + " WINDOW_UPDATE: streamId=" + i10 + " windowSizeIncrement=" + j10);
        }
    }
}
