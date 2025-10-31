package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.c1;
import androidx.fragment.app.d;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class h implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1.e f3413a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3414b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3415c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d.b f3416d;

    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h hVar = h.this;
            hVar.f3414b.endViewTransition(hVar.f3415c);
            hVar.f3416d.a();
        }
    }

    public h(View view, ViewGroup viewGroup, d.b bVar, c1.e eVar) {
        this.f3413a = eVar;
        this.f3414b = viewGroup;
        this.f3415c = view;
        this.f3416d = bVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f3414b.post(new a());
        if (h0.H(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3413a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (h0.H(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3413a + " has reached onAnimationStart.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }
}
