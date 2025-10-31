package o2;

import a2.o;
import androidx.media3.exoplayer.upstream.c;
import java.util.List;

/* compiled from: FilteringHlsPlaylistParserFactory.java */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final d f25541a;

    /* renamed from: b, reason: collision with root package name */
    public final List<o> f25542b;

    public b(a aVar, List list) {
        this.f25541a = aVar;
        this.f25542b = list;
    }

    @Override // o2.d
    public final c.a<c> a(androidx.media3.exoplayer.hls.playlist.d dVar, androidx.media3.exoplayer.hls.playlist.c cVar) {
        return new r2.c(this.f25541a.a(dVar, cVar), this.f25542b);
    }

    @Override // o2.d
    public final c.a<c> b() {
        return new r2.c(this.f25541a.b(), this.f25542b);
    }
}
