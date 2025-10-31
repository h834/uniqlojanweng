package dn;

import androidx.media3.common.p;
import androidx.media3.common.y;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: CustomVideoPlayerVideoListener.kt */
/* loaded from: classes2.dex */
public class e implements p.c {
    @Override // androidx.media3.common.p.c
    public void W() {
        vt.a.f33658a.a("Rendered first frame", new Object[0]);
    }

    @Override // androidx.media3.common.p.c
    public final void b(@NotNull y videoSize) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder l10 = a2.p.l("width: ", videoSize.f4322a, ", height: ");
        l10.append(videoSize.f4323b);
        l10.append(", pixelWidthHeightRatio: ");
        l10.append(videoSize.f4325d);
        c0488a.a(l10.toString(), new Object[0]);
    }
}
