package y6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import y6.g;

/* compiled from: GifDrawable.java */
/* loaded from: classes.dex */
public final class c extends Drawable implements g.b, Animatable {

    /* renamed from: a, reason: collision with root package name */
    public final a f36672a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f36673b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f36674c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f36675d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f36676e;

    /* renamed from: f, reason: collision with root package name */
    public int f36677f;

    /* renamed from: i, reason: collision with root package name */
    public final int f36678i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f36679p;

    /* renamed from: q, reason: collision with root package name */
    public Paint f36680q;

    /* renamed from: r, reason: collision with root package name */
    public Rect f36681r;

    /* compiled from: GifDrawable.java */
    /* loaded from: classes.dex */
    public static final class a extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public final g f36682a;

        public a(g gVar) {
            this.f36682a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    public c() {
        throw null;
    }

    public c(a aVar) {
        this.f36676e = true;
        this.f36678i = -1;
        h7.j.b(aVar);
        this.f36672a = aVar;
    }

    @Override // y6.g.b
    public final void a() {
        int i10;
        Object callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        g.a aVar = this.f36672a.f36682a.f36691i;
        if (aVar != null) {
            i10 = aVar.f36701e;
        } else {
            i10 = -1;
        }
        if (i10 == r0.f36684a.d() - 1) {
            this.f36677f++;
        }
        int i11 = this.f36678i;
        if (i11 != -1 && this.f36677f >= i11) {
            stop();
        }
    }

    public final void b() {
        h7.j.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f36675d);
        a aVar = this.f36672a;
        if (aVar.f36682a.f36684a.d() == 1) {
            invalidateSelf();
            return;
        }
        if (!this.f36673b) {
            this.f36673b = true;
            g gVar = aVar.f36682a;
            if (!gVar.f36692j) {
                ArrayList arrayList = gVar.f36686c;
                if (!arrayList.contains(this)) {
                    boolean isEmpty = arrayList.isEmpty();
                    arrayList.add(this);
                    if (isEmpty && !gVar.f36689f) {
                        gVar.f36689f = true;
                        gVar.f36692j = false;
                        gVar.a();
                    }
                    invalidateSelf();
                    return;
                }
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Bitmap bitmap;
        if (this.f36675d) {
            return;
        }
        if (this.f36679p) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f36681r == null) {
                this.f36681r = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f36681r);
            this.f36679p = false;
        }
        g gVar = this.f36672a.f36682a;
        g.a aVar = gVar.f36691i;
        if (aVar != null) {
            bitmap = aVar.f36703i;
        } else {
            bitmap = gVar.f36694l;
        }
        if (this.f36681r == null) {
            this.f36681r = new Rect();
        }
        Rect rect = this.f36681r;
        if (this.f36680q == null) {
            this.f36680q = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f36680q);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f36672a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f36672a.f36682a.f36699q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f36672a.f36682a.f36698p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f36673b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f36679p = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f36680q == null) {
            this.f36680q = new Paint(2);
        }
        this.f36680q.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f36680q == null) {
            this.f36680q = new Paint(2);
        }
        this.f36680q.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        h7.j.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f36675d);
        this.f36676e = z10;
        if (!z10) {
            this.f36673b = false;
            g gVar = this.f36672a.f36682a;
            ArrayList arrayList = gVar.f36686c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                gVar.f36689f = false;
            }
        } else if (this.f36674c) {
            b();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f36674c = true;
        this.f36677f = 0;
        if (this.f36676e) {
            b();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f36674c = false;
        this.f36673b = false;
        g gVar = this.f36672a.f36682a;
        ArrayList arrayList = gVar.f36686c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            gVar.f36689f = false;
        }
    }
}
