package mo;

import an.h2;
import android.widget.ImageView;
import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import ij.ss;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MediaCarouselPagerItem.kt */
/* loaded from: classes2.dex */
public final class u implements p.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23442a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ss f23443b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dn.h f23444c;

    public u(v vVar, ss ssVar, dn.h hVar) {
        this.f23442a = vVar;
        this.f23443b = ssVar;
        this.f23444c = hVar;
    }

    @Override // androidx.media3.common.p.c
    public final void F(int i10) {
        ss ssVar = this.f23443b;
        v vVar = this.f23442a;
        if (i10 == 3) {
            vVar.getClass();
            ImageView imageView = ssVar.C;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            PlayerView videoView = ssVar.E;
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            h2.b(imageView, videoView);
        }
        if (i10 == 4) {
            vVar.getClass();
            ImageView imageView2 = ssVar.C;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            s0.i(imageView2);
            PlayerView videoView2 = ssVar.E;
            Intrinsics.checkNotNullExpressionValue(videoView2, "videoView");
            s0.h(videoView2);
            vVar.y(ssVar);
            this.f23444c.f12155c = true;
        }
    }

    @Override // androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        v vVar = this.f23442a;
        vVar.getClass();
        ss ssVar = this.f23443b;
        ImageView imageView = ssVar.C;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        s0.i(imageView);
        PlayerView videoView = ssVar.E;
        Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
        s0.h(videoView);
        vVar.y(ssVar);
    }
}
