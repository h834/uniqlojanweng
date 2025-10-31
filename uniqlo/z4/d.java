package z4;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.util.ArrayList;
import l0.f;
import l0.k;
import n0.a;
import org.xmlpull.v1.XmlPullParser;
import z4.g;

/* compiled from: AnimatedVectorDrawableCompat.java */
/* loaded from: classes.dex */
public final class d extends f implements Animatable {

    /* renamed from: b, reason: collision with root package name */
    public final b f37971b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f37972c;

    /* renamed from: d, reason: collision with root package name */
    public e f37973d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList<z4.c> f37974e;

    /* renamed from: f, reason: collision with root package name */
    public final a f37975f;

    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            d.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            d.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            d.this.unscheduleSelf(runnable);
        }
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class b extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public g f37977a;

        /* renamed from: b, reason: collision with root package name */
        public AnimatorSet f37978b;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList<Animator> f37979c;

        /* renamed from: d, reason: collision with root package name */
        public w.b<Animator, String> f37980d;

        public b(a aVar) {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public d() {
        this(null);
    }

    @Override // z4.f, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.b.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return a.b.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        b bVar = this.f37971b;
        bVar.f37977a.draw(canvas);
        if (bVar.f37978b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return a.C0318a.a(drawable);
        }
        return this.f37971b.f37977a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f37971b.getClass();
        return changingConfigurations | 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return a.b.c(drawable);
        }
        return this.f37971b.f37977a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f37983a != null) {
            return new c(this.f37983a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f37971b.f37977a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f37971b.f37977a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f37971b.f37977a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        b bVar;
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            bVar = this.f37971b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray g4 = k.g(resources, theme, attributeSet, z4.a.f37967e);
                    int resourceId = g4.getResourceId(0, 0);
                    if (resourceId != 0) {
                        g gVar = new g();
                        ThreadLocal<TypedValue> threadLocal = l0.f.f22010a;
                        gVar.f37983a = f.a.a(resources, resourceId, theme);
                        new g.h(gVar.f37983a.getConstantState());
                        gVar.f37989f = false;
                        gVar.setCallback(this.f37975f);
                        g gVar2 = bVar.f37977a;
                        if (gVar2 != null) {
                            gVar2.setCallback(null);
                        }
                        bVar.f37977a = gVar;
                    }
                    g4.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, z4.a.f37968f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f37972c;
                        if (context != null) {
                            Animator loadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                            loadAnimator.setTarget(bVar.f37977a.f37985b.f38034b.f38032o.getOrDefault(string, null));
                            if (bVar.f37979c == null) {
                                bVar.f37979c = new ArrayList<>();
                                bVar.f37980d = new w.b<>();
                            }
                            bVar.f37979c.add(loadAnimator);
                            bVar.f37980d.put(loadAnimator, string);
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (bVar.f37978b == null) {
            bVar.f37978b = new AnimatorSet();
        }
        bVar.f37978b.playTogether(bVar.f37979c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return a.C0318a.d(drawable);
        }
        return this.f37971b.f37977a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f37971b.f37978b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f37971b.f37977a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f37971b.f37977a.setBounds(rect);
        }
    }

    @Override // z4.f, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        return this.f37971b.f37977a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f37971b.f37977a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f37971b.f37977a.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.C0318a.e(drawable, z10);
        } else {
            this.f37971b.f37977a.setAutoMirrored(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f37971b.f37977a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            n0.a.a(drawable, i10);
        } else {
            this.f37971b.f37977a.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            n0.a.b(drawable, colorStateList);
        } else {
            this.f37971b.f37977a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            n0.a.c(drawable, mode);
        } else {
            this.f37971b.f37977a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f37971b.f37977a.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        b bVar = this.f37971b;
        if (bVar.f37978b.isStarted()) {
            return;
        }
        bVar.f37978b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f37971b.f37978b.end();
        }
    }

    public d(Context context) {
        this.f37973d = null;
        this.f37974e = null;
        a aVar = new a();
        this.f37975f = aVar;
        this.f37972c = context;
        this.f37971b = new b(aVar);
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class c extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f37981a;

        public c(Drawable.ConstantState constantState) {
            this.f37981a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f37981a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f37981a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            d dVar = new d();
            Drawable newDrawable = this.f37981a.newDrawable();
            dVar.f37983a = newDrawable;
            newDrawable.setCallback(dVar.f37975f);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            d dVar = new d();
            Drawable newDrawable = this.f37981a.newDrawable(resources);
            dVar.f37983a = newDrawable;
            newDrawable.setCallback(dVar.f37975f);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            d dVar = new d();
            Drawable newDrawable = this.f37981a.newDrawable(resources, theme);
            dVar.f37983a = newDrawable;
            newDrawable.setCallback(dVar.f37975f);
            return dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
