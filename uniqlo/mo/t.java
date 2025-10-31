package mo;

import an.h2;
import android.widget.ImageView;
import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import ek.r1;
import ij.at;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MediaBannerItem.kt */
/* loaded from: classes2.dex */
public final class t implements p.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f23439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ at f23440b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ek.o f23441c;

    public t(s sVar, at atVar, ek.o oVar) {
        this.f23439a = sVar;
        this.f23440b = atVar;
        this.f23441c = oVar;
    }

    @Override // androidx.media3.common.p.c
    public final void F(int i10) {
        at atVar = this.f23440b;
        s sVar = this.f23439a;
        if (i10 == 3) {
            sVar.getClass();
            ImageView imageView = atVar.D;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            PlayerView videoView = atVar.F;
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            h2.b(imageView, videoView);
        }
        if (i10 == 4) {
            sVar.getClass();
            ImageView imageView2 = atVar.D;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            s0.i(imageView2);
            PlayerView videoView2 = atVar.F;
            Intrinsics.checkNotNullExpressionValue(videoView2, "videoView");
            s0.h(videoView2);
            sVar.z(atVar);
            ((r1) this.f23441c).f13202q.f12155c = true;
        }
    }

    @Override // androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        s sVar = this.f23439a;
        sVar.getClass();
        at atVar = this.f23440b;
        ImageView imageView = atVar.D;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        s0.i(imageView);
        PlayerView videoView = atVar.F;
        Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
        s0.h(videoView);
        sVar.z(atVar);
    }
}
