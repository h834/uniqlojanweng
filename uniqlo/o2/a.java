package o2;

import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.upstream.c;

/* compiled from: DefaultHlsPlaylistParserFactory.java */
/* loaded from: classes.dex */
public final class a implements d {
    @Override // o2.d
    public final c.a<c> a(androidx.media3.exoplayer.hls.playlist.d dVar, androidx.media3.exoplayer.hls.playlist.c cVar) {
        return new HlsPlaylistParser(dVar, cVar);
    }

    @Override // o2.d
    public final c.a<c> b() {
        return new HlsPlaylistParser(androidx.media3.exoplayer.hls.playlist.d.f4785n, null);
    }
}
