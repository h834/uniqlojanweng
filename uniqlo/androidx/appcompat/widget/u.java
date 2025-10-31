package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.uniqlo.sg.catalogue.R;
import n0.a;
import v0.e0;

/* compiled from: AppCompatSeekBarHelper.java */
/* loaded from: classes.dex */
public final class u extends q {

    /* renamed from: d, reason: collision with root package name */
    public final SeekBar f2698d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f2699e;

    /* renamed from: f, reason: collision with root package name */
    public ColorStateList f2700f;

    /* renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f2701g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2702i;

    public u(SeekBar seekBar) {
        super(seekBar);
        this.f2700f = null;
        this.f2701g = null;
        this.h = false;
        this.f2702i = false;
        this.f2698d = seekBar;
    }

    @Override // androidx.appcompat.widget.q
    public final void a(AttributeSet attributeSet, int i10) {
        super.a(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.f2698d;
        Context context = seekBar.getContext();
        int[] iArr = mp.t.G;
        z0 m4 = z0.m(context, attributeSet, iArr, R.attr.seekBarStyle);
        v0.e0.l(seekBar, seekBar.getContext(), iArr, attributeSet, m4.f2766b, R.attr.seekBarStyle);
        Drawable f10 = m4.f(0);
        if (f10 != null) {
            seekBar.setThumb(f10);
        }
        Drawable e10 = m4.e(1);
        Drawable drawable = this.f2699e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f2699e = e10;
        if (e10 != null) {
            e10.setCallback(seekBar);
            a.c.b(e10, e0.e.d(seekBar));
            if (e10.isStateful()) {
                e10.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (m4.l(3)) {
            this.f2701g = g0.c(m4.h(3, -1), this.f2701g);
            this.f2702i = true;
        }
        if (m4.l(2)) {
            this.f2700f = m4.b(2);
            this.h = true;
        }
        m4.n();
        c();
    }

    public final void c() {
        Drawable drawable = this.f2699e;
        if (drawable != null) {
            if (this.h || this.f2702i) {
                Drawable mutate = drawable.mutate();
                this.f2699e = mutate;
                if (this.h) {
                    a.b.h(mutate, this.f2700f);
                }
                if (this.f2702i) {
                    a.b.i(this.f2699e, this.f2701g);
                }
                if (this.f2699e.isStateful()) {
                    this.f2699e.setState(this.f2698d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        int i10;
        if (this.f2699e != null) {
            int max = this.f2698d.getMax();
            int i11 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f2699e.getIntrinsicWidth();
                int intrinsicHeight = this.f2699e.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i10 = intrinsicWidth / 2;
                } else {
                    i10 = 1;
                }
                if (intrinsicHeight >= 0) {
                    i11 = intrinsicHeight / 2;
                }
                this.f2699e.setBounds(-i10, -i11, i10, i11);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f2699e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
