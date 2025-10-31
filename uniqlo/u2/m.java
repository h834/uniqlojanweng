package u2;

/* compiled from: MediaChunk.java */
/* loaded from: classes.dex */
public abstract class m extends e {

    /* renamed from: j, reason: collision with root package name */
    public final long f32035j;

    public m(androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar, int i10, Object obj, long j10, long j11, long j12) {
        super(aVar, dVar, 1, iVar, i10, obj, j10, j11);
        iVar.getClass();
        this.f32035j = j12;
    }

    public long c() {
        long j10 = this.f32035j;
        if (j10 == -1) {
            return -1L;
        }
        return 1 + j10;
    }

    public abstract boolean d();
}
