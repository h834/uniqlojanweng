package androidx.media3.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import c2.a;
import d2.y;
import f4.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public List<c2.a> f5273a;

    /* renamed from: b, reason: collision with root package name */
    public f4.a f5274b;

    /* renamed from: c, reason: collision with root package name */
    public int f5275c;

    /* renamed from: d, reason: collision with root package name */
    public float f5276d;

    /* renamed from: e, reason: collision with root package name */
    public float f5277e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5278f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f5279i;

    /* renamed from: p, reason: collision with root package name */
    public int f5280p;

    /* renamed from: q, reason: collision with root package name */
    public a f5281q;

    /* renamed from: r, reason: collision with root package name */
    public View f5282r;

    /* loaded from: classes.dex */
    public interface a {
        void a(List<c2.a> list, f4.a aVar, float f10, int i10, float f11);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5273a = Collections.emptyList();
        this.f5274b = f4.a.f13492g;
        this.f5275c = 0;
        this.f5276d = 0.0533f;
        this.f5277e = 0.08f;
        this.f5278f = true;
        this.f5279i = true;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context);
        this.f5281q = aVar;
        this.f5282r = aVar;
        addView(aVar);
        this.f5280p = 1;
    }

    private List<c2.a> getCuesWithStylingPreferencesApplied() {
        if (this.f5278f && this.f5279i) {
            return this.f5273a;
        }
        ArrayList arrayList = new ArrayList(this.f5273a.size());
        for (int i10 = 0; i10 < this.f5273a.size(); i10++) {
            c2.a aVar = this.f5273a.get(i10);
            aVar.getClass();
            a.C0081a c0081a = new a.C0081a(aVar);
            if (!this.f5278f) {
                c0081a.f7055n = false;
                CharSequence charSequence = c0081a.f7043a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        c0081a.f7043a = SpannableString.valueOf(charSequence);
                    }
                    CharSequence charSequence2 = c0081a.f7043a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof c2.d)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                s.a(c0081a);
            } else if (!this.f5279i) {
                s.a(c0081a);
            }
            arrayList.add(c0081a.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (y.f11361a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private f4.a getUserCaptionStyle() {
        CaptioningManager captioningManager;
        f4.a aVar;
        int i10;
        int i11;
        int i12;
        int i13 = y.f11361a;
        f4.a aVar2 = f4.a.f13492g;
        if (i13 >= 19 && !isInEditMode() && (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) != null && captioningManager.isEnabled()) {
            CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
            if (i13 >= 21) {
                int i14 = -1;
                if (userStyle.hasForegroundColor()) {
                    i10 = userStyle.foregroundColor;
                } else {
                    i10 = -1;
                }
                if (userStyle.hasBackgroundColor()) {
                    i11 = userStyle.backgroundColor;
                } else {
                    i11 = -16777216;
                }
                int i15 = i11;
                int i16 = 0;
                if (userStyle.hasWindowColor()) {
                    i12 = userStyle.windowColor;
                } else {
                    i12 = 0;
                }
                if (userStyle.hasEdgeType()) {
                    i16 = userStyle.edgeType;
                }
                int i17 = i16;
                if (userStyle.hasEdgeColor()) {
                    i14 = userStyle.edgeColor;
                }
                aVar = new f4.a(i10, i15, i12, i17, i14, userStyle.getTypeface());
            } else {
                aVar = new f4.a(userStyle.foregroundColor, userStyle.backgroundColor, 0, userStyle.edgeType, userStyle.edgeColor, userStyle.getTypeface());
            }
            return aVar;
        }
        return aVar2;
    }

    private <T extends View & a> void setView(T t7) {
        removeView(this.f5282r);
        View view = this.f5282r;
        if (view instanceof f) {
            ((f) view).f5396b.destroy();
        }
        this.f5282r = t7;
        this.f5281q = t7;
        addView(t7);
    }

    public final void a() {
        setStyle(getUserCaptionStyle());
    }

    public final void b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public final void c() {
        this.f5281q.a(getCuesWithStylingPreferencesApplied(), this.f5274b, this.f5276d, this.f5275c, this.f5277e);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f5279i = z10;
        c();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f5278f = z10;
        c();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f5277e = f10;
        c();
    }

    public void setCues(List<c2.a> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f5273a = list;
        c();
    }

    public void setFractionalTextSize(float f10) {
        this.f5275c = 0;
        this.f5276d = f10;
        c();
    }

    public void setStyle(f4.a aVar) {
        this.f5274b = aVar;
        c();
    }

    public void setViewType(int i10) {
        if (this.f5280p == i10) {
            return;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                setView(new f(getContext()));
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            setView(new androidx.media3.ui.a(getContext()));
        }
        this.f5280p = i10;
    }
}
