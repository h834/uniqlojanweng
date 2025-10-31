package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class MediaDrmCallbackException extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, List<String>> f4649a;

    public MediaDrmCallbackException(e2.d dVar, Uri uri, Map map, long j10, Exception exc) {
        super(exc);
        this.f4649a = map;
    }
}
