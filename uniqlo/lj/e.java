package lj;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingAdapters.kt */
/* loaded from: classes2.dex */
public final class e implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final AlphaAnimation f22510a = new AlphaAnimation(0.4f, 1.0f);

    /* compiled from: View.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f22511a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f22512b;

        public a(View view, e eVar, View view2) {
            this.f22511a = eVar;
            this.f22512b = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = this.f22511a;
            AlphaAnimation alphaAnimation = eVar.f22510a;
            alphaAnimation.setDuration(1000L);
            alphaAnimation.setRepeatMode(2);
            alphaAnimation.setRepeatCount(-1);
            alphaAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f22512b.startAnimation(eVar.f22510a);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View v4) {
        Intrinsics.checkNotNullParameter(v4, "v");
        Intrinsics.checkNotNullExpressionValue(v0.x.a(v4, new a(v4, this, v4)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View v4) {
        Intrinsics.checkNotNullParameter(v4, "v");
        this.f22510a.cancel();
    }
}
