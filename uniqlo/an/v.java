package an;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import f7.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DrawableDelayCrossFadeTransition.kt */
/* loaded from: classes2.dex */
public final class v implements f7.b<Drawable> {

    /* renamed from: a, reason: collision with root package name */
    public final long f1708a;

    public v(long j10) {
        this.f1708a = j10;
    }

    @Override // f7.b
    public final boolean a(Drawable drawable, b.a adapter) {
        Drawable current = drawable;
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        e7.e eVar = (e7.e) adapter;
        Drawable drawable2 = ((ImageView) eVar.f12562b).getDrawable();
        boolean z10 = false;
        if (drawable2 == null) {
            drawable2 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable2, current});
        transitionDrawable.setCrossFadeEnabled(true);
        long j10 = this.f1708a;
        if (j10 <= 0) {
            z10 = true;
        }
        if (z10) {
            transitionDrawable.startTransition(400);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new m2.a(12, transitionDrawable, this), j10);
        }
        ((ImageView) eVar.f12562b).setImageDrawable(transitionDrawable);
        return true;
    }
}
