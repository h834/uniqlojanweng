package h2;

/* compiled from: DefaultLivePlaybackSpeedControl.java */
/* loaded from: classes.dex */
public final class h implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f15264a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15265b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15266c;

    /* renamed from: d, reason: collision with root package name */
    public long f15267d = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public long f15268e = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f15270g = -9223372036854775807L;
    public long h = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    public float f15273k = 0.97f;

    /* renamed from: j, reason: collision with root package name */
    public float f15272j = 1.03f;

    /* renamed from: l, reason: collision with root package name */
    public float f15274l = 1.0f;

    /* renamed from: m, reason: collision with root package name */
    public long f15275m = -9223372036854775807L;

    /* renamed from: f, reason: collision with root package name */
    public long f15269f = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    public long f15271i = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    public long f15276n = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public long f15277o = -9223372036854775807L;

    public h(long j10, long j11, float f10) {
        this.f15264a = j10;
        this.f15265b = j11;
        this.f15266c = f10;
    }

    public final void a() {
        long j10 = this.f15267d;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f15268e;
            if (j11 != -9223372036854775807L) {
                j10 = j11;
            }
            long j12 = this.f15270g;
            if (j12 != -9223372036854775807L && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.h;
            if (j13 != -9223372036854775807L && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f15269f == j10) {
            return;
        }
        this.f15269f = j10;
        this.f15271i = j10;
        this.f15276n = -9223372036854775807L;
        this.f15277o = -9223372036854775807L;
        this.f15275m = -9223372036854775807L;
    }
}
