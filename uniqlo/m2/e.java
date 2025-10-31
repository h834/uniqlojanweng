package m2;

import android.media.MediaDrm;
import d2.y;

/* compiled from: DrmUtil.java */
/* loaded from: classes.dex */
public final class e {
    public static boolean a(Throwable th2) {
        return th2 instanceof MediaDrm.MediaDrmStateException;
    }

    public static int b(Throwable th2) {
        return y.r(y.s(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
    }
}
