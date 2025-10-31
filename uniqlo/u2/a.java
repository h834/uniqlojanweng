package u2;

/* compiled from: BaseMediaChunk.java */
/* loaded from: classes.dex */
public abstract class a extends m {

    /* renamed from: k, reason: collision with root package name */
    public final long f31966k;

    /* renamed from: l, reason: collision with root package name */
    public final long f31967l;

    /* renamed from: m, reason: collision with root package name */
    public c f31968m;

    /* renamed from: n, reason: collision with root package name */
    public int[] f31969n;

    public a(androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar, int i10, Object obj, long j10, long j11, long j12, long j13, long j14) {
        super(aVar, dVar, iVar, i10, obj, j10, j11, j14);
        this.f31966k = j12;
        this.f31967l = j13;
    }

    public final int e(int i10) {
        int[] iArr = this.f31969n;
        ac.g.j(iArr);
        return iArr[i10];
    }
}
