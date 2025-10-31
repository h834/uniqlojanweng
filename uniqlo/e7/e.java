package e7;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import f7.b;

/* compiled from: ImageViewTarget.java */
/* loaded from: classes.dex */
public abstract class e<Z> extends i<ImageView, Z> implements b.a {

    /* renamed from: d, reason: collision with root package name */
    public Animatable f12559d;

    public e(ImageView imageView) {
        super(imageView);
    }

    @Override // e7.a, a7.i
    public final void a() {
        Animatable animatable = this.f12559d;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // e7.h
    public final void d(@NonNull Z z10, f7.b<? super Z> bVar) {
        if (bVar != null && bVar.a(z10, this)) {
            if (z10 instanceof Animatable) {
                Animatable animatable = (Animatable) z10;
                this.f12559d = animatable;
                animatable.start();
                return;
            }
            this.f12559d = null;
            return;
        }
        l(z10);
        if (z10 instanceof Animatable) {
            Animatable animatable2 = (Animatable) z10;
            this.f12559d = animatable2;
            animatable2.start();
            return;
        }
        this.f12559d = null;
    }

    @Override // e7.h
    public final void f(Drawable drawable) {
        l(null);
        this.f12559d = null;
        ((ImageView) this.f12562b).setImageDrawable(drawable);
    }

    @Override // e7.a, a7.i
    public final void g() {
        Animatable animatable = this.f12559d;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // e7.a, e7.h
    public final void h(Drawable drawable) {
        l(null);
        this.f12559d = null;
        ((ImageView) this.f12562b).setImageDrawable(drawable);
    }

    @Override // e7.i, e7.a, e7.h
    public final void j(Drawable drawable) {
        super.j(drawable);
        Animatable animatable = this.f12559d;
        if (animatable != null) {
            animatable.stop();
        }
        l(null);
        this.f12559d = null;
        ((ImageView) this.f12562b).setImageDrawable(drawable);
    }

    public abstract void l(Z z10);
}
