package un;

import android.animation.Animator;
import dl.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Animator.kt */
/* loaded from: classes2.dex */
public final class a implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.uniqlo.ja.catalogue.view.mobile.maintenance.a f32766a;

    public a(com.uniqlo.ja.catalogue.view.mobile.maintenance.a aVar) {
        this.f32766a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        com.uniqlo.ja.catalogue.view.mobile.maintenance.a aVar = this.f32766a;
        aVar.t0(aVar.f10968j0);
        h hVar = aVar.f10966h0;
        if (hVar != null) {
            hVar.f29714f.s(false);
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }
}
