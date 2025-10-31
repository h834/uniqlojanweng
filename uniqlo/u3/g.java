package u3;

import java.util.List;

/* compiled from: SubtitleOutputBuffer.java */
/* loaded from: classes.dex */
public abstract class g extends g2.e implements d {

    /* renamed from: c, reason: collision with root package name */
    public d f32043c;

    /* renamed from: d, reason: collision with root package name */
    public long f32044d;

    @Override // u3.d
    public final int d(long j10) {
        d dVar = this.f32043c;
        dVar.getClass();
        return dVar.d(j10 - this.f32044d);
    }

    @Override // u3.d
    public final long e(int i10) {
        d dVar = this.f32043c;
        dVar.getClass();
        return dVar.e(i10) + this.f32044d;
    }

    @Override // u3.d
    public final List<c2.a> h(long j10) {
        d dVar = this.f32043c;
        dVar.getClass();
        return dVar.h(j10 - this.f32044d);
    }

    @Override // u3.d
    public final int i() {
        d dVar = this.f32043c;
        dVar.getClass();
        return dVar.i();
    }

    public final void o(long j10, d dVar, long j11) {
        this.f14558b = j10;
        this.f32043c = dVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f32044d = j10;
    }
}
