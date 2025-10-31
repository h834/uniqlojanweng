package sn;

import an.h2;
import android.widget.ImageView;
import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import ij.up;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.i2;
import sk.j2;
import sn.q;

/* compiled from: VerticalScollView.kt */
/* loaded from: classes2.dex */
public final class r implements p.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q.a f31290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ up f31291b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i2 f31292c;

    public r(q.a aVar, up upVar, i2 i2Var) {
        this.f31290a = aVar;
        this.f31291b = upVar;
        this.f31292c = i2Var;
    }

    @Override // androidx.media3.common.p.c
    public final void F(int i10) {
        up upVar = this.f31291b;
        q.a aVar = this.f31290a;
        if (i10 == 3) {
            aVar.getClass();
            ImageView imageView = upVar.D;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            PlayerView videoView = upVar.E;
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            h2.b(imageView, videoView);
        }
        if (i10 == 4) {
            aVar.z(upVar);
            ((j2) this.f31292c.f30966a).h.f12155c = true;
        }
    }

    @Override // androidx.media3.common.p.c
    public final void L(@NotNull ExoPlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCause() instanceof VideoAutoPlayException) {
            return;
        }
        this.f31290a.z(this.f31291b);
    }
}
