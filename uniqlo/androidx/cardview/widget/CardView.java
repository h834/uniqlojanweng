package androidx.cardview.widget;

import a7.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import mp.t;
import v.b;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f2778f = {R.attr.colorBackground};

    /* renamed from: i, reason: collision with root package name */
    public static final t f2779i = new t();

    /* renamed from: a, reason: collision with root package name */
    public boolean f2780a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2781b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f2782c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f2783d;

    /* renamed from: e, reason: collision with root package name */
    public final a f2784e;

    /* loaded from: classes.dex */
    public class a implements v.a {

        /* renamed from: a, reason: collision with root package name */
        public Drawable f2785a;

        public a() {
        }

        public final void a(int i10, int i11, int i12, int i13) {
            CardView cardView = CardView.this;
            cardView.f2783d.set(i10, i11, i12, i13);
            Rect rect = cardView.f2782c;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.cardViewStyle);
        int color;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f2782c = rect;
        this.f2783d = new Rect();
        a aVar = new a();
        this.f2784e = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.B, com.uniqlo.sg.catalogue.R.attr.cardViewStyle, com.uniqlo.sg.catalogue.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f2778f);
            int color2 = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(com.uniqlo.sg.catalogue.R.color.cardview_light_background);
            } else {
                color = getResources().getColor(com.uniqlo.sg.catalogue.R.color.cardview_dark_background);
            }
            valueOf = ColorStateList.valueOf(color);
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f2780a = obtainStyledAttributes.getBoolean(7, false);
        this.f2781b = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        t tVar = f2779i;
        b bVar = new b(dimension, valueOf);
        aVar.f2785a = bVar;
        setBackgroundDrawable(bVar);
        setClipToOutline(true);
        setElevation(dimension2);
        tVar.I(aVar, dimension3);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return ((b) this.f2784e.f2785a).h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f2782c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f2782c.left;
    }

    public int getContentPaddingRight() {
        return this.f2782c.right;
    }

    public int getContentPaddingTop() {
        return this.f2782c.top;
    }

    public float getMaxCardElevation() {
        return ((b) this.f2784e.f2785a).f32819e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f2781b;
    }

    public float getRadius() {
        return ((b) this.f2784e.f2785a).f32815a;
    }

    public boolean getUseCompatPadding() {
        return this.f2780a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        ColorStateList valueOf = ColorStateList.valueOf(i10);
        b bVar = (b) this.f2784e.f2785a;
        bVar.b(valueOf);
        bVar.invalidateSelf();
    }

    public void setCardElevation(float f10) {
        CardView.this.setElevation(f10);
    }

    public void setMaxCardElevation(float f10) {
        f2779i.I(this.f2784e, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        super.setMinimumWidth(i10);
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f2781b) {
            this.f2781b = z10;
            t tVar = f2779i;
            a aVar = this.f2784e;
            tVar.I(aVar, ((b) aVar.f2785a).f32819e);
        }
    }

    public void setRadius(float f10) {
        b bVar = (b) this.f2784e.f2785a;
        if (f10 != bVar.f32815a) {
            bVar.f32815a = f10;
            bVar.c(null);
            bVar.invalidateSelf();
        }
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f2780a != z10) {
            this.f2780a = z10;
            t tVar = f2779i;
            a aVar = this.f2784e;
            tVar.I(aVar, ((b) aVar.f2785a).f32819e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        b bVar = (b) this.f2784e.f2785a;
        bVar.b(colorStateList);
        bVar.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }
}
