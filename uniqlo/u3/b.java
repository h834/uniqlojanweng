package u3;

/* compiled from: SimpleSubtitleDecoder.java */
/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f32041e;

    public b(c cVar) {
        this.f32041e = cVar;
    }

    @Override // g2.e
    public final void n() {
        c cVar = this.f32041e;
        synchronized (cVar.f14560b) {
            boolean z10 = false;
            this.f14546a = 0;
            this.f32043c = null;
            int i10 = cVar.h;
            cVar.h = i10 + 1;
            cVar.f14564f[i10] = this;
            if (!cVar.f14561c.isEmpty() && cVar.h > 0) {
                z10 = true;
            }
            if (z10) {
                cVar.f14560b.notify();
            }
        }
    }
}
