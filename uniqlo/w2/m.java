package w2;

import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.b;

/* compiled from: TrackSelectionUtil.java */
/* loaded from: classes.dex */
public final class m {
    public static b.a a(i iVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = iVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (iVar.g(i11, elapsedRealtime)) {
                i10++;
            }
        }
        return new b.a(1, 0, length, i10);
    }
}
