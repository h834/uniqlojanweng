package fp;

import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import ek.r1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoImageERWidget.kt */
/* loaded from: classes2.dex */
public final class j implements p.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoImageERWidget f14441a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f14442b;

    public j(VideoImageERWidget videoImageERWidget, r1 r1Var) {
        this.f14441a = videoImageERWidget;
        this.f14442b = r1Var;
    }

    @Override // androidx.media3.common.p.c
    public final void F(int i10) {
        VideoImageERWidget videoImageERWidget = this.f14441a;
        if (i10 == 3) {
            int i11 = VideoImageERWidget.A;
            videoImageERWidget.r();
        }
        if (i10 == 4) {
            int i12 = VideoImageERWidget.A;
            r1 r1Var = this.f14442b;
            videoImageERWidget.i(r1Var);
            r1Var.f13202q.f12155c = true;
        }
    }

    @Override // androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        int i10 = VideoImageERWidget.A;
        this.f14441a.i(this.f14442b);
    }
}
