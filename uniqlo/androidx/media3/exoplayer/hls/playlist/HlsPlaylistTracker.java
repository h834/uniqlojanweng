package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.upstream.b;
import java.io.IOException;

/* loaded from: classes.dex */
public interface HlsPlaylistTracker {

    /* loaded from: classes.dex */
    public static final class PlaylistResetException extends IOException {
    }

    /* loaded from: classes.dex */
    public static final class PlaylistStuckException extends IOException {
    }

    /* loaded from: classes.dex */
    public interface a {
        void b();

        boolean c(Uri uri, b.c cVar, boolean z10);
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    void a(Uri uri, j.a aVar, b bVar);

    boolean b(Uri uri);

    void c(Uri uri);

    void d(a aVar);

    void e(a aVar);

    long f();

    boolean g();

    d h();

    boolean i(Uri uri, long j10);

    void j();

    void l(Uri uri);

    c m(boolean z10, Uri uri);

    void stop();
}
