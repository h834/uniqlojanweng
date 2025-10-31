package androidx.media3.exoplayer.hls;

import a0.f;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        super(f.i("Unable to bind a sample queue to TrackGroup with mime type ", str, "."));
    }
}
