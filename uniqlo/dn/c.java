package dn;

import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: CustomVideoPlayerEventListener.kt */
/* loaded from: classes2.dex */
public class c implements p.c {
    @Override // androidx.media3.common.p.c
    public void F(int i10) {
        String str;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        str = "UNKNOWN";
                    } else {
                        str = "STATE_ENDED";
                    }
                } else {
                    str = "STATE_READY";
                }
            } else {
                str = "STATE_BUFFERING";
            }
        } else {
            str = "STATE_IDLE";
        }
        vt.a.f33658a.a("state is ".concat(str), new Object[0]);
    }

    @Override // androidx.media3.common.p.c
    public void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        a.C0488a c0488a = vt.a.f33658a;
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        c0488a.a("Error: ".concat(message), new Object[0]);
    }

    @Override // androidx.media3.common.p.c
    public void p0(boolean z10) {
        String str;
        if (z10) {
            str = "STATE_PLAYING";
        } else {
            str = "STATE_NOT_PLAYING";
        }
        vt.a.f33658a.a("isPlayingChanged: ".concat(str), new Object[0]);
    }
}
