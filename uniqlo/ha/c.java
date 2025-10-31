package ha;

/* compiled from: LogEventDropped.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f15754a;

    /* renamed from: b, reason: collision with root package name */
    public final a f15755b;

    /* compiled from: LogEventDropped.java */
    /* loaded from: classes.dex */
    public enum a implements mf.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        a(int i10) {
            this.number_ = i10;
        }

        @Override // mf.c
        public int getNumber() {
            return this.number_;
        }
    }

    static {
        a aVar = a.REASON_UNKNOWN;
    }

    public c(long j10, a aVar) {
        this.f15754a = j10;
        this.f15755b = aVar;
    }
}
